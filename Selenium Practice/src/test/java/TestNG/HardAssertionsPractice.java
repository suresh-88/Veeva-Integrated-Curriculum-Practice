package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionsPractice {
    @Test
    void testMethod1() {
        System.out.println("test method");

        //assertEquals and not assertNotEquals takes two parameters of any type and compare both
        Assert.assertEquals(123,345);
        Assert.assertEquals("123","123");
        Assert.assertNotEquals(123,345);
        Assert.assertNotEquals("test", "test");

        //assertTrue and assertFalse takes single parameter that can be boolean or relational expression
        Assert.assertTrue(false);
        Assert.assertFalse(false);

        //Assert.fail() is used to intentionally fail a test
        Assert.fail();
    }
}
