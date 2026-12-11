package com.ispc.servimatch;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.Matchers.*;

public class RegistroScreen {

    // Verificar que se visualice la pantalla de Registro
    public void verificarPantallaRegistro() {

        onView(withId(R.id.etNombreCompleto))
                .perform(scrollTo())
                .check(matches(isDisplayed()));

        onView(withId(R.id.etEmail))
                .perform(scrollTo())
                .check(matches(isDisplayed()));

        onView(withId(R.id.etDNI))
                .perform(scrollTo())
                .check(matches(isDisplayed()));

        onView(withId(R.id.etContrasena))
                .perform(scrollTo())
                .check(matches(isDisplayed()));

        onView(withId(R.id.spUbicacion))
                .perform(scrollTo())
                .check(matches(isDisplayed()));

        onView(withId(R.id.btnRegistrar))
                .perform(scrollTo())
                .check(matches(isDisplayed()));
    }

    // Ingresar el nombre completo
    public void escribirNombre(String nombre) {
        onView(withId(R.id.etNombreCompleto))
                .perform(scrollTo(), replaceText(nombre),
                        closeSoftKeyboard());
    }

    // Ingresar el correo electrónico
    public void escribirEmail(String email) {
        onView(withId(R.id.etEmail))
                .perform(scrollTo(), replaceText(email),
                        closeSoftKeyboard());
    }

    // Ingresar el DNI
    public void escribirDNI(String dni) {
        onView(withId(R.id.etDNI))
                .perform(scrollTo(), replaceText(dni),
                        closeSoftKeyboard());
    }

    // Ingresar la contraseña
    public void escribirContrasena(String contrasena) {
        onView(withId(R.id.etContrasena))
                .perform(scrollTo(), replaceText(contrasena),
                        closeSoftKeyboard());
    }

    // Seleccionar la ubicación
    public void seleccionarUbicacion(String ubicacion) {

        onView(withId(R.id.spUbicacion))
                .perform(scrollTo(), click());

        onData(equalTo(ubicacion))
                .perform(click());
    }

    // Seleccionar el oficio
    public void seleccionarOficio(String oficio) {

        onView(withId(R.id.spOficio))
                .perform(scrollTo(), click());

        onData(equalTo(oficio))
                .perform(click());
    }

    // Presionar el botón Registrarse
    public void presionarRegistrar() {
        onView(withId(R.id.btnRegistrar))
                .perform(scrollTo(), click());
    }

    // Realizar el proceso completo de registro
    public void registrarUsuario(String nombre, String email,
                                 String dni, String contrasena,
                                 String ubicacion) {

        escribirNombre(nombre);
        escribirEmail(email);
        escribirDNI(dni);
        escribirContrasena(contrasena);
        seleccionarUbicacion(ubicacion);
        presionarRegistrar();
    }
}
