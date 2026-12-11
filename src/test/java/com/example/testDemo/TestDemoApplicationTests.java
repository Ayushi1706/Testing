package com.example.testDemo;

import org.assertj.core.api.Assertions;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

import static java.beans.Beans.isInstanceOf;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@SpringBootTest
class TestDemoApplicationTests {

//	@BeforeAll
//    static void initAll() {
//		System.out.println("Before All Tests");
//	}
//
//	@BeforeEach
//	void setUp() {
//		System.out.println("Before Each Test");
//	}
//
//	@AfterEach
//	void tearDown() {
//		System.out.println("After Each Test");
//	}
//
//	@AfterAll
//	static void tearDownAll() {
//		System.out.println("After All Tests");
//	}
//
//	@Test
////	@Disabled
//	void contextLoads() {
//	}
//	@Test
//	@DisplayName("Test Two")
//	void testTwo(){
//
//	}
//
//	@Test
//	void testAdd(){
//		int a = 5;
//		int b = 3;
//		// JUNIT
////		Assertions.assertEquals(8, add(a, b));
//
//		//ASSERTJ
//		Assertions.assertThat(add(a, b))
//				.isEqualTo(8)
//				.isCloseTo(9, Offset.offset(1));
//	}
//	@Test
//	void testDivideIfDivisorIsZero(){
//		int a = 10;
//		int b = 0;
//
//
//		//ASSERTJ
//		assertThatThrownBy(() -> divideTwoNo(a, b))
//				.isInstanceOf(ArithmeticException.class);
//	}
//
//	double divideTwoNo(int a, int b) {
//		return a / b;
//	}
//
//	int add(int a, int b){
//		return  a+b;
//	}

}
