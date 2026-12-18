package TestNG;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {
    @Test
    void testMethod1() {
        System.out.println("test method");
        SoftAssert sa = new SoftAssert();
        //assertEquals and not assertNotEquals takes two parameters of any type and compare both
        sa.assertEquals(123,345);
        sa.assertEquals("123","123");
        sa.assertNotEquals(123,345);
        sa.assertNotEquals("test", "test");

        //assertTrue and assertFalse takes single parameter that can be boolean or relational expression
        sa.assertTrue(false);
        sa.assertFalse(false);

        //Assert.fail() is used to intentionally fail a test
        sa.fail();
    }
}
