package toys;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

final class EnumTest {
	static final int NUMSYMBOLS = Integer.MAX_VALUE/100;

	static final int ZERO_I =0, ONE_I =1, TWO_I =2, THREE_I =3, FOUR_I =4;
	static final int FIVE_I =5, SIX_I =6, SEVEN_I =7, EIGHT_I =8, NINE_I =9;

    enum Symbol {
    	ZERO (ZERO_I), ONE (ONE_I), TWO (TWO_I), THREE (THREE_I), FOUR (FOUR_I),
    	FIVE (FIVE_I), SIX (SIX_I), SEVEN (SEVEN_I), EIGHT (EIGHT_I), NINE (NINE_I);
    	final int code;
    	Symbol(int num) {
    		code = (short) num;
    	}
		public final int getCode() {
			return code;
		}
    }

    int numZero;
    int numOne;
    int numTwo;
    int numThree;
    int numFour;
    int numFive;
    int numSix;
    int numSeven;
    int numEight;
    int numNine;
    
    List<Symbol> tape = new ArrayList<>(NUMSYMBOLS);
    Symbol[] symbolArray;
    List<Integer> inttape = new ArrayList<>(NUMSYMBOLS);
    int[] intArray;
    EnumTest() {
		Random rnd = new Random();
		
		intArray = new int[NUMSYMBOLS];
		
    	for(int i=0;i<NUMSYMBOLS;++i) {
    		int n = rnd.nextInt();
    		//int p = rnd.nextInt(10);
    		String s = Integer.toString(n >=0 ? n : -n);
    		int m = s.codePointAt(0) -48;
    		switch(m) {
    		case 0: tape.add(Symbol.ZERO); break;
    		case 1: tape.add(Symbol.ONE); break;
    		case 2: tape.add(Symbol.TWO); break;
    		case 3: tape.add(Symbol.THREE); break;
    		case 4: tape.add(Symbol.FOUR); break;
    		case 5: tape.add(Symbol.FIVE); break;
    		case 6: tape.add(Symbol.SIX); break;
    		case 7: tape.add(Symbol.SEVEN); break;
    		case 8: tape.add(Symbol.EIGHT); break;
    		case 9: tape.add(Symbol.NINE); break;
    		}
    		inttape.add(m);
    		intArray[i] = m;
    	}
    	symbolArray = tape.toArray(new Symbol[tape.size()]);
    }
    
	void reset() {
		numZero = 0;
		numOne = 0;
		numTwo = 0;
		numThree = 0;
		numFour = 0;
		numFive = 0;
		numSix = 0;
		numSeven = 0;
		numEight = 0;
		numNine = 0;
	}
   
    	final void testEnum() {
    		for(int i=0;i<NUMSYMBOLS;++i) {
    			Symbol sym = symbolArray[i];
    			testEnum(sym);
    		}
    	}

		/**
		 * @param sym
		 */
		private void testEnum(Symbol sym) {
			switch(sym) {
			case ZERO:	++numZero;	break;
			case ONE:   ++numOne;break;
			case TWO:   ++numTwo;break;
			case THREE: ++numThree; break;
			case FOUR:  ++numFour; break;
			case FIVE:  ++numFive; break;
			case SIX:   ++numSix; break;
			case SEVEN: ++numSeven; break;
			case EIGHT: ++numEight; break;
			case NINE:  ++numNine; break;
			default: break;    			
			}
		}
    
    	void testEnumCode() {
    		for(int i=0;i<NUMSYMBOLS;++i) {
    			Symbol sym = symbolArray[i];
    			testCode(sym);
    		}
    	}

		/**
		 * @param sym
		 */
		private void testCode(Symbol sym) {
			switch(sym.getCode()) {
			case ZERO_I:  ++numZero;  break;
			case ONE_I:   ++numOne;   break;
			case TWO_I:   ++numTwo;   break;
			case THREE_I: ++numThree; break;
			case FOUR_I:  ++numFour;  break;
			case FIVE_I:  ++numFive;  break;
			case SIX_I:   ++numSix;   break;
			case SEVEN_I: ++numSeven; break;
			case EIGHT_I: ++numEight; break;
			case NINE_I:  ++numNine;  break;
			default:
				break;    			
			}
		}

