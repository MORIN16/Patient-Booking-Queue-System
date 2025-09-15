package org.example.pasien.Observer;

public class EmailSender implements EmailObserver{
    private EmailNotificationManager subject;

    public EmailSender(EmailNotificationManager subject) {
        this.subject = subject;
        this.subject.registerObserver((Email) this);
    }

    @Override
    public void update() {
        System.out.println("Sending email notification...");
    }

}
