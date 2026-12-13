package kotlinx.datetime.internal;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.internal.MathKt, reason: use source file name */
/* JADX INFO: compiled from: math.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0082\b\u001a\u0019\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0082\b\u001a\u0011\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0082\b\u001a(\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0000\u001a \u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0000\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000\u001a\f\u0010\u0018\u001a\u00020\n*\u00020\u0005H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0019"}, m19802d2 = {"POWERS_OF_TEN", "", "getPOWERS_OF_TEN", "()[I", "high", "", "x", "indexBit", "value", "bit", "", "low", "multiplyAddAndDivide", DateTokenConverter.CONVERTER_KEY, "n", "r", "m", "multiplyAndAdd", "multiplyAndDivide", "Lkotlinx/datetime/internal/DivRemResult;", "a", "b", "c", "safeMultiplyOrZero", "clampToInt", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class math3 {
    private static final int[] POWERS_OF_TEN = {1, 10, 100, 1000, 10000, 100000, dateCalculations.NANOS_PER_MILLI, 10000000, 100000000, dateCalculations.NANOS_PER_ONE};

    public static final int clampToInt(long j9) {
        if (j9 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j9 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j9;
    }

    public static final int[] getPOWERS_OF_TEN() {
        return POWERS_OF_TEN;
    }

    private static final long high(long j9) {
        return (j9 >> 32) & 4294967295L;
    }

    private static final long indexBit(long j9, int i9) {
        return (j9 >> i9) & 1;
    }

    private static final long low(long j9) {
        return j9 & 4294967295L;
    }

    public static final long multiplyAddAndDivide(long j9, long j10, long j11, long j12) {
        if (j9 > 0 && j11 < 0) {
            j9--;
            j11 += j10;
        } else if (j9 < 0 && j11 > 0) {
            j9++;
            j11 -= j10;
        }
        long j13 = j9;
        if (j13 == 0) {
            return j11 / j12;
        }
        math2 math2VarMultiplyAndDivide = multiplyAndDivide(j13, j10, j12);
        return mathJvm.safeAdd(math2VarMultiplyAndDivide.getQ(), mathJvm.safeAdd(j11 / j12, mathJvm.safeAdd(j11 % j12, math2VarMultiplyAndDivide.getR()) / j12));
    }

    public static final long multiplyAndAdd(long j9, long j10, long j11) {
        if (j9 > 0 && j11 < 0) {
            j9--;
            j11 += j10;
        } else if (j9 < 0 && j11 > 0) {
            j9++;
            j11 -= j10;
        }
        return mathJvm.safeAdd(mathJvm.safeMultiply(j9, j10), j11);
    }

    public static final math2 multiplyAndDivide(long j9, long j10, long j11) {
        if (j9 == 0 || j10 == 0) {
            return new math2(0L, 0L);
        }
        long jSafeMultiplyOrZero = safeMultiplyOrZero(j9, j10);
        if (jSafeMultiplyOrZero != 0) {
            return new math2(jSafeMultiplyOrZero / j11, jSafeMultiplyOrZero % j11);
        }
        if (j10 == j11) {
            return new math2(j9, 0L);
        }
        if (j9 == j11) {
            return new math2(j10, 0L);
        }
        long j12 = j9 >= 0 ? 0L : -1L;
        long j13 = j10 >= 0 ? 0L : -1L;
        long j14 = j9 & 4294967295L;
        long j15 = (j9 >> 32) & 4294967295L;
        long j16 = j10 & 4294967295L;
        long j17 = (j10 >> 32) & 4294967295L;
        long j18 = (j12 * j17) + (j15 * j13);
        long j19 = (j12 * j16) + (j15 * j17) + (j13 * j14);
        long j20 = j15 * j16;
        long j21 = j17 * j14;
        long j22 = j14 * j16;
        long j23 = j22 & 4294967295L;
        long j24 = (j20 & 4294967295L) + (j21 & 4294967295L) + ((j22 >> 32) & 4294967295L);
        long j25 = j24 & 4294967295L;
        long j26 = ((j24 >> 32) & 4294967295L) + (j19 & 4294967295L) + ((j20 >> 32) & 4294967295L) + ((j21 >> 32) & 4294967295L);
        long j27 = (j25 << 32) | j23;
        long j28 = (j26 & 4294967295L) | (((((j26 >> 32) & 4294967295L) + ((j19 >> 32) & 4294967295L)) + (j18 & 4294967295L)) << 32);
        int i9 = ((j28 >> 63) & 1) == 1 ? -1 : 1;
        if (i9 == -1) {
            j27 = (~j27) + 1;
            j28 = ~j28;
            if (j27 == 0) {
                j28++;
            }
        }
        int i10 = 127;
        long j29 = 0;
        long j30 = 0;
        for (int i11 = -1; i11 < i10; i11 = -1) {
            j30 = (j30 << 1) | ((i10 < 64 ? j27 >> i10 : j28 >> (i10 - 64)) & 1);
            if (j30 >= j11 || j30 < 0) {
                j30 -= j11;
                if (i10 >= 63) {
                    throw new ArithmeticException("The result of a multiplication followed by division overflows a long");
                }
                j29 |= 1 << i10;
            }
            i10--;
        }
        long j31 = i9;
        return new math2(j29 * j31, j31 * j30);
    }

    public static final long safeMultiplyOrZero(long j9, long j10) {
        if (j10 == -1) {
            if (j9 == Long.MIN_VALUE) {
                return 0L;
            }
            return -j9;
        }
        if (j10 == 1) {
            return j9;
        }
        long j11 = j9 * j10;
        if (j11 / j10 != j9) {
            return 0L;
        }
        return j11;
    }
}
