package com.patrones.u2;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Factory Method con registro dinámico.
 * Permite crear notificadores por tipo sin acoplar al cliente.
 */
public class NotifierFactory {

    // Registro: tipo -> proveedor (constructor)
    private static final Map<String, Supplier<Notifier>> REGISTRY = new HashMap<>();

    // Registro inicial (tipos conocidos)
    static {
        REGISTRY.put("email", EmailNotifier::new);
        REGISTRY.put("sms", SmsNotifier::new);
        REGISTRY.put("push", PushNotifier::new);
    }

    /**
     * Permite extender el sistema sin modificar la fábrica (OCP).
     */
    public static void register(String type, Supplier<Notifier> supplier) {
        REGISTRY.put(type.toLowerCase(), supplier);
    }

    /**
     * Crea un notificador según el tipo solicitado.
     */
    public static Notifier create(String type) {
        Supplier<Notifier> supplier = REGISTRY.get(type.toLowerCase());

        if (supplier == null) {
            throw new IllegalArgumentException(
                "Tipo no registrado: " + type +
                ". Disponibles: " + REGISTRY.keySet()
            );
        }

        return supplier.get();
    }
}