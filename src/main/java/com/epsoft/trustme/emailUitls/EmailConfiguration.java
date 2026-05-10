package com.epsoft.trustme.emailUitls;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.File;
import java.util.Properties;

public class EmailConfiguration {

	public static void sendReport() {

		final String fromEmail = "rajesh.bandaru@epsoftinc.com";
		final String password = "Chandu@8187";
		final String toEmail = "rajesh.bandaru@epsoftinc.com";

		try {
			Properties props = new Properties();
			props.put("mail.smtp.host", "smtp.office365.com");
			props.put("mail.smtp.port", "587");
			props.put("mail.smtp.auth", "true");
			props.put("mail.smtp.starttls.enable", "true");

			Session session = Session.getInstance(props,
					new Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(fromEmail, password);
				}
			});

			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(fromEmail));
			message.setRecipients(Message.RecipientType.TO,
					InternetAddress.parse(toEmail));

			message.setSubject("Automation Test Report");

			// 🔥 Get report files
			File htmlReport = new File("test-output/ExtentReport/Spark.html"); 
			File pdfReport = new File("test-output/ExtentReport/Extent.pdf"); 

			if (!htmlReport.exists()) {
				throw new RuntimeException("HTML report not found: " + htmlReport.getAbsolutePath());
			}

			if (!pdfReport.exists()) {
				throw new RuntimeException("PDF report not found: " + pdfReport.getAbsolutePath());
			}

			// 🔥 HTML EMAIL BODY

			String htmlContent =
					
			        "<html>" +
			        "<body style='font-family:Arial'>" +
			        "<br/>Hi Srinivas,<br/><br/>" +
			        "<h2 style='color:#2E86C1;'>Automation Execution Report</h2>" +
			        "<table border='1' cellpadding='8' cellspacing='0'>" +
			        "<tr><th>Total</th><th style='color:green'>Passed</th><th style='color:red'>Failed</th></tr>" +
			        "<tr>" +
			        "<td>" + (TestResultTracker.passed + TestResultTracker.failed) + "</td>" +
			        "<td>" + TestResultTracker.passed + "</td>" +
			        "<td>" + TestResultTracker.failed + "</td>" +
			        "</tr>" +
			        "</table>" +
			        "<br/>Please find attached detailed report.<br/><br/>" +
			        "Thanks,<br/>QA Team" +
			        "</body></html>";

			MimeBodyPart htmlPart = new MimeBodyPart();
			htmlPart.setContent(htmlContent, "text/html");

			// Attach HTML Report
			MimeBodyPart htmlAttachment = new MimeBodyPart();
			htmlAttachment.attachFile(htmlReport);

			// Attach PDF Report
			MimeBodyPart pdfAttachment = new MimeBodyPart();
			pdfAttachment.attachFile(pdfReport);

			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(htmlPart);
			multipart.addBodyPart(htmlAttachment);
			multipart.addBodyPart(pdfAttachment);

			message.setContent(multipart);

			Transport.send(message);

			System.out.println(" email sent!");

		} catch (Exception e) {
			throw new RuntimeException("Email sending failed", e);
		}
	}
}