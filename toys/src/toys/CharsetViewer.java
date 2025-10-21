package toys;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class CharsetViewer {

	static String getCategory(int i) {
		String cat = switch ((byte) i) {
		case Character.COMBINING_SPACING_MARK -> "Mc";
		case Character.CONNECTOR_PUNCTUATION -> "Pc";
		case Character.CONTROL -> "Cc";
		case Character.CURRENCY_SYMBOL -> "Sc";
		case Character.DASH_PUNCTUATION -> "Pd";
		case Character.DECIMAL_DIGIT_NUMBER -> "Nd";
		case Character.ENCLOSING_MARK -> "Me";
		case Character.END_PUNCTUATION -> "Pe";
		case Character.FINAL_QUOTE_PUNCTUATION -> "Pf";
		case Character.FORMAT -> "Cf";
		case Character.INITIAL_QUOTE_PUNCTUATION -> "Pi";
		case Character.LETTER_NUMBER -> "Nl";
		case Character.LINE_SEPARATOR -> "Zl";
		case Character.LOWERCASE_LETTER -> "Ll";
		case Character.MATH_SYMBOL -> "Sm";
		case Character.MODIFIER_LETTER -> "Lm";
		case Character.MODIFIER_SYMBOL -> "Sk";
		case Character.NON_SPACING_MARK -> "Mn";
		case Character.OTHER_LETTER -> "Lo";
		case Character.OTHER_NUMBER -> "No";
		case Character.OTHER_PUNCTUATION -> "Po";
		case Character.OTHER_SYMBOL -> "So";
		case Character.PARAGRAPH_SEPARATOR -> "Zp";
		case Character.PRIVATE_USE -> "Co";
		case Character.SPACE_SEPARATOR -> "Zs";
		case Character.START_PUNCTUATION -> "Ps";
		case Character.SURROGATE -> "Cs";
		case Character.TITLECASE_LETTER -> "Lt";
		case Character.UNASSIGNED -> "Cn";
		case Character.UPPERCASE_LETTER -> "Lu";
		default -> "??";
		};

		return cat;
	}

	public static void main(String[] args) {
		
		try (PrintWriter pw = new PrintWriter("zap")) {
			for (char i = 32; i < 8192; ++i) {
				if(Character.isLetter(i) != Character.isJavaIdentifierStart(i) )
				pw.printf("%04x\t|%s|\t%s %s\t%s\t%s%n", 
						(int) i, 
						Character.toString(i), 
						getCategory(Character.getType(i)),
						Character.isLetter(i) ? "y" : "n",
						Character.isJavaIdentifierStart(i) ? "y" : "n",
						Character.getName(i));
			}
		} catch (Exception exception) {
			System.out.println(exception);
		}
	}

}
