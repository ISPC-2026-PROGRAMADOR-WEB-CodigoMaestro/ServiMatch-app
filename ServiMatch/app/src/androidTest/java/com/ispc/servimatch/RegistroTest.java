package com.ispc.servimatch;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.espresso.IdlingRegistry;
import androidx.test.filters.LargeTest;
import androidx.test.espresso.accessibility.AccessibilityChecks;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class RegistroTest {

    @Rule
    public ActivityScenarioRule<RegistroActivity> activityRule =
            new ActivityScenarioRule<>(RegistroActivity.class);

    // Registrar el Idling Resource antes de ejecutar la prueba
    @Before
    public void registrarIdlingResource() {

        AccessibilityChecks.enable()
                .setRunChecksFromRootView(true);

        IdlingRegistry.getInstance()
                .register(EspressoIdlingResource.idlingResource);
    }

    // Desregistrar el Idling Resource al finalizar la prueba
    @After
    public void desregistrarIdlingResource() {

        IdlingRegistry.getInstance()
                .unregister(EspressoIdlingResource.idlingResource);
    }

    // AUT-UI-02 - Registro exitoso
    @Test
    public void registroExitoso_navegaALogin() {

        // ARRANGE - Preparar los datos y las pantallas
        RegistroScreen registroScreen = new RegistroScreen();
        LoginScreen loginScreen = new LoginScreen();

        String nombre = "Usuario Prueba";
        String email = "registro" + System.currentTimeMillis()
                + "@gmail.com";

        String dni = String.valueOf(
                10000000 + new java.util.Random().nextInt(90000000)
        );

        String contrasena = "Prueba123*";
        String ubicacion = "Jesús María";

        registroScreen.verificarPantallaRegistro();

        // ACT - Ejecutar el proceso de registro
        registroScreen.registrarUsuario(
                nombre,
                email,
                dni,
                contrasena,
                ubicacion
        );

        // ASSERT - Verificar el resultado esperado
        loginScreen.verificarPantallaLogin();
    }
}
