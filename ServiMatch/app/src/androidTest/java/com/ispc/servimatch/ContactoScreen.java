package com.ispc.servimatch;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.Matchers.*;

public class ContactoScreen {

    // Verificar que se visualice la pantalla de Contacto
    public void verificarPantallaContacto() {

        onView(withId(R.id.spinnerAsunto))
                .perform(scrollTo())
                .check(matches(isDisplayed()));

        onView(withId(R.id.etMensaje))
                .perform(scrollTo())
                .check(matches(isDisplayed()));

        onView(withId(R.id.btnEnviarMensaje))
                .perform(scrollTo())
                .check(matches(isDisplayed()));
    }

    // Seleccionar el asunto del mensaje
    public void seleccionarAsunto(String asunto) {

        onView(withId(R.id.spinnerAsunto))
                .perform(scrollTo(), click());

        onData(equalTo(asunto))
                .perform(click());
    }

    // Escribir el mensaje
    public void escribirMensaje(String mensaje) {

        onView(withId(R.id.etMensaje))
                .perform(scrollTo(), replaceText(mensaje),
                        closeSoftKeyboard());
    }

    // Presionar el botón Enviar mensaje
    public void presionarEnviar() {

        onView(withId(R.id.btnEnviarMensaje))
                .perform(scrollTo(), click());
    }

    // Completar y enviar el formulario de Contacto
    public void enviarFormulario(String asunto, String mensaje) {

        seleccionarAsunto(asunto);
        escribirMensaje(mensaje);
        presionarEnviar();
    }

    // Verificar que el mensaje se haya enviado correctamente
    public void verificarEnvioExitoso() {

        onView(withId(R.id.spinnerAsunto))
                .perform(scrollTo())
                .check(matches(withSpinnerText(
                        "Seleccione un asunto")));

        onView(withId(R.id.etMensaje))
                .perform(scrollTo())
                .check(matches(withText("")));

        onView(withId(R.id.btnEnviarMensaje))
                .perform(scrollTo())
                .check(matches(isEnabled()));
    }
}
