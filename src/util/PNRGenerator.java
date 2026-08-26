package util;

import java.util.Random;

public class PNRGenerator {

	    public static long generatePNR() {

	        Random random = new Random();

	        return 1000000000L
	                + random.nextInt(900000000);
	    }
}
