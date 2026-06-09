package DesignPattern.Effective;

import org.junit.Test;

import static org.junit.Assert.*;

public class PhoneNumberTest {

    @Test
    public void testTransitive() {
        PhoneNumber x = PhoneNumber.of(123, 1234);
        PhoneNumber y = PhoneNumber.of(123, 1234);
        PhoneNumber z = PhoneNumber.of(123, 1234);
        assertTrue(x.equals(y));
        assertTrue(y.equals(z));
        assertTrue(x.equals(z));
    }

}