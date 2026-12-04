package com.example.dsy1105_002d_vgrinen_bsanhueza.viewmodel

import com.example.dsy1105_002d_vgrinen_bsanhueza.model.CuentaErrores
import com.example.dsy1105_002d_vgrinen_bsanhueza.repository.CuentaRepository
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain

// "Crear cuenta" pide solo usuario, contraseña y confirmación.
@OptIn(ExperimentalCoroutinesApi::class)
class RegistroCuentaViewModelTest : StringSpec({

    beforeTest { Dispatchers.setMain(UnconfinedTestDispatcher()) }
    afterTest { Dispatchers.resetMain() }

    "con los campos vacíos marca los tres como obligatorios y no guarda" {
        val repo = mockk<CuentaRepository>()
        val viewModel = RegistroCuentaViewModel(repo)
        var creada = false

        viewModel.registrar { creada = true }

        viewModel.errores.value shouldBe CuentaErrores(
            username = "Campo obligatorio",
            clave = "Campo obligatorio",
            confirmarClave = "Confirma tu contraseña"
        )
        creada shouldBe false
        coVerify(exactly = 0) { repo.registrar(any(), any()) }
    }

    "si las contraseñas no coinciden lo avisa en la confirmación" {
        val viewModel = RegistroCuentaViewModel(mockk())
        viewModel.onUsernameChange("guardia-sur")
        viewModel.onClaveChange("clave123")
        viewModel.onConfirmarClaveChange("clave124")

        viewModel.registrar { }

        viewModel.errores.value.confirmarClave shouldBe "Las contraseñas no coinciden"
        viewModel.errores.value.clave shouldBe null
    }

    "al corregir la confirmación desaparece su error" {
        val viewModel = RegistroCuentaViewModel(mockk())
        viewModel.onUsernameChange("guardia-sur")
        viewModel.onClaveChange("clave123")
        viewModel.onConfirmarClaveChange("otra")
        viewModel.registrar { }

        viewModel.onConfirmarClaveChange("clave123")

        viewModel.errores.value.confirmarClave shouldBe null
    }

    "una contraseña corta no es válida" {
        val viewModel = RegistroCuentaViewModel(mockk())
        viewModel.onUsernameChange("guardia-sur")
        viewModel.onClaveChange("abc")
        viewModel.onConfirmarClaveChange("abc")

        viewModel.registrar { }

        viewModel.errores.value.clave shouldBe "Mínimo 6 caracteres"
    }

    "un usuario que ya existe no se registra de nuevo" {
        val repo = mockk<CuentaRepository>()
        coEvery { repo.usernameExiste("guardia-sur") } returns true
        val viewModel = RegistroCuentaViewModel(repo)
        var creada = false
        viewModel.onUsernameChange("guardia-sur")
        viewModel.onClaveChange("clave123")
        viewModel.onConfirmarClaveChange("clave123")

        viewModel.registrar { creada = true }

        viewModel.errores.value.username shouldBe "Ese nombre de usuario ya está en uso"
        creada shouldBe false
        coVerify(exactly = 0) { repo.registrar(any(), any()) }
    }

    "con datos válidos guarda la cuenta, limpia el formulario y avisa" {
        val repo = mockk<CuentaRepository>()
        coEvery { repo.usernameExiste("guardia-sur") } returns false
        coEvery { repo.registrar("guardia-sur", "clave123") } just runs
        val viewModel = RegistroCuentaViewModel(repo)
        var creada = false
        viewModel.onUsernameChange("guardia-sur")
        viewModel.onClaveChange("clave123")
        viewModel.onConfirmarClaveChange("clave123")

        viewModel.registrar { creada = true }

        creada shouldBe true
        viewModel.estado.value.username shouldBe ""
        viewModel.estado.value.clave shouldBe ""
        coVerify(exactly = 1) { repo.registrar("guardia-sur", "clave123") }
    }
})
