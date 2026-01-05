package w7;

/**
 * Calculates grade related values.
 */

public class GradeCalculator {

    /**
     * Calculates the average of given grades.
     * @param grades array of grades
     * @return average grade, or 0 if empty/null
     */
    public double calculateAverage(int[] grades) {
        if (grades == null || grades.length == 0) return 0;

        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.length;
    }
}
