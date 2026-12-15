package kotlinx.datetime.internal;

/** math.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0082\b\u001a\u0019\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0082\b\u001a\u0011\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0082\b\u001a(\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0000\u001a \u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0000\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000\u001a\f\u0010\u0018\u001a\u00020\n*\u00020\u0005H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0019"},
    d2 = {"POWERS_OF_TEN", "", "getPOWERS_OF_TEN", "()[I", "high", "", "x", "indexBit", "value", "bit", "", "low", "multiplyAddAndDivide", "d", "n", "r", "m", "multiplyAndAdd", "multiplyAndDivide", "Lkotlinx/datetime/internal/DivRemResult;", "a", "b", "c", "safeMultiplyOrZero", "clampToInt", "kotlinx-datetime"},
    k = 2,
    mv = {1, 9, 0},
    xi = 48
)
public final class MathKt {
    private MathKt() {}

    private static final int[] POWERS_OF_TEN = new int[]{1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    public static final int clampToInt(long number) {
        int number2;
        if (number > 2147483647L) {
            number2 = Integer.MAX_VALUE;
        } else if (number < -2147483648L) {
            number2 = Integer.MIN_VALUE;
        } else {
            number2 = (int)number;
        }

        return number2;
    }

    public static final int[] getPOWERS_OF_TEN() {
        return POWERS_OF_TEN;
    }

    private static final long high(long number) {
        return number >> 32 & 4294967295L;
    }

    private static final long indexBit(long value, int bit) {
        return value >> bit & 1L;
    }

    private static final long low(long number) {
        return number & 4294967295L;
    }

    public static final long multiplyAddAndDivide(long number, long number2, long number3, long number4) {
        long number5;
        int number6 = (number5 = number - 0L) == 0L ? 0 : (number5 < 0L ? -1 : 1);
        long number7;
        long number8;
        if (number6 > 0 && number3 < 0L) {
            number8 = number - 1L;
            number7 = number3 + number2;
        } else {
            number8 = number;
            number7 = number3;
            if (number6 < 0) {
                number8 = number;
                number7 = number3;
                if (number3 > 0L) {
                    number8 = number + 1L;
                    number7 = number3 - number2;
                }
            }
        }

        if (number8 == 0L) {
            return number7 / number4;
        } else {
            DivRemResult divRemResult = multiplyAndDivide(number8, number2, number4);
            number = divRemResult.component1();
            number2 = divRemResult.component2();
            return MathJvmKt.safeAdd(number, MathJvmKt.safeAdd(number7 / number4, MathJvmKt.safeAdd(number7 % number4, number2) / number4));
        }
    }

    public static final long multiplyAndAdd(long number, long number2, long number3) {
        long number4;
        int number5 = (number4 = number - 0L) == 0L ? 0 : (number4 < 0L ? -1 : 1);
        long number6;
        long number7;
        if (number5 > 0 && number3 < 0L) {
            number7 = number - 1L;
            number6 = number3 + number2;
        } else {
            number7 = number;
            number6 = number3;
            if (number5 < 0) {
                number7 = number;
                number6 = number3;
                if (number3 > 0L) {
                    number7 = number + 1L;
                    number6 = number3 - number2;
                }
            }
        }

        return MathJvmKt.safeAdd(MathJvmKt.safeMultiply(number7, number2), number6);
    }

    public static final DivRemResult multiplyAndDivide(long number, long number2, long number3) {
        long number4;
        int number5 = (number4 = number - 0L) == 0L ? 0 : (number4 < 0L ? -1 : 1);
        if (number5 != 0) {
            long number6;
            int number7 = (number6 = number2 - 0L) == 0L ? 0 : (number6 < 0L ? -1 : 1);
            if (number7 != 0) {
                long number8 = safeMultiplyOrZero(number, number2);
                if (number8 != 0L) {
                    return new DivRemResult(number8 / number3, number8 % number3);
                }

                if (number2 == number3) {
                    return new DivRemResult(number, 0L);
                }

                if (number == number3) {
                    return new DivRemResult(number2, 0L);
                }

                long number9 = -1L;
                if (number5 >= 0) {
                    number8 = 0L;
                } else {
                    number8 = -1L;
                }

                if (number7 >= 0) {
                    number9 = 0L;
                }

                long number10 = number & 4294967295L;
                number = number >> 32 & 4294967295L;
                long number11 = number2 & 4294967295L;
                long number12 = number2 >> 32 & 4294967295L;
                long number13 = number8 * number11 + number * number12 + number9 * number10;
                long number14 = number * number11;
                number2 = number12 * number10;
                number11 = number10 * number11;
                number10 = (number14 & 4294967295L) + (number2 & 4294967295L) + (number11 >> 32 & 4294967295L);
                number14 = (number10 >> 32 & 4294967295L) + (number13 & 4294967295L) + (number14 >> 32 & 4294967295L) + (number2 >> 32 & 4294967295L);
                number2 = (number10 & 4294967295L) << 32 | number11 & 4294967295L;
                number9 = number14 & 4294967295L | (number14 >> 32 & 4294967295L) + (number13 >> 32 & 4294967295L) + (number8 * number12 + number * number9 & 4294967295L) << 32;
                byte octet;
                if ((number9 >> 63 & 1L) == 1L) {
                    octet = -1;
                } else {
                    octet = 1;
                }

                number = number9;
                number8 = number2;
                if (octet == -1) {
                    number2 = ~number2 + 1L;
                    number9 = ~number9;
                    number = number9;
                    number8 = number2;
                    if (number2 == 0L) {
                        number = number9 + 1L;
                        number8 = number2;
                    }
                }

                number5 = 127;
                number9 = 0L;
                number2 = 0L;

                while (-1 < number5) {
                    if (number5 < 64) {
                        number12 = number8 >> number5;
                    } else {
                        number12 = number >> number5 - 64;
                    }

                    label72: {
                        number13 = number2 << 1 | number12 & 1L;
                        if (number13 < number3) {
                            number12 = number9;
                            number2 = number13;
                            if (number13 >= 0L) {
                                break label72;
                            }
                        }

                        number2 = number13 - number3;
                        if (number5 >= 63) {
                            throw new ArithmeticException("The result of a multiplication followed by division overflows a long");
                        }

                        number12 = number9 | 1L << number5;
                    }

                    number5--;
                    number9 = number12;
                }

                number = octet;
                return new DivRemResult(number9 * number, number * number2);
            }
        }

        return new DivRemResult(0L, 0L);
    }

    public static final long safeMultiplyOrZero(long number, long number2) {
        if (number2 == -1L) {
            return number == Long.MIN_VALUE ? 0L : -number;
        } else if (number2 == 1L) {
            return number;
        } else {
            long number3 = number * number2;
            return number3 / number2 != number ? 0L : number3;
        }
    }
}
