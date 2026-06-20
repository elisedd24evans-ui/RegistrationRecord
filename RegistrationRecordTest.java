import org.example.RegistrationRecord;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class RegistrationRecordTest {
    @Test
    public void testWhenSetNameIsCalledTheNameChanges() {
        RegistrationRecord registrationRecord = new RegistrationRecord("Elisedd", "Evans", "Mini", "EL55EDD");
        registrationRecord.setFirstName("Elisedd");
        assertEquals("Elisedd", registrationRecord.getFirstName());
    }

    @Test
    public void testWhenSetLastNameIsCalledInCorrectFormat() {
        RegistrationRecord registrationRecord = new RegistrationRecord("Elisedd", "Evans", "Mini", "EL55EDD");
        assertEquals("First Name: Elisedd \nLast Name: Evans \nCar: Mini \nLicense Plate: EL55EDD \n", registrationRecord.printRegistrationRecord());
    }
}
