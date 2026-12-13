package ua.edu.ucu.apps.orders.mail;

/** A birthday letter: the subject contains "birthday", the body starts with the greeting. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\n\nHappy birthday! The whole flower shop wishes you a wonderful year."
                + "\nCome in this week for a free rose.";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
