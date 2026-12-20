package startupCodeLab11Part2.prob11b;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LambdaLibrary {

    public static final Function<List<Employee>, String> EMPLOYEE_NAMES =
            list -> list.stream()
                    .filter(e -> e.getSalary() > 100000)
                    .filter(e -> e.getLastName().compareToIgnoreCase("M") > 0)
                    .map(e -> e.getFirstName() + " " + e.getLastName())
                    .sorted()
                    .collect(Collectors.joining(", "));
}