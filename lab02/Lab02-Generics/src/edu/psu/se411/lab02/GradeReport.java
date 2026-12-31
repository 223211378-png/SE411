package edu.psu.se411.lab02;

public class GradeReport {

    public static Pipeline<String, String> build() {
        return Pipeline.<String>start()
                .then(new ParseLine())
                .then(student -> student.withSecond(letterFor(student.getSecond())))
                .then(student -> student.getFirst().toUpperCase() + ": " + student.getSecond());
    }

    private static String letterFor(int grade) {
        if (grade >= 90) {
            return "A";
        }
        if (grade >= 80) {
            return "B";
        }
        if (grade >= 70) {
            return "C";
        }
        if (grade >= 60) {
            return "D";
        }
        return "F";
    }
}
