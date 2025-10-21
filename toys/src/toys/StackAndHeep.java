package toys;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Random;

public class StackAndHeep {

	int val;
	int res;
	
	public StackAndHeep(int x) {
		val = x;
		res = 1;
	}
	
	static int factorial(int n) {
		if(n == 1) {
			return 1;
		}
		
		int x = factorial(n);
		int res = n * x;
		return res;
	}
	
	
	static class MyString {
		int len;
		char[] data;
		
		MyString() {
			data = new char[10];
			len = 10;
		}
		
		void setCharAt(int pos) {
			if(pos >= len) {
				char[] newData = new char[len*2];
				System.arraycopy(data, 0, newData, 0, len);
				data = newData;
				len = len*2;
			}
		}
	}
	
	
	static void g(StackAndHeep heep) {
		if(heep.val == 1) {
			heep.res = 1;
		}
		else {
			int tmp = heep.val;
			heep.val--;
			g(heep);
			heep.val *= tmp;
		}
	}

	public static void mainold(String [] args) {
		for(int a0 = Short.MIN_VALUE;a0<=Short.MAX_VALUE;++a0) {
			for(int b0 = Short.MIN_VALUE;b0<=Short.MAX_VALUE;++b0) {
				{
					short a = (short) a0;
					short b = (short) b0;
					a = (short) (a + b);
					b = (short) (a - b);
					a = (short) (a - b);
					if(b!=a0 || a!=b0) {
						System.out.println(" "+a0+"<->"+b0+"!="+a+" b"+b);
					}
				}
			}
		}

		
		
		int m = 5;
		
		//StackAndHeep snh = new StackAndHeep(m);
		//int ret = factorial(m);
//		g(snh);
		//System.out.println(snh.res);
		
		Random rnd = new Random();
		NumberFormat nf = NumberFormat.getIntegerInstance();
		nf.setMinimumIntegerDigits(3);
		for(int i=0;i<10;++i) {
			int val = rnd.nextInt(1000);
			String s = String.format("%03d",val);
			int digits[] = new int[3];
			digits[0] = Integer.valueOf(s.substring(0,1));
			digits[1] = Integer.valueOf(s.substring(1,2));
			digits[2] = Integer.valueOf(s.substring(2,3));	

			int digits2[] = new int[3];
			digits2[0] = (val/100) % 10;
			digits2[1] = (val/10) % 10;
			digits2[2] = val % 10;

			String s2 = nf.format(val);
			System.out.println(s+ "\t" + s2 + "\t"+digits[0]+ "\t"+digits[1]+ "\t"+digits[2]
					+ "\t"+digits2[0]+ "\t"+digits2[1]+ "\t"+digits2[2]);		
			
			
		}
		double x = 0.7311976448002897; 
		double y = 0.6821656721343501;
		System.out.println(x*x+y*y);
		
		
	}
	
	public static double[] Function_Angle_Cal_By_CoSine(double[] A, double[] L)
	{
	    if (L[0] != 0 && L[1] != 0 && L[2] != 0)
	    {
	        if (A[0] == 0)
	        {
	            A[0] = Math.acos((L[0] * L[0] + L[1] * L[1] - L[2] * L[2]) / (2 * L[0] * L[1])) * (180 / Math.PI);
	        }
	        if (A[1] == 0)
	        {
	            A[1] = Math.acos((L[0] * L[0] + L[2] * L[2] - L[1] * L[1]) / (2 * L[0] * L[2])) * (180 / Math.PI);
	        }
	        if (A[2] == 0)
	        {
	            A[2] = Math.acos((L[1] * L[1] + L[2] * L[2] - L[0] * L[0]) / (2 * L[1] * L[2])) * (180 / Math.PI);
	        }
	    }
	    return A;
	}
	
	public static void main(String [] args) {
		double[] L = new double[]{ 12.0, 5.0, 16.989 };
	    double[] A = new double[]{ 80, 0, 0 };
	    
	    A = Function_Angle_Cal_By_CoSine(A,L);
	    System.out.println(Arrays.toString(A));
	}
}
