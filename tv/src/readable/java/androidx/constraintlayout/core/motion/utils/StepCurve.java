package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.util.Arrays;

public class StepCurve extends Easing {
    private static final boolean DEBUG = false;
    MonotonicCurveFit mCurveFit;

    public StepCurve(String text) {
        super.str = text;
        double[] values = new double[text.length() / 2];
        int number = text.indexOf(40) + 1;
        int number2 = text.indexOf(44, number);

        int number3;
        for (number3 = 0; number2 != -1; number3++) {
            values[number3] = Double.parseDouble(text.substring(number, number2).trim());
            number = number2 + 1;
            number2 = text.indexOf(44, number);
        }

        values[number3] = Double.parseDouble(text.substring(number, text.indexOf(41, number)).trim());
        this.mCurveFit = genSpline(Arrays.copyOf(values, number3 + 1));
    }

    private static MonotonicCurveFit genSpline(String text) {
        String[] strings = text.split("\\s+");
        int number = strings.length;
        double[] values = new double[number];

        for (int index = 0; index < number; index++) {
            values[index] = Double.parseDouble(strings[index]);
        }

        return genSpline(values);
    }

    private static MonotonicCurveFit genSpline(double[] values) {
        int number = values.length * 3 - 2;
        int number2 = values.length - 1;
        double amount = 1.0 / number2;
        double[][] values2 = new double[number][1];
        double[] values3 = new double[number];

        for (int index = 0; index < values.length; index++) {
            double amount2 = values[index];
            int number3 = index + number2;
            values2[number3][0] = amount2;
            double amount3 = index * amount;
            values3[number3] = amount3;
            if (index > 0) {
                number3 = number2 * 2 + index;
                values2[number3][0] = amount2 + 1.0;
                values3[number3] = amount3 + 1.0;
                number3 = index - 1;
                values2[number3][0] = amount2 - 1.0 - amount;
                values3[number3] = amount3 - 1.0 - amount;
            }
        }

        MonotonicCurveFit monotonicCurveFit = new MonotonicCurveFit(values3, values2);
        PrintStream printStream = System.out;
        StringBuilder builder = new StringBuilder();
        builder.append(" 0 ");
        builder.append(monotonicCurveFit.getPos(0.0, 0));
        printStream.println(builder.toString());
        StringBuilder builder2 = new StringBuilder();
        builder2.append(" 1 ");
        builder2.append(monotonicCurveFit.getPos(1.0, 0));
        printStream.println(builder2.toString());
        return monotonicCurveFit;
    }

    public double get(double amount) {
        return this.mCurveFit.getPos(amount, 0);
    }

    public double getDiff(double amount) {
        return this.mCurveFit.getSlope(amount, 0);
    }
}
