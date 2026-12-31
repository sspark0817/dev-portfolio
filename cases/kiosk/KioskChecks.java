import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class KioskChecks {
    private static int passed;
    private static void check(boolean condition, String name) {
        if (!condition) throw new AssertionError(name);
        System.out.println("PASS " + name);
        passed++;
    }
    public static void main(String[] args) {
        var input = new InputCheck();
        var output = new ByteArrayOutputStream();
        PrintStream console = System.out;
        boolean low;
        try (var capture = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            low = input.isValidMenu(0, 4);
        } finally {
            System.setOut(console);
        }
        check(!low, "0 rejected");
        check(output.toString(StandardCharsets.UTF_8).contains("1번부터 4번"), "valid range reported");
        check(input.isValidMenu(1, 4), "lower bound");
        check(input.isValidMenu(4, 4), "upper bound");
        check(!input.isValidMenu(5, 4), "5 rejected");
        var option = new Option();
        check("HOT".equals(option.getOption(1)), "HOT");
        check("ICED".equals(option.getOption(2)), "ICED");
        check("INVALID".equals(option.getOption(3)), "unsupported option");
        System.out.println(passed + "/8 passed");
    }
}
