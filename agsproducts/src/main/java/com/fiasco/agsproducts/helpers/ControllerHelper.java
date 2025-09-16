package com.fiasco.agsproducts.helpers;

import java.util.function.Consumer;

public class ControllerHelper {

    public static <T> void updateIfNotNull(T newValue, Consumer<T> setter) {
        if (newValue != null) {
            setter.accept(newValue);
        }
    }
}
