package com.ispc.servimatch;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

public class DashboardScreen {

    // Verificar que se visualice la pantalla de Dashboard
    public void verificarPantallaDashboard() {

        onView(withId(R.id.txtBienvenida))
                .check(matches(isDisplayed()));

        onView(withId(R.id.barraNavigation))
                .check(matches(isDisplayed()));
    }

    // Verificar el saludo personalizado del usuario
    public void verificarBienvenida(String nombre) {

        onView(withId(R.id.txtBienvenida))
                .check(matches(withText("¡Hola, " + nombre + "!")));
    }

    // Ingresar al módulo Contacto
    public void ingresarAContacto() {

        onView(withId(R.id.navContacto))
                .perform(click());
    }
}
