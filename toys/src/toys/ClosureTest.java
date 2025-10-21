package toys;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.function.UnaryOperator;
import org.junit.jupiter.api.Test;

class ClosureTest {

	String printer(String s, UnaryOperator<String> fun) {
		return fun.apply(s);
	}
	
	@Test
	void testClosure() {
		final  String  tail = " and eggs";
		UnaryOperator<String> fun = (str) -> str + tail;
		var res = printer("bacon", fun);
		assertEquals("bacon and eggs", res);
	}

}
