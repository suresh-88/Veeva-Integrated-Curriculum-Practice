package TestNG;

import org.testng.annotations.*;

public class AnnotationsPractice {

    @BeforeSuite
    void method1() {
        System.out.println("This is before suite");
    }

    @AfterSuite
    void method2() {
        System.out.println("This is after suite ");
    }

    @Test
    void method3() {
        System.out.println("test method - 1");
    }

    @Test
    void method4() {
        System.out.println("test method - 2");
    }

    @BeforeMethod
    void method5() {
        System.out.println("this is before test method");
    }

    @AfterMethod
    void method6() {
        System.out.println("this is after test method");
    }

    @BeforeClass
    void method7() {
        System.out.println("this is before class");
    }

    @AfterClass
    void method8() {
        System.out.println("this is after class");
    }

    @BeforeTest
    void method9() {
        System.out.println("this is before test");
    }

    @AfterTest
    void method10() {
        System.out.println("this is after test");
    }
}
