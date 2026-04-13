package com.notificacoes;

/**
 * Concrete Creator NOVO - fábrica responsável por criar WhatsAppNotificacao.
 *
 * Adicionado na Aplicação 2 para demonstrar o OCP (Open/Closed Principle).
 * Nenhuma classe existente foi modificada para incluir este novo canal.
 */
public class WhatsAppCreator extends NotificacaoCreator {

    @Override
    public Notificacao criarNotificacao() {
        return new WhatsAppNotificacao();
    }
}
