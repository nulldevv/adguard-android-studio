package ch.qos.logback.classic.pattern;

import java.io.PrintStream;

public class TargetLengthBasedClassNameAbbreviator implements Abbreviator {
    final int targetLength;

    public TargetLengthBasedClassNameAbbreviator(int targetLength) {
        this.targetLength = targetLength;
    }

    public static int computeDotIndexes(String text, int[] indices) {
        int number = 0;
        int number2 = 0;

        while (true) {
            number = text.indexOf(46, number);
            if (number == -1 || number2 >= 16) {
                return number2;
            }

            indices[number2] = number;
            number2++;
            number++;
        }
    }

    public static void printArray(String text, int[] indices) {
        System.out.print(text);

        for (int index = 0; index < indices.length; index++) {
            PrintStream printStream = System.out;
            if (index == 0) {
                printStream.print(indices[index]);
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append(", ");
                builder.append(indices[index]);
                printStream.print(builder.toString());
            }
        }

        System.out.println();
    }

    public String abbreviate(String text) {
        StringBuilder builder = new StringBuilder(this.targetLength);
        if (text != null) {
            if (text.length() < this.targetLength) {
                return text;
            } else {
                int[] indices = new int[16];
                int[] indices2 = new int[17];
                int number = computeDotIndexes(text, indices);
                if (number == 0) {
                    return text;
                } else {
                    this.computeLengthArray(text, indices, indices2, number);

                    for (int index = 0; index <= number; index++) {
                        String text2;
                        if (index == 0) {
                            text2 = text.substring(0, indices2[index] - 1);
                        } else {
                            int number2 = indices[index - 1];
                            text2 = text.substring(number2, indices2[index] + number2);
                        }

                        builder.append(text2);
                    }

                    return builder.toString();
                }
            }
        } else {
            throw new IllegalArgumentException("Class name may not be null");
        }
    }

    public void computeLengthArray(String text, int[] indices, int[] indices2, int number) {
        int number2 = text.length() - this.targetLength;

        for (int index = 0; index < number; index++) {
            int number3;
            if (index > 0) {
                number3 = indices[index - 1];
            } else {
                number3 = -1;
            }

            int number4 = indices[index] - number3 - 1;
            if (number2 > 0 && number4 >= 1) {
                number3 = 1;
            } else {
                number3 = number4;
            }

            number2 -= number4 - number3;
            indices2[index] = number3 + 1;
        }

        indices2[number] = text.length() - indices[number - 1];
    }
}