       	void testOrdinal() {
    		for(int i=0;i<NUMSYMBOLS;++i) {
    			Symbol sym = symbolArray[i];
    			testOrdinal(sym);
    		}
    	}

		/**
		 * @param sym
		 */
		private void testOrdinal(Symbol sym) {
			switch(sym.ordinal()) {
			case ZERO_I:  ++numZero;  break;
			case ONE_I:   ++numOne;   break;
			case TWO_I:   ++numTwo;   break;
			case THREE_I: ++numThree; break;
			case FOUR_I:  ++numFour;  break;
			case FIVE_I:  ++numFive;  break;
			case SIX_I:   ++numSix;   break;
			case SEVEN_I: ++numSeven; break;
			case EIGHT_I: ++numEight; break;
			case NINE_I:  ++numNine;  break;
			default:
				break;    			
			}
		}

    	void testInteger() {
    		for(int i=0;i<NUMSYMBOLS;++i) {
    			int num = intArray[i];
//    		for(int num:inttape) {
    			testInteger(num);
    		}
    	}

		/**
		 * @param num
		 */
		private void testInteger(int num) {
			switch(num) {
			case ZERO_I:	++numZero;	break;
			case ONE_I:   ++numOne;break;
			case TWO_I:   ++numTwo;break;
			case THREE_I: ++numThree; break;
			case FOUR_I:  ++numFour; break;
			case FIVE_I:  ++numFive; break;
			case SIX_I:   ++numSix; break;
			case SEVEN_I: ++numSeven; break;
			case EIGHT_I: ++numEight; break;
			case NINE_I:  ++numNine; break;
			default:
				break;    			
			}
		}

    public static void main(String[] args) {
    	final EnumTest tester = new EnumTest();
    	
    	long totalEnum = 0;
    	long totalCode = 0;
    	long totalOrdinal = 0;
    	long totalInt = 0;
    	
    	tester.reset();
    	totalEnum += time("enum", new Runnable() {
            public void run() {
                tester.testEnumCode();
            }
        });
    	tester.report();
    	
    	for(int i=0;i<10;++i) {
    	tester.reset();
    	totalEnum += time("enum", new Runnable() {
            public void run() {
                tester.testEnum();
            }
        });
    	tester.reset();
        totalCode += time("code", new Runnable() {
            public void run() {
                tester.testEnumCode();
            }
        });
    	tester.reset();
        totalOrdinal += time("ord", new Runnable() {
            public void run() {
                tester.testOrdinal();
            }
        });
    	tester.reset();
        totalInt += time("int", new Runnable() {
            public void run() {
                tester.testInteger();
            }
        });
        
    	}

    	System.out.format("Totals enum %,d code %,d ordinal %,d int %,d%n", totalEnum,totalCode, totalOrdinal, totalInt);

    	System.out.format("Percentages enum %2.0f code %2.0f ordinal %2.0f int %2.0f%n", 
    			totalEnum/((double)totalEnum)*100,totalCode/((double)totalEnum)*100,
    			totalOrdinal/((double)totalEnum)*100, totalInt/((double)totalEnum)*100);

    }



    private void report() {
    	System.out.printf("0: %,d 1: %,d 2: %,d 3: %,d 4: %,d%n5: %,d 6: %,d 7: %,d 8: %,d 9: %,d%n",
    	    	   numZero, numOne, numTwo, numThree, numFour,
    	    	   numFive, numSix, numSeven, numEight, numNine);
    	
    	for(Symbol sym:Symbol.values()) {
    		System.out.println("Symbol "+ sym + " "+sym.ordinal());
    	}
	}
	private static long time(String name, Runnable runnable) {
        long startTime = System.nanoTime();
        runnable.run();
        final long diff = System.nanoTime() - startTime;
		System.out.format("%s:\t %,10d ns%n",name, diff );
		return diff;
    }
}