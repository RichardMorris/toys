package toys;

import java.util.Optional;

public class ReadNumber {
	static boolean A[];
	static void set(long p) {
		A[(int) (p-1)/2] = true;
	}
	
	enum Code { Yes, No }
	record CodeAndValue ( Code c, double value) {};
	
	public CodeAndValue safeSquareRoot(double input) {
		if(input >=0) {
			return new CodeAndValue(Code.Yes,Math.sqrt(input));
		}
		else {
			return new CodeAndValue(Code.No, 0.0);
		}
	}
		
	public void calcRoots() {
		for(int i=0;i<10;++i) {
			double val = 2.0*Math.random() - 1.0;
			CodeAndValue res = safeSquareRoot(val);
			if(res.c==Code.Yes) {
				System.out.printf("Square root of %6.3f is %6.3f%n",val,res.value);
			}
			else {
				System.out.printf("Square root of %6.3f can not be caculated.%n",val);				
			}
		}
	}
	
	public Optional<Double> optionalSquareRoot(double input) {
		if(input >=0) {
			return Optional.of(Math.sqrt(input));
		}
		else {
			return Optional.empty();
		}
	}

	public void calcOptionalRoots() {
		for(int i=0;i<10;++i) {
			double val = 2.0*Math.random() - 1.0;
			Optional<Double> opt = optionalSquareRoot(val);
			opt.ifPresentOrElse(
				// case to run if value present
				res1 -> 
				System.out.printf("Square root of %6.3f is %6.3f%n",val,res1), 
				// case to run if value is not present
				() ->
				System.out.printf("Square root of %6.3f can not be caculated%n",val)
				);
		}
	}
	

	public void printOptionalRoots() {
		for(int i=0;i<10;++i) {
			double val = 2.0*Math.random() - 1.0;
			Optional<Double> opt = optionalSquareRoot(val);
			System.out.println(
				opt.map(		// string to return if value present
						res -> 
						String.format("Square root of %6.3f is %6.3f",val,res))
				.orElse(
						String.format("Square root of %6.3f can not be caculated",val)));
		}
	}

	static boolean get(long p) {
		return A[(int) (p-1)/2];
	}
	public static void main(String[] args) {
		
		Object[] strs = {"foo",1,"wow"};
		
		ReadNumber rn = new ReadNumber();
		rn.printOptionalRoots();
		/*
		String s = "EMAIL VIRUS MOUSE POPUP ENTER";
		s="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		s.chars().map(c -> c - 19)
			.map(c -> c < 65 ? c + 26 : c)
			.map(c->c<32?32:c)
			.forEach(c->System.out.printf("%c",c));
		s.chars().forEach(c->System.out.printf("%d %c%n",c,c));
		*/
		long n = 782566270;
		double remd = n;
		long remi = n;
		long mul = 1;
		A = new boolean[(int) (n/2)];
		for(int i=0;i<n/2;++i) {
			A[i] = false;
		}
		//List<Integer> primes = new ArrayList<>();
		//primes.add(2);
		for(long p = 3 ; p < n; p+=2) {
//			System.out.println(""+p+"\t"+get(157));
			if(get(p)) continue;
			else {
				//System.out.println("Prime " + i);
				//primes.add(p);
				if(p==79) {
					System.out.println(""+p+"\t"+get(157));					
				}
				for(long j=p; j< n; j+=p+p) {
//					if(j == 157) {
//						System.out.println("Error "+j+" "+p);
//					}
					set(j);
				}
				if(n % p == 0) {
//					System.out.println("Factor "+p);
					long prod = p;
					long pow = 1;
					while( n % (prod * p) == 0){
						prod = prod * p;
						++pow;
					}
					remd /= prod;
					remi /= prod;
					mul *= prod;
					System.out.println("Factor "+p+"^"+pow+"="+prod+" rem "+remd + " "+ remi+" +"+ mul);
				}
			}
//			else {
//				System.out.println("Factor i" + i + " is "+ opt.get());			
//			}
		}
//		System.out.println(primes);
		System.out.println(mul);
	}
}
