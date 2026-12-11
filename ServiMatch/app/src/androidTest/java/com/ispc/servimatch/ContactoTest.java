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
public class ContactoTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> activityRule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Before
    public void registrarIdlingResource() {

        AccessibilityChecks.enable()
                .setRunChecksFromRootView(true);

        IdlingRegistry.getInstance().register(
                EspressoIdlingResource.idlingResource);
    }

    @After
    public void desregistrarIdlingResource() {

        IdlingRegistry.getInstance().unregister(
                EspressoIdlingResource.idlingResource);
    }

    // AUT-UI-03 - Envío exitoso del formulario de Contacto
    @Test
    public void contactoExitoso_enviaMensaje() {

        // ARRANGE - Preparar los datos y las pantallas
        LoginScreen loginScreen = new LoginScreen();
        DashboardScreen dashboardScreen = new DashboardScreen();
        ContactoScreen contactoScreen = new ContactoScreen();

        String email = "carlos@gmail.com";
        String contrasena = "Carlos1234";
        String asunto = "Consulta general";
        String mensaje = "Mensaje de prueba automatizada con Espresso.";

        loginScreen.verificarPantallaLogin();

        // ACT - Ejecutar el proceso de envío de Contacto
        loginScreen.iniciarSesion(email, contrasena);

        dashboardScreen.verificarPantallaDashboard();
        dashboardScreen.ingresarAContacto();

        contactoScreen.verificarPantallaContacto();
        contactoScreen.enviarFormulario(asunto, mensaje);

        // ASSERT - Verificar el resultado esperado
        contactoScreen.verificarEnvioExitoso();
    }
}
