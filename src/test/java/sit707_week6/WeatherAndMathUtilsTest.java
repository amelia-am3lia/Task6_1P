package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {

	@Test
	public void testStudentIdentity() {
		String studentId = "222156077";
		Assert.assertNotNull("Student ID is null", studentId);
	};
	@Test
	public void testStudentName() {
		String studentName = "Amelia Southam";
		Assert.assertNotNull("Student name is null", studentName);
	};
	
	 // 1... catch exception for negative wind  
	  @Test(expected = IllegalArgumentException.class) 
	  public void testWeatherAdviceThrowNegativeWind() {
		  double wind = -1; double rain = 2;
		  WeatherAndMathUtils.weatherAdvice(wind, rain); 
	  };
	  
	  // catch exception for negative rain
	  @Test(expected = IllegalArgumentException.class) public void
	  testWeatherAdviceThrowNegativeRain() { 
		  double wind = 2; double rain = -1;
		  WeatherAndMathUtils.weatherAdvice(wind, rain); 
	  };
	  
	  // 2... weather advice as all clear for wind and rain
	 @Test
	public void testWeatherAdviceAllClearBoth() {
		double wind = 20;
		double rain = 2;
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(wind, rain));
	};

	// 3...	weather advice as cancel for wind
	@Test
	public void testWeatherAdviceCancelDangerousWind() {
		double wind = 75;
		double rain = 2;
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(wind, rain));
	};
	
	// weather advice as cancel for rain
	@Test
	public void testWeatherAdviceCancelDangerousRain() {
		double wind = 20;
		double rain = 7;
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(wind, rain));
	};
	
	// weather advice as cancel for both wind and rain being concerning
	@Test
	public void testWeatherAdviceCancelConcerningWindandRain() {
		double wind = 46;
		double rain = 5;
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(wind, rain));
	};

	// 4... weather advice as warn for wind
	@Test
	public void testWeatherWarnWind() {
		double wind = 46;
		double rain = 2;
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(wind, rain));
	};
	
	// weather advice as warn for wind - check for failure
	@Test
	public void testWeatherWarnWindFail() {
		double wind = 4;
		double rain = 2;
		Assert.assertNotEquals("WARN", WeatherAndMathUtils.weatherAdvice(wind, rain));
	};
	
	// weather advise as warn for rain
	@Test
	public void testWeatherWarnRain() {
		double wind = 15;
		double rain = 5;
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(wind, rain));
	};
	
	// weather advice as warn for rain - check for failure 
	@Test
	public void testWeatherWarnRainFail() {
		double wind = 15;
		double rain = 0;
		Assert.assertNotEquals("WARN", WeatherAndMathUtils.weatherAdvice(wind, rain));
	};

	// 5... check if number is even, even number input
	@Test
	public void testIsEvenTrue() {
		int number = 6;
		Assert.assertTrue(WeatherAndMathUtils.isEven(number));
	};

	// 6... check if number is even, odd number input
	@Test
	public void testIsEvenFalse() {
		int number = 5;
		Assert.assertFalse(WeatherAndMathUtils.isEven(number));
	};

	// 7... check if number is prime, prime number input
	@Test
	public void testIsPrimeTrue() {
		int number = 7;
		Assert.assertTrue(WeatherAndMathUtils.isPrime(number));
	};
	
	// check if number is prime, should be true for 1
	@Test
	public void testIsPrimeOne() {
		int number = 1;
		Assert.assertTrue(WeatherAndMathUtils.isPrime(number));
	};
	
	// check if number is prime, non-prime number input
	@Test
	public void testIsPrimeFalse() {
		int number = 12;
		Assert.assertFalse(WeatherAndMathUtils.isPrime(number));
	};
}
