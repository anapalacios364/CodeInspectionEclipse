package labcodeinspection;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase principal para ejecutar la aplicación de generación de correos.
 */
public final class EmailApp {

    private static final Logger LOGGER = Logger.getLogger(EmailApp.class.getName());

    // Constructor privado para evitar instanciación
    private EmailApp() {
    }

    /**
     * Método principal.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(final String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            if (LOGGER.isLoggable(Level.INFO)) {
                LOGGER.info("Enter your first name: ");
            }
            final String firstName = scanner.nextLine();

            if (LOGGER.isLoggable(Level.INFO)) {
                LOGGER.info("Enter your last name: ");
            }
            final String lastName = scanner.nextLine();

            if (LOGGER.isLoggable(Level.INFO)) {
                LOGGER.info("\nDEPARTMENT CODE\n1. for Sales\n2. for Development\n3. for Accounting\nEnter code: ");
            }
            final int depChoice = scanner.nextInt();

            final Email email = new Email(firstName, lastName);
            email.setDepartment(depChoice);
            email.generateEmail();
            email.showInfo();
        }
    }
}
