package com.fasterxml.jackson.core.io;

public final class NumberOutput {
    private static int BILLION;
    private static long BILLION_L;
    private static long MAX_INT_AS_LONG;
    private static int MILLION;
    private static long MIN_INT_AS_LONG;
    static final String SMALLEST_INT = String.valueOf(Integer.MIN_VALUE);
    static final String SMALLEST_LONG = String.valueOf(Long.MIN_VALUE);
    private static final int[] TRIPLET_TO_CHARS = new int[1000];
    private static final String[] sSmallIntStrs;
    private static final String[] sSmallIntStrs2;

    static {
        int number = 0;

        for (int index = 0; number < 10; number++) {
            for (int index2 = 0; index2 < 10; index2++) {
                for (int index3 = 0; index3 < 10; index++) {
                    TRIPLET_TO_CHARS[index] = number + 48 << 16 | index2 + 48 << 8 | index3 + 48;
                    index3++;
                }
            }
        }

        sSmallIntStrs = new String[]{"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        sSmallIntStrs2 = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    private static int _full3(int number, byte[] bytes, int number2) {
        number = TRIPLET_TO_CHARS[number];
        bytes[number2] = (byte)(number >> 16);
        bytes[number2 + 1] = (byte)(number >> 8);
        bytes[number2 + 2] = (byte)number;
        return number2 + 3;
    }

    private static int _full3(int number, char[] characters, int number2) {
        number = TRIPLET_TO_CHARS[number];
        characters[number2] = (char)(number >> 16);
        characters[number2 + 1] = (char)(number >> 8 & 127);
        characters[number2 + 2] = (char)(number & 127);
        return number2 + 3;
    }

    private static int _leading3(int number, byte[] bytes, int number2) {
        int number3 = TRIPLET_TO_CHARS[number];
        int number4 = number2;
        if (number > 9) {
            number4 = number2;
            if (number > 99) {
                bytes[number2] = (byte)(number3 >> 16);
                number4 = number2 + 1;
            }

            bytes[number4] = (byte)(number3 >> 8);
            number4++;
        }

        bytes[number4] = (byte)number3;
        return number4 + 1;
    }

    private static int _leading3(int number, char[] characters, int number2) {
        int number3 = TRIPLET_TO_CHARS[number];
        int number4 = number2;
        if (number > 9) {
            number4 = number2;
            if (number > 99) {
                characters[number2] = (char)(number3 >> 16);
                number4 = number2 + 1;
            }

            characters[number4] = (char)(number3 >> 8 & 127);
            number4++;
        }

        characters[number4] = (char)(number3 & 127);
        return number4 + 1;
    }

    private static int _outputFullBillion(int number, byte[] bytes, int number2) {
        int number3 = number / 1000;
        int number4 = number3 / 1000;
        int[] indices = TRIPLET_TO_CHARS;
        int number5 = indices[number4];
        bytes[number2] = (byte)(number5 >> 16);
        bytes[number2 + 1] = (byte)(number5 >> 8);
        bytes[number2 + 2] = (byte)number5;
        number5 = indices[number3 - number4 * 1000];
        bytes[number2 + 3] = (byte)(number5 >> 16);
        bytes[number2 + 4] = (byte)(number5 >> 8);
        bytes[number2 + 5] = (byte)number5;
        number = indices[number - number3 * 1000];
        bytes[number2 + 6] = (byte)(number >> 16);
        bytes[number2 + 7] = (byte)(number >> 8);
        bytes[number2 + 8] = (byte)number;
        return number2 + 9;
    }

    private static int _outputFullBillion(int number, char[] characters, int number2) {
        int number3 = number / 1000;
        int number4 = number3 / 1000;
        int[] indices = TRIPLET_TO_CHARS;
        int number5 = indices[number4];
        characters[number2] = (char)(number5 >> 16);
        characters[number2 + 1] = (char)(number5 >> 8 & 127);
        characters[number2 + 2] = (char)(number5 & 127);
        number4 = indices[number3 - number4 * 1000];
        characters[number2 + 3] = (char)(number4 >> 16);
        characters[number2 + 4] = (char)(number4 >> 8 & 127);
        characters[number2 + 5] = (char)(number4 & 127);
        number = indices[number - number3 * 1000];
        characters[number2 + 6] = (char)(number >> 16);
        characters[number2 + 7] = (char)(number >> 8 & 127);
        characters[number2 + 8] = (char)(number & 127);
        return number2 + 9;
    }

    private static int _outputSmallestI(byte[] bytes, int number) {
        int number2 = SMALLEST_INT.length();
        int number3 = 0;

        while (number3 < number2) {
            bytes[number] = (byte)SMALLEST_INT.charAt(number3);
            number3++;
            number++;
        }

        return number;
    }

    private static int _outputSmallestI(char[] characters, int number) {
        String text = SMALLEST_INT;
        int number2 = text.length();
        text.getChars(0, number2, characters, number);
        return number + number2;
    }

    private static int _outputSmallestL(byte[] bytes, int number) {
        int number2 = SMALLEST_LONG.length();
        int number3 = 0;

        while (number3 < number2) {
            bytes[number] = (byte)SMALLEST_LONG.charAt(number3);
            number3++;
            number++;
        }

        return number;
    }

    private static int _outputSmallestL(char[] characters, int number) {
        String text = SMALLEST_LONG;
        int number2 = text.length();
        text.getChars(0, number2, characters, number);
        return number + number2;
    }

    private static int _outputUptoBillion(int number, byte[] bytes, int number2) {
        if (number < MILLION) {
            if (number < 1000) {
                return _leading3(number, bytes, number2);
            } else {
                int number3 = number / 1000;
                return _outputUptoMillion(bytes, number2, number3, number - number3 * 1000);
            }
        } else {
            int number4 = number / 1000;
            int number5 = number4 / 1000;
            number2 = _leading3(number5, bytes, number2);
            int[] indices = TRIPLET_TO_CHARS;
            number5 = indices[number4 - number5 * 1000];
            bytes[number2] = (byte)(number5 >> 16);
            bytes[number2 + 1] = (byte)(number5 >> 8);
            bytes[number2 + 2] = (byte)number5;
            number = indices[number - number4 * 1000];
            bytes[number2 + 3] = (byte)(number >> 16);
            bytes[number2 + 4] = (byte)(number >> 8);
            bytes[number2 + 5] = (byte)number;
            return number2 + 6;
        }
    }

    private static int _outputUptoBillion(int number, char[] characters, int number2) {
        if (number < MILLION) {
            if (number < 1000) {
                return _leading3(number, characters, number2);
            } else {
                int number3 = number / 1000;
                return _outputUptoMillion(characters, number2, number3, number - number3 * 1000);
            }
        } else {
            int number4 = number / 1000;
            int number5 = number4 / 1000;
            number2 = _leading3(number5, characters, number2);
            int[] indices = TRIPLET_TO_CHARS;
            number5 = indices[number4 - number5 * 1000];
            characters[number2] = (char)(number5 >> 16);
            characters[number2 + 1] = (char)(number5 >> 8 & 127);
            characters[number2 + 2] = (char)(number5 & 127);
            number = indices[number - number4 * 1000];
            characters[number2 + 3] = (char)(number >> 16);
            characters[number2 + 4] = (char)(number >> 8 & 127);
            characters[number2 + 5] = (char)(number & 127);
            return number2 + 6;
        }
    }

    private static int _outputUptoMillion(byte[] bytes, int number, int number2, int number3) {
        int[] indices = TRIPLET_TO_CHARS;
        int number4 = indices[number2];
        int number5 = number;
        if (number2 > 9) {
            number5 = number;
            if (number2 > 99) {
                bytes[number] = (byte)(number4 >> 16);
                number5 = number + 1;
            }

            bytes[number5] = (byte)(number4 >> 8);
            number5++;
        }

        bytes[number5] = (byte)number4;
        number = indices[number3];
        bytes[number5 + 1] = (byte)(number >> 16);
        bytes[number5 + 2] = (byte)(number >> 8);
        bytes[number5 + 3] = (byte)number;
        return number5 + 4;
    }

    private static int _outputUptoMillion(char[] characters, int number, int number2, int number3) {
        int[] indices = TRIPLET_TO_CHARS;
        int number4 = indices[number2];
        int number5 = number;
        if (number2 > 9) {
            number5 = number;
            if (number2 > 99) {
                characters[number] = (char)(number4 >> 16);
                number5 = number + 1;
            }

            characters[number5] = (char)(number4 >> 8 & 127);
            number5++;
        }

        characters[number5] = (char)(number4 & 127);
        number = indices[number3];
        characters[number5 + 1] = (char)(number >> 16);
        characters[number5 + 2] = (char)(number >> 8 & 127);
        characters[number5 + 3] = (char)(number & 127);
        return number5 + 4;
    }

    public static boolean notFinite(double amount) {
        boolean flag;
        if (!Double.isNaN(amount) && !Double.isInfinite(amount)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public static boolean notFinite(float amount) {
        boolean flag;
        if (!Float.isNaN(amount) && !Float.isInfinite(amount)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public static int outputInt(int number, byte[] bytes, int number2) {
        int number3 = number;
        int number4 = number2;
        if (number < 0) {
            if (number == Integer.MIN_VALUE) {
                return _outputSmallestI(bytes, number2);
            }

            bytes[number2] = 45;
            number3 = -number;
            number4 = number2 + 1;
        }

        if (number3 < MILLION) {
            if (number3 < 1000) {
                if (number3 < 10) {
                    number = number4 + 1;
                    bytes[number4] = (byte)(number3 + 48);
                } else {
                    number = _leading3(number3, bytes, number4);
                }
            } else {
                number = number3 / 1000;
                number = _full3(number3 - number * 1000, bytes, _leading3(number, bytes, number4));
            }

            return number;
        } else {
            number = BILLION;
            if (number3 >= number) {
                number2 = number3 - number;
                if (number2 >= number) {
                    number2 -= number;
                    number = number4 + 1;
                    bytes[number4] = 50;
                } else {
                    number = number4 + 1;
                    bytes[number4] = 49;
                }

                return _outputFullBillion(number2, bytes, number);
            } else {
                number = number3 / 1000;
                number2 = number / 1000;
                return _full3(number3 - number * 1000, bytes, _full3(number - number2 * 1000, bytes, _leading3(number2, bytes, number4)));
            }
        }
    }

    public static int outputInt(int number, char[] characters, int number2) {
        int number3 = number;
        int number4 = number2;
        if (number < 0) {
            if (number == Integer.MIN_VALUE) {
                return _outputSmallestI(characters, number2);
            }

            characters[number2] = '-';
            number3 = -number;
            number4 = number2 + 1;
        }

        if (number3 < MILLION) {
            if (number3 < 1000) {
                if (number3 < 10) {
                    characters[number4] = (char)(number3 + 48);
                    return number4 + 1;
                } else {
                    return _leading3(number3, characters, number4);
                }
            } else {
                number = number3 / 1000;
                return _full3(number3 - number * 1000, characters, _leading3(number, characters, number4));
            }
        } else {
            number = BILLION;
            if (number3 >= number) {
                number2 = number3 - number;
                if (number2 >= number) {
                    number2 -= number;
                    number = number4 + 1;
                    characters[number4] = '2';
                } else {
                    number = number4 + 1;
                    characters[number4] = '1';
                }

                return _outputFullBillion(number2, characters, number);
            } else {
                number2 = number3 / 1000;
                number = number2 / 1000;
                return _full3(number3 - number2 * 1000, characters, _full3(number2 - number * 1000, characters, _leading3(number, characters, number4)));
            }
        }
    }

    public static int outputLong(long number, byte[] bytes, int number2) {
        int number3;
        long number4;
        if (number < 0L) {
            if (number > MIN_INT_AS_LONG) {
                return outputInt((int)number, bytes, number2);
            }

            if (number == Long.MIN_VALUE) {
                return _outputSmallestL(bytes, number2);
            }

            bytes[number2] = 45;
            number4 = -number;
            number3 = number2 + 1;
        } else {
            number4 = number;
            number3 = number2;
            if (number <= MAX_INT_AS_LONG) {
                return outputInt((int)number, bytes, number2);
            }
        }

        number = BILLION_L;
        long number5 = number4 / number;
        if (number5 < number) {
            number2 = _outputUptoBillion((int)number5, bytes, number3);
        } else {
            long number6 = number5 / number;
            number2 = _leading3((int)number6, bytes, number3);
            number2 = _outputFullBillion((int)(number5 - number * number6), bytes, number2);
        }

        return _outputFullBillion((int)(number4 - number5 * number), bytes, number2);
    }

    public static int outputLong(long number, char[] characters, int number2) {
        int number3;
        long number4;
        if (number < 0L) {
            if (number > MIN_INT_AS_LONG) {
                return outputInt((int)number, characters, number2);
            }

            if (number == Long.MIN_VALUE) {
                return _outputSmallestL(characters, number2);
            }

            characters[number2] = '-';
            number4 = -number;
            number3 = number2 + 1;
        } else {
            number4 = number;
            number3 = number2;
            if (number <= MAX_INT_AS_LONG) {
                return outputInt((int)number, characters, number2);
            }
        }

        long number5 = BILLION_L;
        long number6 = number4 / number5;
        if (number6 < number5) {
            number2 = _outputUptoBillion((int)number6, characters, number3);
        } else {
            number = number6 / number5;
            number2 = _leading3((int)number, characters, number3);
            number2 = _outputFullBillion((int)(number6 - number5 * number), characters, number2);
        }

        return _outputFullBillion((int)(number4 - number6 * number5), characters, number2);
    }

    public static String toString(double amount) {
        return Double.toString(amount);
    }

    public static String toString(float amount) {
        return Float.toString(amount);
    }

    public static String toString(int number) {
        String[] sSmallIntStrs3 = sSmallIntStrs;
        if (number < sSmallIntStrs3.length) {
            if (number >= 0) {
                return sSmallIntStrs3[number];
            }

            int number2 = -number - 1;
            sSmallIntStrs3 = sSmallIntStrs2;
            if (number2 < sSmallIntStrs3.length) {
                return sSmallIntStrs3[number2];
            }
        }

        return Integer.toString(number);
    }

    public static String toString(long number) {
        return number <= 2147483647L && number >= -2147483648L ? toString((int)number) : Long.toString(number);
    }
}
