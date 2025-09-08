package utils;

import java.util.Random;

public class Helper {
	 public static String generateEmailId() {
	        Random random = new Random();
	        int num = random.nextInt(10000);
	        return "test" + num;
	    }
}
