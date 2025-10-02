package labcodeinspection;

import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase Email para gestionar correos institucionales.
 */
public class Email {

    private static final Logger LOGGER = Logger.getLogger(Email.class.getName());

    private final String firstName;
    private final String lastName;
    private String password;
    private String department;
    private static final int DEFAULT_PWD_LEN = 8; // constante renombrada
    private String userEmail; // renombrado para evitar conflicto con clase

    /**
     * Constructor de Email.
     *
     * @param firstName nombre del usuario
     * @param lastName  apellido del usuario
     */
    public Email(final String firstName, final String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Muestra la información del correo generado.
     */
    public void showInfo() {
        if (LOGGER.isLoggable(Level.INFO)) {
            LOGGER.info("\nFIRST NAME= " + firstName + "\nLAST NAME= " + lastName);
            LOGGER.info("DEPARTMENT= " + department + "\nEMAIL= " + userEmail + "\nPASSWORD= " + password);
        }
    }

    /**
     * Asigna un departamento en base al código ingresado.
     *
     * @param depChoice código de departamento
     */
    public void setDepartment(final int depChoice) {
        switch (depChoice) {
            case 1:
                this.department = "sales";
                break;
            case 2:
                this.department = "dev";
                break;
            case 3:
                this.department = "acct";
                break;
            default:
                this.department = "general";
                break;
        }
    }

    /**
     * Genera una contraseña aleatoria.
     *
     * @param length longitud de la contraseña
     * @return contraseña generada
     */
    private String randomPassword(final int length) {
        final String set = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890#$&@*";
        final char[] passwordArray = new char[length];
        for (int i = 0; i < length; i++) {
            final int rand = (int) (Math.random() * set.length());
            passwordArray[i] = set.charAt(rand);
        }
        return new String(passwordArray);
    }

    /**
     * Genera el correo institucional.
     */
    public void generateEmail() {
        this.password = this.randomPassword(DEFAULT_PWD_LEN);
        this.userEmail = this.firstName.toLowerCase(Locale.ROOT)
                + this.lastName.toLowerCase(Locale.ROOT)
                + "@" + this.department + ".espol.edu.ec";
    }
}
