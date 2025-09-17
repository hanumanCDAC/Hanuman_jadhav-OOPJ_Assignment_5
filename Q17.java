import java.util.*;
import java.util.stream.*;

class Q17 {
    public static void main(String[] args) {
        List<String> grades = Arrays.asList("A", "B", "A", "C", "B", "A");

        // Count frequency in one line
        Map<String, Long> gradeCount = grades.stream()
                .collect(Collectors.groupingBy(g -> g, Collectors.counting()));

        // Print distribution
        System.out.println("Grade Distribution: " + gradeCount);
    }
}
