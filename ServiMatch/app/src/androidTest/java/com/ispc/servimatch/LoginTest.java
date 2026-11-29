package com.ispc.servimatch;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;
import androidx.test.espresso.IdlingRegistry;
import androidx.test.espresso.accessibility.AccessibilityChecks;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.Before;
import org.junit.After;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class LoginTest {

    // Abrir la pantalla de Login antes de cada prueba
    @Rule
    public ActivityScenarioRule<LoginActivity> activityRule =
            new ActivityScenarioRule<>(LoginActivity.class);

    // Registrar el Idling Resource antes de cada prueba
    @Before
    public void registrarIdlingResource() {

        AccessibilityChecks.enable()
                .setRunChecksFromRootView(true);

        IdlingRegistry.getInstance()
                .register(EspressoIdlingResource.idlingResource);
    }

    // Desregistrar el Idling Resource después de cada prueba
    @After
    public void desregistrarIdlingResource() {
        IdlingRegistry.getInstance()
                .unregister(EspressoIdlingResource.idlingResource);
    }

    @Test
    public void loginExitoso() {

        // ARRANGE - Preparar los datos y las pantallas
        LoginScreen loginScreen = new LoginScreen();
        DashboardScreen dashboardScreen = new DashboardScreen();

        String email = "carlos@gmail.com";
        String password = "Carlos1234";
        String nombre = "Carlos Jeremias Rodriguez";

        // ACT - Realizar el inicio de sesión
        loginScreen.verificarPantallaLogin();
        loginScreen.iniciarSesion(email, password);

        // ASSERT - Verificar el resultado esperado
        dashboardScreen.verificarPantallaDashboard();
        dashboardScreen.verificarBienvenida(nombre);
    }
}