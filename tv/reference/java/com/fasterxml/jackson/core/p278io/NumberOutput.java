package com.fasterxml.jackson.core.p278io;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: loaded from: classes2.dex */
public final class NumberOutput {
    private static int BILLION = 1000000000;
    private static long BILLION_L = 1000000000;
    private static long MAX_INT_AS_LONG = 2147483647L;
    private static int MILLION = 1000000;
    private static long MIN_INT_AS_LONG = -2147483648L;
    static final String SMALLEST_INT = String.valueOf(Integer.MIN_VALUE);
    static final String SMALLEST_LONG = String.valueOf(Long.MIN_VALUE);
    private static final int[] TRIPLET_TO_CHARS = new int[1000];
    private static final String[] sSmallIntStrs;
    private static final String[] sSmallIntStrs2;

    static {
        int i9 = 0;
        for (int i10 = 0; i10 < 10; i10++) {
            for (int i11 = 0; i11 < 10; i11++) {
                int i12 = 0;
                while (i12 < 10) {
                    TRIPLET_TO_CHARS[i9] = ((i10 + 48) << 16) | ((i11 + 48) << 8) | (i12 + 48);
                    i12++;
                    i9++;
                }
            }
        }
        sSmallIntStrs = new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        sSmallIntStrs2 = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    private static int _full3(int i9, char[] cArr, int i10) {
        int i11 = TRIPLET_TO_CHARS[i9];
        cArr[i10] = (char) (i11 >> 16);
        int i12 = i10 + 2;
        cArr[i10 + 1] = (char) ((i11 >> 8) & 127);
        int i13 = i10 + 3;
        cArr[i12] = (char) (i11 & 127);
        return i13;
    }

    private static int _leading3(int i9, char[] cArr, int i10) {
        int i11 = TRIPLET_TO_CHARS[i9];
        if (i9 > 9) {
            if (i9 > 99) {
                cArr[i10] = (char) (i11 >> 16);
                i10++;
            }
            cArr[i10] = (char) ((i11 >> 8) & 127);
            i10++;
        }
        int i12 = i10 + 1;
        cArr[i10] = (char) (i11 & 127);
        return i12;
    }

    private static int _outputFullBillion(int i9, char[] cArr, int i10) {
        int i11 = i9 / 1000;
        int i12 = i9 - (i11 * 1000);
        int i13 = i11 / 1000;
        int[] iArr = TRIPLET_TO_CHARS;
        int i14 = iArr[i13];
        cArr[i10] = (char) (i14 >> 16);
        cArr[i10 + 1] = (char) ((i14 >> 8) & 127);
        cArr[i10 + 2] = (char) (i14 & 127);
        int i15 = iArr[i11 - (i13 * 1000)];
        cArr[i10 + 3] = (char) (i15 >> 16);
        cArr[i10 + 4] = (char) ((i15 >> 8) & 127);
        cArr[i10 + 5] = (char) (i15 & 127);
        int i16 = iArr[i12];
        cArr[i10 + 6] = (char) (i16 >> 16);
        int i17 = i10 + 8;
        cArr[i10 + 7] = (char) ((i16 >> 8) & 127);
        int i18 = i10 + 9;
        cArr[i17] = (char) (i16 & 127);
        return i18;
    }

    private static int _outputSmallestI(char[] cArr, int i9) {
        String str = SMALLEST_INT;
        int length = str.length();
        str.getChars(0, length, cArr, i9);
        return i9 + length;
    }

    private static int _outputSmallestL(char[] cArr, int i9) {
        String str = SMALLEST_LONG;
        int length = str.length();
        str.getChars(0, length, cArr, i9);
        return i9 + length;
    }

    private static int _outputUptoBillion(int i9, char[] cArr, int i10) {
        if (i9 < MILLION) {
            if (i9 < 1000) {
                return _leading3(i9, cArr, i10);
            }
            int i11 = i9 / 1000;
            return _outputUptoMillion(cArr, i10, i11, i9 - (i11 * 1000));
        }
        int i12 = i9 / 1000;
        int i13 = i9 - (i12 * 1000);
        int i14 = i12 / 1000;
        int i15 = i12 - (i14 * 1000);
        int i_leading3 = _leading3(i14, cArr, i10);
        int[] iArr = TRIPLET_TO_CHARS;
        int i16 = iArr[i15];
        cArr[i_leading3] = (char) (i16 >> 16);
        cArr[i_leading3 + 1] = (char) ((i16 >> 8) & 127);
        cArr[i_leading3 + 2] = (char) (i16 & 127);
        int i17 = iArr[i13];
        cArr[i_leading3 + 3] = (char) (i17 >> 16);
        int i18 = i_leading3 + 5;
        cArr[i_leading3 + 4] = (char) ((i17 >> 8) & 127);
        int i19 = i_leading3 + 6;
        cArr[i18] = (char) (i17 & 127);
        return i19;
    }

    private static int _outputUptoMillion(char[] cArr, int i9, int i10, int i11) {
        int[] iArr = TRIPLET_TO_CHARS;
        int i12 = iArr[i10];
        if (i10 > 9) {
            if (i10 > 99) {
                cArr[i9] = (char) (i12 >> 16);
                i9++;
            }
            cArr[i9] = (char) ((i12 >> 8) & 127);
            i9++;
        }
        cArr[i9] = (char) (i12 & 127);
        int i13 = iArr[i11];
        cArr[i9 + 1] = (char) (i13 >> 16);
        int i14 = i9 + 3;
        cArr[i9 + 2] = (char) ((i13 >> 8) & 127);
        int i15 = i9 + 4;
        cArr[i14] = (char) (i13 & 127);
        return i15;
    }

    public static boolean notFinite(double d9) {
        return Double.isNaN(d9) || Double.isInfinite(d9);
    }

    public static int outputInt(int i9, char[] cArr, int i10) {
        int i11;
        if (i9 < 0) {
            if (i9 == Integer.MIN_VALUE) {
                return _outputSmallestI(cArr, i10);
            }
            cArr[i10] = CoreConstants.DASH_CHAR;
            i9 = -i9;
            i10++;
        }
        if (i9 < MILLION) {
            if (i9 >= 1000) {
                int i12 = i9 / 1000;
                return _full3(i9 - (i12 * 1000), cArr, _leading3(i12, cArr, i10));
            }
            if (i9 >= 10) {
                return _leading3(i9, cArr, i10);
            }
            cArr[i10] = (char) (i9 + 48);
            return i10 + 1;
        }
        int i13 = BILLION;
        if (i9 < i13) {
            int i14 = i9 / 1000;
            int i15 = i14 / 1000;
            return _full3(i9 - (i14 * 1000), cArr, _full3(i14 - (i15 * 1000), cArr, _leading3(i15, cArr, i10)));
        }
        int i16 = i9 - i13;
        if (i16 >= i13) {
            i16 -= i13;
            i11 = i10 + 1;
            cArr[i10] = '2';
        } else {
            i11 = i10 + 1;
            cArr[i10] = '1';
        }
        return _outputFullBillion(i16, cArr, i11);
    }

    public static int outputLong(long j9, char[] cArr, int i9) {
        int i_outputFullBillion;
        if (j9 < 0) {
            if (j9 > MIN_INT_AS_LONG) {
                return outputInt((int) j9, cArr, i9);
            }
            if (j9 == Long.MIN_VALUE) {
                return _outputSmallestL(cArr, i9);
            }
            cArr[i9] = CoreConstants.DASH_CHAR;
            j9 = -j9;
            i9++;
        } else if (j9 <= MAX_INT_AS_LONG) {
            return outputInt((int) j9, cArr, i9);
        }
        long j10 = BILLION_L;
        long j11 = j9 / j10;
        long j12 = j9 - (j11 * j10);
        if (j11 < j10) {
            i_outputFullBillion = _outputUptoBillion((int) j11, cArr, i9);
        } else {
            long j13 = j11 / j10;
            int i_leading3 = _leading3((int) j13, cArr, i9);
            i_outputFullBillion = _outputFullBillion((int) (j11 - (j10 * j13)), cArr, i_leading3);
        }
        return _outputFullBillion((int) j12, cArr, i_outputFullBillion);
    }

    public static String toString(int i9) {
        String[] strArr = sSmallIntStrs;
        if (i9 < strArr.length) {
            if (i9 >= 0) {
                return strArr[i9];
            }
            int i10 = (-i9) - 1;
            String[] strArr2 = sSmallIntStrs2;
            if (i10 < strArr2.length) {
                return strArr2[i10];
            }
        }
        return Integer.toString(i9);
    }

    public static boolean notFinite(float f9) {
        return Float.isNaN(f9) || Float.isInfinite(f9);
    }

    private static int _outputSmallestI(byte[] bArr, int i9) {
        int length = SMALLEST_INT.length();
        int i10 = 0;
        while (i10 < length) {
            bArr[i9] = (byte) SMALLEST_INT.charAt(i10);
            i10++;
            i9++;
        }
        return i9;
    }

    private static int _outputSmallestL(byte[] bArr, int i9) {
        int length = SMALLEST_LONG.length();
        int i10 = 0;
        while (i10 < length) {
            bArr[i9] = (byte) SMALLEST_LONG.charAt(i10);
            i10++;
            i9++;
        }
        return i9;
    }

    private static int _full3(int i9, byte[] bArr, int i10) {
        int i11 = TRIPLET_TO_CHARS[i9];
        bArr[i10] = (byte) (i11 >> 16);
        int i12 = i10 + 2;
        bArr[i10 + 1] = (byte) (i11 >> 8);
        int i13 = i10 + 3;
        bArr[i12] = (byte) i11;
        return i13;
    }

    private static int _leading3(int i9, byte[] bArr, int i10) {
        int i11 = TRIPLET_TO_CHARS[i9];
        if (i9 > 9) {
            if (i9 > 99) {
                bArr[i10] = (byte) (i11 >> 16);
                i10++;
            }
            bArr[i10] = (byte) (i11 >> 8);
            i10++;
        }
        int i12 = i10 + 1;
        bArr[i10] = (byte) i11;
        return i12;
    }

    public static String toString(long j9) {
        if (j9 <= 2147483647L && j9 >= -2147483648L) {
            return toString((int) j9);
        }
        return Long.toString(j9);
    }

    public static String toString(double d9) {
        return Double.toString(d9);
    }

    private static int _outputUptoMillion(byte[] bArr, int i9, int i10, int i11) {
        int[] iArr = TRIPLET_TO_CHARS;
        int i12 = iArr[i10];
        if (i10 > 9) {
            if (i10 > 99) {
                bArr[i9] = (byte) (i12 >> 16);
                i9++;
            }
            bArr[i9] = (byte) (i12 >> 8);
            i9++;
        }
        bArr[i9] = (byte) i12;
        int i13 = iArr[i11];
        bArr[i9 + 1] = (byte) (i13 >> 16);
        int i14 = i9 + 3;
        bArr[i9 + 2] = (byte) (i13 >> 8);
        int i15 = i9 + 4;
        bArr[i14] = (byte) i13;
        return i15;
    }

    public static String toString(float f9) {
        return Float.toString(f9);
    }

    public static int outputLong(long j9, byte[] bArr, int i9) {
        int i_outputFullBillion;
        if (j9 < 0) {
            if (j9 > MIN_INT_AS_LONG) {
                return outputInt((int) j9, bArr, i9);
            }
            if (j9 == Long.MIN_VALUE) {
                return _outputSmallestL(bArr, i9);
            }
            bArr[i9] = 45;
            j9 = -j9;
            i9++;
        } else if (j9 <= MAX_INT_AS_LONG) {
            return outputInt((int) j9, bArr, i9);
        }
        long j10 = BILLION_L;
        long j11 = j9 / j10;
        long j12 = j9 - (j11 * j10);
        if (j11 < j10) {
            i_outputFullBillion = _outputUptoBillion((int) j11, bArr, i9);
        } else {
            long j13 = j11 / j10;
            int i_leading3 = _leading3((int) j13, bArr, i9);
            i_outputFullBillion = _outputFullBillion((int) (j11 - (j10 * j13)), bArr, i_leading3);
        }
        return _outputFullBillion((int) j12, bArr, i_outputFullBillion);
    }

    private static int _outputFullBillion(int i9, byte[] bArr, int i10) {
        int i11 = i9 / 1000;
        int i12 = i9 - (i11 * 1000);
        int i13 = i11 / 1000;
        int i14 = i11 - (i13 * 1000);
        int[] iArr = TRIPLET_TO_CHARS;
        int i15 = iArr[i13];
        bArr[i10] = (byte) (i15 >> 16);
        bArr[i10 + 1] = (byte) (i15 >> 8);
        bArr[i10 + 2] = (byte) i15;
        int i16 = iArr[i14];
        bArr[i10 + 3] = (byte) (i16 >> 16);
        bArr[i10 + 4] = (byte) (i16 >> 8);
        bArr[i10 + 5] = (byte) i16;
        int i17 = iArr[i12];
        bArr[i10 + 6] = (byte) (i17 >> 16);
        int i18 = i10 + 8;
        bArr[i10 + 7] = (byte) (i17 >> 8);
        int i19 = i10 + 9;
        bArr[i18] = (byte) i17;
        return i19;
    }

    private static int _outputUptoBillion(int i9, byte[] bArr, int i10) {
        if (i9 < MILLION) {
            if (i9 < 1000) {
                return _leading3(i9, bArr, i10);
            }
            int i11 = i9 / 1000;
            return _outputUptoMillion(bArr, i10, i11, i9 - (i11 * 1000));
        }
        int i12 = i9 / 1000;
        int i13 = i9 - (i12 * 1000);
        int i14 = i12 / 1000;
        int i15 = i12 - (i14 * 1000);
        int i_leading3 = _leading3(i14, bArr, i10);
        int[] iArr = TRIPLET_TO_CHARS;
        int i16 = iArr[i15];
        bArr[i_leading3] = (byte) (i16 >> 16);
        bArr[i_leading3 + 1] = (byte) (i16 >> 8);
        bArr[i_leading3 + 2] = (byte) i16;
        int i17 = iArr[i13];
        bArr[i_leading3 + 3] = (byte) (i17 >> 16);
        int i18 = i_leading3 + 5;
        bArr[i_leading3 + 4] = (byte) (i17 >> 8);
        int i19 = i_leading3 + 6;
        bArr[i18] = (byte) i17;
        return i19;
    }

    public static int outputInt(int i9, byte[] bArr, int i10) {
        int i11;
        if (i9 < 0) {
            if (i9 == Integer.MIN_VALUE) {
                return _outputSmallestI(bArr, i10);
            }
            bArr[i10] = 45;
            i9 = -i9;
            i10++;
        }
        if (i9 < MILLION) {
            if (i9 >= 1000) {
                int i12 = i9 / 1000;
                return _full3(i9 - (i12 * 1000), bArr, _leading3(i12, bArr, i10));
            }
            if (i9 < 10) {
                int i13 = i10 + 1;
                bArr[i10] = (byte) (i9 + 48);
                return i13;
            }
            return _leading3(i9, bArr, i10);
        }
        int i14 = BILLION;
        if (i9 >= i14) {
            int i15 = i9 - i14;
            if (i15 >= i14) {
                i15 -= i14;
                i11 = i10 + 1;
                bArr[i10] = 50;
            } else {
                i11 = i10 + 1;
                bArr[i10] = 49;
            }
            return _outputFullBillion(i15, bArr, i11);
        }
        int i16 = i9 / 1000;
        int i17 = i16 / 1000;
        return _full3(i9 - (i16 * 1000), bArr, _full3(i16 - (i17 * 1000), bArr, _leading3(i17, bArr, i10)));
    }
}
