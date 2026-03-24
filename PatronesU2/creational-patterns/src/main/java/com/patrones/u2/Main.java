package com.patrones.u2;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Demo: Singleton + Factory Method ===\n");

        // 1. Validar Singleton
        NotificationLogger logger1 = NotificationLogger.INSTANCE;
        NotificationLogger logger2 = NotificationLogger.INSTANCE;

        System.out.println("Misma instancia: " + (logger1 == logger2));

        // 2. Crear notificadores con Factory
        Notifier email = NotifierFactory.create("email");
        Notifier sms = NotifierFactory.create("sms");
        Notifier push = NotifierFactory.create("push");

        email.send("cliente@mail.com", "Pedido confirmado");
        sms.send("3000000000", "Pedido confirmado");
        push.send("token123", "Pedido listo");

        // 3. Extensión dinámica (OCP)
        NotifierFactory.register("slack", () -> new Notifier() {
            public String channel() { return "SLACK"; }

            public void send(String r, String m) {
                NotificationLogger.INSTANCE.log(channel(), r, m);
            }
        });

        Notifier slack = NotifierFactory.create("slack");
        slack.send("#pedidos", "Pedido procesado");

        // 4. Mostrar historial
        NotificationLogger.INSTANCE.printAll();
    }
}