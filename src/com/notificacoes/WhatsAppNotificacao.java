package com.notificacoes;

/**
 * Concrete Product NOVO - WhatsApp Notification.
 *
 * Adicionado na Aplicação 2 para demonstrar o Princípio do Aberto/Fechado (OCP):
 * - ABERTO para extensão: basta criar esta nova classe
 * - FECHADO para modificação: nenhuma classe existente foi alterada
 *
 * Esta classe não modifica: Notificacao, NotificacaoCreator,
 * EmailNotificacao, SMSNotificacao, PushNotificacao,
 * EmailCreator, SMSCreator, PushCreator.
 */
public class WhatsAppNotificacao implements Notificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("========================================");
        System.out.println("💬 WHATSAPP ENVIADO");
        System.out.println("Para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
        System.out.println("========================================");
    }

    @Override
    public String getCanal() {
        return "WhatsApp";
    }
}
