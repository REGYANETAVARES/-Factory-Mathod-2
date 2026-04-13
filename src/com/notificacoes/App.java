package com.notificacoes;

/**
 * Código Cliente (Main) - Aplicação 2
 * Demonstra a extensão do sistema com WhatsApp via OCP + Factory Method.
 *
 * NENHUMA classe existente foi modificada.
 * Apenas duas novas classes foram criadas:
 *   - WhatsAppNotificacao (ConcreteProduct)
 *   - WhatsAppCreator     (ConcreteCreator)
 */
public class App {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  SISTEMA DE NOTIFICAÇÕES - Factory Method   ");
        System.out.println("     + WhatsApp (OCP Demonstrado)            ");
        System.out.println("==============================================\n");

        NotificacaoCreator emailCreator = new EmailCreator();
        emailCreator.notificar("cliente@email.com", "Sua compra foi confirmada!");

        NotificacaoCreator smsCreator = new SMSCreator();
        smsCreator.notificar("+55 64 99999-0000", "Seu pedido saiu para entrega.");

        NotificacaoCreator pushCreator = new PushCreator();
        pushCreator.notificar("device-token-abc123", "Você tem uma nova mensagem!");

        // Novo canal adicionado SEM modificar nenhuma classe existente
        NotificacaoCreator whatsAppCreator = new WhatsAppCreator();
        whatsAppCreator.notificar("+55 64 98888-1111", "Olá! Seu pedido #4521 foi aprovado.");

        System.out.println("==============================================");
        System.out.println("  Todas as notificações foram enviadas!");
        System.out.println("  OCP aplicado: nenhuma classe foi alterada.");
        System.out.println("==============================================");
    }
}
