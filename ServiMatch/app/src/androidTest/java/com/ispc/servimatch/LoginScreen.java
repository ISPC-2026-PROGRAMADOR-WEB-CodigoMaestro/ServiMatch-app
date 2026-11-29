package com.ispc.servimatch;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

public class LoginScreen {

    // Verificar que se visualice la pantalla de Login
    public void verificarPantallaLogin() {
        onView(withId(R.id.etUsuario))
                .check(matches(isDisplayed()));

        onView(withId(R.id.etPassword))
                .check(matches(isDisplayed()));

        onView(withId(R.id.btnIngresar))
                .check(matches(isDisplayed()));
    }

    // Ingresar el correo electrónico
    public void escribirEmail(String email) {
        onView(withId(R.id.etUsuario))
                .perform(replaceText(email), closeSoftKeyboard());
    }

    // Ingresar la contraseña
    public void escribirPassword(String password) {
        onView(withId(R.id.etPassword))
                .perform(replaceText(password), closeSoftKeyboard());
    }

    // Presionar el botón Ingresar
    public void presionarIngresar() {
        onView(withId(R.id.btnIngresar))
                .perform(click());
    }

    // Acceder al formulario de registro
    public void presionarRegistro() {
        onView(withId(R.id.tvRegistro))
                .perform(click());
    }

    // Realizar el proceso completo de inicio de sesión
    public void iniciarSesion(String email, String password) {
        escribirEmail(email);
        escribirPassword(password);
        presionarIngresar();
    }
}
