package com.chiliFarmingHelperClass;

import java.util.Properties;
import java.util.Random;

import jakarta.mail.*;
import jakarta.mail.internet.*;

public class EmailHelper {

    private static final String FROM_EMAIL = "chilifarmingphilippines@gmail.com";
    private static final String APP_PASSWORD = "gqar uvlj ntqu wdep";

    public static String sendVerificationCode(String recipientEmail) {

        String code = String.format("%06d", new Random().nextInt(1000000));

        Properties props = new Properties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
                new Authenticator() {

                    protected PasswordAuthentication getPasswordAuthentication() {

                        return new PasswordAuthentication(
                                FROM_EMAIL,
                                APP_PASSWORD
                        );
                    }
                });

        try {

            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(FROM_EMAIL));

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(recipientEmail)
            );

            message.setSubject("Password Reset Code");

            message.setText(
                    "Your verification code is: " + code +
                    "\n\nDo not share this code with anyone."
            );

            Transport.send(message);

            return code;

        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

}