package virgilistrate.U5D3;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class U5d3ApplicationTests {

	@Autowired
	private AnnotationConfigApplicationContext ctx;

	@BeforeAll
	static void initialSetup() {
		System.out.println("BEFORE ALL");
	}

	@AfterAll
	static void cleanUp() {
		System.out.println("AFTER ALL");
	}

	@BeforeEach
	void beforeEach() {
		System.out.println("BEFORE EACH");
	}

	@AfterEach
	void afterEach() {
		System.out.println("AFTER EACH");
	}

	@ParameterizedTest
	@CsvSource({"pizza_margherita", "salami_pizza", "lemonade", "wine"})
	void testBeansExist(String beanName) {
		assertEquals(true, ctx.containsBean(beanName));
	}

	@Test
	void testPizzaListSize() {
		Object bean = ctx.getBean("pizzas");
		int size = ((java.util.List<?>) bean).size();
		assertEquals(4, size);
	}

	@Test
	void testDrinksListSize() {
		Object bean = ctx.getBean("drinks");
		int size = ((java.util.List<?>) bean).size();
		assertEquals(3, size);
	}

	@Test
	void testTable1Exists() {
		assertEquals(true, ctx.containsBean("Tavolo1"));
	}

	@Test
	void testMissingBeanThrows() {
		assertThrows(org.springframework.beans.factory.NoSuchBeanDefinitionException.class,
				() -> ctx.getBean("non_esiste"));
	}
}
