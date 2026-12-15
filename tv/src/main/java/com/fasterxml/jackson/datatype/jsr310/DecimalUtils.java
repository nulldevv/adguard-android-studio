package com.fasterxml.jackson.datatype.jsr310;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.function.BiFunction;

public final class DecimalUtils {
    private static final BigDecimal ONE_BILLION = new BigDecimal(1000000000L);

    private DecimalUtils() {
    }

    public static int extractNanosecondDecimal(BigDecimal bigDecimal, long number) {
        return bigDecimal.subtract(new BigDecimal(number)).multiply(ONE_BILLION).intValue();
    }

    public static Object extractSecondsAndNanos(BigDecimal bigDecimal, BiFunction biFunction) {
        BigDecimal bigDecimal2 = bigDecimal.scaleByPowerOfTen(9);
        int number = bigDecimal2.precision();
        int number2 = bigDecimal2.scale();
        int number3 = 0;
        long number4;
        if (number - number2 > 0 && bigDecimal.scale() >= -63) {
            number4 = bigDecimal.longValue();
            number2 = bigDecimal2.subtract(new BigDecimal(number4).scaleByPowerOfTen(9)).intValue();
            number3 = number2;
            if (number4 < 0L) {
                number3 = number2;
                if (number4 > Instant.MIN.getEpochSecond()) {
                    number3 = Math.abs(number2);
                }
            }
        } else {
            number4 = 0;
        }

        return biFunction.apply(number4, number3);
    }

    public static BigDecimal toBigDecimal(long number, int number2) {
        if (number2 == 0L) {
            return number == 0L ? BigDecimal.ZERO.setScale(1) : BigDecimal.valueOf(number).setScale(9);
        } else {
            return new BigDecimal(toDecimal(number, number2));
        }
    }

    public static String toDecimal(long number, int number2) {
        StringBuilder builder = new StringBuilder(20);
        builder.append(number);
        builder.append('.');
        if (number2 == 0L) {
            if (number == 0L) {
                return "0.0";
            }

            builder.append("000000000");
        } else {
            StringBuilder builder2 = new StringBuilder(9);
            builder2.append(number2);
            number2 = 9 - builder2.length();

            while (number2 > 0) {
                number2--;
                builder.append('0');
            }

            builder.append((CharSequence)builder2);
        }

        return builder.toString();
    }
}
