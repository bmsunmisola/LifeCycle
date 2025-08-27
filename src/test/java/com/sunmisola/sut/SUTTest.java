package com.sunmisola.sut;

import org.junit.jupiter.api.*;

import java.time.Duration;

import static java.time.Duration.ofMillis;
import static org.junit.jupiter.api.Assertions.*;

class SUTTest {

    private SUT systemUnderTest;
    private static ResourceForAllTests resourceForAllTests;

//    @BeforeAll
//    static void setUpClass(){
//        resourceForAllTests = new ResourceForAllTest("Before All Tests can begin");
//    }
//
//    @BeforeEach
//    void setUp(){
//        systemUnderTest = new SUT("Start of Individual Test Case");
//    }

    @Test
//  @Disabled("This feature is under construction")
    void canReceiveRegularWorkTest() {
        boolean canReceiveRegularWork = systemUnderTest.canReceiveRegularWork();
        assertTrue(canReceiveRegularWork);
    }

    @Test
    @DisplayName("Workers Test")
//  @Disabled
    void additionalWorkTest(){
        boolean canReceiveAdditionalWork = systemUnderTest.canReceiveAdditionalWork();
        assertFalse(canReceiveAdditionalWork);
    }

    @Test
    @DisplayName("A job is executed within a timeout")
    void testTimeout() throws InterruptedException{
        systemUnderTest.addJob(new Job("Job 1"));
        assertTimeout(ofMillis(500), ()->
                systemUnderTest.run());

    }

//  @Test
//  void canReceiveAdditionalWorkTest() {
//
//  }

//  @Test
//  void itShouldClose() {
//
//  }

    @AfterEach
    void tearDown(){
        systemUnderTest.close();
    }
//
//
//    @AfterAll
//    static void tearDownClass(){
//        resourceForAllTests.close();
}
