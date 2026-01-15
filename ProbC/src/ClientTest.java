import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class ClientTest {

	static private String[][] stdiotests = { { "00:01:15\nasSeconds\n", "75\n" }, { "75\nasTime\n", "00:01:15\n" },
			{ "13:27:15\nadd\n1\n", "00:00:00\n" }, { "13:27:15\nadd\n00:00:02\n", "00:00:01\n" }, };

	static private ByteArrayOutputStream setIOstreams(String input) {
		System.setIn(new ByteArrayInputStream(input.getBytes()));
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		PrintStream ps = new PrintStream(os);
		System.setOut(ps);
		return os;
	}

	@Test
	public void testCase0() {
		for (String[] test : stdiotests) {
			String input = test[0];
			String expected = test[1];
			ByteArrayOutputStream os = setIOstreams(input);
			Client.main(null);
			assertEquals(expected, os.toString());
		}
	}
}
