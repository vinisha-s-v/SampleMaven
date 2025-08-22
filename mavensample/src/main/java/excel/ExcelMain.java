package excel;

import java.io.IOException;

public class ExcelMain {
	

		public static void main(String[] args) throws IOException {
			
			String s=ExcelCodeDemo.readStringData(0, 1);
			System.out.println(s);
			String s1=ExcelCodeDemo.readIntegerData(2, 2);
			System.out.println(s1);
			

		}


}
