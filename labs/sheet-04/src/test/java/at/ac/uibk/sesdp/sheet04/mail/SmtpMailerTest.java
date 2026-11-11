package at.ac.uibk.sesdp.sheet04.mail;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class SmtpMailerTest {

    record Order(String id, String email) {
    }

    private final MailSession session = new MailSession("smtp.shop.at", 587);
    private final Mailer mailer = new SmtpMailer(session);
    private final Order order = new Order("o1", "anna@example.com");

    @Test
    void send_deliversOneMessageWithRecipientSubjectAndRenderedBody() {
        mailer.send(order.email(), "Your order " + order.id(), "order_confirmation", order);

        assertEquals(1, session.getSent().size());
        MailMessage message = session.getSent().get(0);
        assertEquals("anna@example.com", message.getTo());
        assertEquals("Your order o1", message.getSubject());
        assertEquals(TemplateEngine.render("order_confirmation.txt", order), message.getBody());
    }

    @Test
    void send_setsSenderAndContentTypeByItself() {
        mailer.send(order.email(), "Your order " + order.id(), "order_confirmation", order);

        MailMessage message = session.getSent().get(0);
        assertEquals("noreply@shop.at", message.getFrom());
        assertEquals("text/plain; charset=UTF-8", message.getHeader("Content-Type"));
    }

    @Test
    void send_logsOutAfterSending() {
        mailer.send(order.email(), "Your order " + order.id(), "order_confirmation", order);

        assertFalse(session.isLoggedIn());
    }
}
