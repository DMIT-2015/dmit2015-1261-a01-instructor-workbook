package pubs.ejb;

import common.ejb.EmailSessionBean;
import jakarta.ejb.Schedule;
import jakarta.ejb.Schedules;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.ejb.Timer;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.logging.Level;
import java.util.logging.Logger;

@Singleton		// Instruct the container to create a single instance of this EJB
@Startup		// EJB is created when this app starts
public class AutomaticTimersBean {	// Also known as Calendar-Based Timers

	@Inject
	private Logger logger;

	/**
	 * Assuming you have define the following entries in your src/main/META-INF/microprofile-config.properties file
     	ca.dmit2015.config.sysadmin_email=yourUsername@yourEmailServer

	 * This code assumes that this project is configured to use Eclipse Microprofile.
	 * You can add the following to pom.xml to enable Eclipse Microprofile

        <dependency>
            <groupId>org.eclipse.microprofile.config</groupId>
            <artifactId>microprofile-config-api</artifactId>
            <version>3.1</version>
        </dependency>

	 */
	@Inject
    @ConfigProperty(name="ca.dmit2015.config.sysadmin_email", defaultValue = "webadmin@dmit2015.ca")
	private String mailToAddress;

	@Inject
	private EmailSessionBean mail;

	private void sendEmail(Timer timer) {
		if (!mailToAddress.isBlank()) {
			String mailSubject = timer.getInfo().toString();
			String mailText = String.format("You have a %s on %s %s, %s  ",
				timer.getInfo().toString(),
				timer.getSchedule().getDayOfWeek(),
				timer.getSchedule().getMonth(),
				timer.getSchedule().getYear()
			);
			try {
//				mail.sendTextEmail(mailToAddress, mailSubject, mailText);
				logger.info("Successfully sent email to " + mailToAddress);
			} catch (Exception e) {
                logger.log(Level.SEVERE, "sendMail failed", e);
			}
		}
	}

	@Schedule(
        second = "0",
        minute = "*",
        hour = "*",
        info = "Automatic timer email test",
        persistent = false
    )
    public void automaticEmailNotification(Timer timer) {
        sendEmail(timer);
    }

}