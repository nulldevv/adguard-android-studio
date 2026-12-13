package com.fasterxml.jackson.datatype.jsr310;

import ch.qos.logback.core.CoreConstants;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes2.dex */
public final class DecimalUtils {
    private static final BigDecimal ONE_BILLION = new BigDecimal(1000000000L);

    private DecimalUtils() {
    }

    @Deprecated
    public static int extractNanosecondDecimal(BigDecimal bigDecimal, long j9) {
        return bigDecimal.subtract(new BigDecimal(j9)).multiply(ONE_BILLION).intValue();
    }

    public static <T> T extractSecondsAndNanos(BigDecimal bigDecimal, BiFunction<Long, Integer, T> biFunction) {
        long j9;
        BigDecimal bigDecimalScaleByPowerOfTen = bigDecimal.scaleByPowerOfTen(9);
        int i9 = 0;
        if (bigDecimalScaleByPowerOfTen.precision() - bigDecimalScaleByPowerOfTen.scale() > 0 && bigDecimal.scale() >= -63) {
            long jLongValue = bigDecimal.longValue();
            int iIntValue = bigDecimalScaleByPowerOfTen.subtract(new BigDecimal(jLongValue).scaleByPowerOfTen(9)).intValue();
            if (jLongValue < 0 && jLongValue > Instant.MIN.getEpochSecond()) {
                iIntValue = Math.abs(iIntValue);
            }
            j9 = jLongValue;
            i9 = iIntValue;
        } else {
            j9 = 0;
        }
        return biFunction.apply(Long.valueOf(j9), Integer.valueOf(i9));
    }

    public static BigDecimal toBigDecimal(long j9, int i9) {
        if (i9 == 0) {
            return j9 == 0 ? BigDecimal.ZERO.setScale(1) : BigDecimal.valueOf(j9).setScale(9);
        }
        return new BigDecimal(toDecimal(j9, i9));
    }

    public static String toDecimal(long j9, int i9) {
        StringBuilder sb = new StringBuilder(20);
        sb.append(j9);
        sb.append(CoreConstants.DOT);
        if (i9 != 0) {
            StringBuilder sb2 = new StringBuilder(9);
            sb2.append(i9);
            int length = 9 - sb2.length();
            while (length > 0) {
                length--;
                sb.append('0');
            }
            sb.append((CharSequence) sb2);
        } else {
            if (j9 == 0) {
                return "0.0";
            }
            sb.append("000000000");
        }
        return sb.toString();
    }
}
