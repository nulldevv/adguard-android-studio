package kotlinx.datetime.internal;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.internal.MathKt, reason: use source file name */
/* JADX INFO: compiled from: math.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0082\b\u001a\u0019\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0082\b\u001a\u0011\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0082\b\u001a(\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0000\u001a \u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0000\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000\u001a\f\u0010\u0018\u001a\u00020\n*\u00020\u0005H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0019"}, m34209d2 = {"POWERS_OF_TEN", "", "getPOWERS_OF_TEN", "()[I", "high", "", "x", "indexBit", "value", "bit", "", "low", "multiplyAddAndDivide", DateTokenConverter.CONVERTER_KEY, "n", "r", "m", "multiplyAndAdd", "multiplyAndDivide", "Lkotlinx/datetime/internal/DivRemResult;", "a", "b", "c", "safeMultiplyOrZero", "clampToInt", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class math3 {
    private static final int[] POWERS_OF_TEN = {1, 10, 100, 1000, 10000, 100000, dateCalculations.NANOS_PER_MILLI, 10000000, 100000000, dateCalculations.NANOS_PER_ONE};

    public static final int clampToInt(long j10) {
        if (j10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }

    public static final int[] getPOWERS_OF_TEN() {
        return POWERS_OF_TEN;
    }

    private static final long high(long j10) {
        return (j10 >> 32) & 4294967295L;
    }

    private static final long indexBit(long j10, int i10) {
        return (j10 >> i10) & 1;
    }

    private static final long low(long j10) {
        return j10 & 4294967295L;
    }

    public static final long multiplyAddAndDivide(long j10, long j11, long j12, long j13) {
        if (j10 > 0 && j12 < 0) {
            j10--;
            j12 += j11;
        } else if (j10 < 0 && j12 > 0) {
            j10++;
            j12 -= j11;
        }
        long j14 = j10;
        if (j14 == 0) {
            return j12 / j13;
        }
        math2 math2VarMultiplyAndDivide = multiplyAndDivide(j14, j11, j13);
        return mathJvm.safeAdd(math2VarMultiplyAndDivide.getQ(), mathJvm.safeAdd(j12 / j13, mathJvm.safeAdd(j12 % j13, math2VarMultiplyAndDivide.getR()) / j13));
    }

    public static final long multiplyAndAdd(long j10, long j11, long j12) {
        if (j10 > 0 && j12 < 0) {
            j10--;
            j12 += j11;
        } else if (j10 < 0 && j12 > 0) {
            j10++;
            j12 -= j11;
        }
        return mathJvm.safeAdd(mathJvm.safeMultiply(j10, j11), j12);
    }

    public static final math2 multiplyAndDivide(long j10, long j11, long j12) {
        if (j10 == 0 || j11 == 0) {
            return new math2(0L, 0L);
        }
        long jSafeMultiplyOrZero = safeMultiplyOrZero(j10, j11);
        if (jSafeMultiplyOrZero != 0) {
            return new math2(jSafeMultiplyOrZero / j12, jSafeMultiplyOrZero % j12);
        }
        if (j11 == j12) {
            return new math2(j10, 0L);
        }
        if (j10 == j12) {
            return new math2(j11, 0L);
        }
        long j13 = j10 >= 0 ? 0L : -1L;
        long j14 = j11 >= 0 ? 0L : -1L;
        long j15 = j10 & 4294967295L;
        long j16 = (j10 >> 32) & 4294967295L;
        long j17 = j11 & 4294967295L;
        long j18 = (j11 >> 32) & 4294967295L;
        long j19 = (j13 * j18) + (j16 * j14);
        long j20 = (j13 * j17) + (j16 * j18) + (j14 * j15);
        long j21 = j16 * j17;
        long j22 = j18 * j15;
        long j23 = j15 * j17;
        long j24 = j23 & 4294967295L;
        long j25 = (j21 & 4294967295L) + (j22 & 4294967295L) + ((j23 >> 32) & 4294967295L);
        long j26 = j25 & 4294967295L;
        long j27 = ((j25 >> 32) & 4294967295L) + (j20 & 4294967295L) + ((j21 >> 32) & 4294967295L) + ((j22 >> 32) & 4294967295L);
        long j28 = (j26 << 32) | j24;
        long j29 = (j27 & 4294967295L) | (((((j27 >> 32) & 4294967295L) + ((j20 >> 32) & 4294967295L)) + (j19 & 4294967295L)) << 32);
        int i10 = ((j29 >> 63) & 1) == 1 ? -1 : 1;
        if (i10 == -1) {
            j28 = (~j28) + 1;
            j29 = ~j29;
            if (j28 == 0) {
                j29++;
            }
        }
        int i11 = 127;
        long j30 = 0;
        long j31 = 0;
        for (int i12 = -1; i12 < i11; i12 = -1) {
            j31 = (j31 << 1) | ((i11 < 64 ? j28 >> i11 : j29 >> (i11 - 64)) & 1);
            if (j31 >= j12 || j31 < 0) {
                j31 -= j12;
                if (i11 >= 63) {
                    throw new ArithmeticException("The result of a multiplication followed by division overflows a long");
                }
                j30 |= 1 << i11;
            }
            i11--;
        }
        long j32 = i10;
        return new math2(j30 * j32, j32 * j31);
    }

    public static final long safeMultiplyOrZero(long j10, long j11) {
        if (j11 == -1) {
            if (j10 == Long.MIN_VALUE) {
                return 0L;
            }
            return -j10;
        }
        if (j11 == 1) {
            return j10;
        }
        long j12 = j10 * j11;
        if (j12 / j11 != j10) {
            return 0L;
        }
        return j12;
    }
}
