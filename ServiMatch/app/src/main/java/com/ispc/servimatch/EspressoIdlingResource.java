package com.ispc.servimatch;

import androidx.test.espresso.idling.CountingIdlingResource;

public class EspressoIdlingResource {

    public static final CountingIdlingResource idlingResource =
            new CountingIdlingResource("ServiMatch");

    // Indicar que comienza una operación
    public static void incrementar() {
        idlingResource.increment();
    }

    // Indicar que finaliza una operación
    public static void decrementar() {
        idlingResource.decrement();
    }
}
