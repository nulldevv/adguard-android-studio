package s7;

/** Utf8.java */
public final class y {
    private y() {}

    public static int a(int number) {
        int number2 = number;
        if (number > -12) {
            number2 = -1;
        }

        return number2;
    }

    public static int b(int number, int number2) {
        if (number <= -12 && number2 <= -65) {
            number ^= number2 << 8;
        } else {
            number = -1;
        }

        return number;
    }

    public static int c(int number, int number2, int number3) {
        if (number <= -12 && number2 <= -65 && number3 <= -65) {
            number = number ^ number2 << 8 ^ number3 << 16;
        } else {
            number = -1;
        }

        return number;
    }

    public static int d(byte[] bytes, int number, int number2) {
        byte octet = bytes[number - 1];
        number2 -= number;
        if (number2 != 0) {
            if (number2 != 1) {
                if (number2 == 2) {
                    return c(octet, bytes[number], bytes[number + 1]);
                } else {
                    throw new AssertionError();
                }
            } else {
                return b(octet, bytes[number]);
            }
        } else {
            return a(octet);
        }
    }

    public static boolean e(byte[] bytes) {
        return f(bytes, 0, bytes.length);
    }

    public static boolean f(byte[] bytes, int number, int number2) {
        boolean flag = h(bytes, number, number2) == 0;

        return flag;
    }

    public static int g(int number, byte[] bytes, int number2, int number3) {
        int number4 = number2;
        if (number != 0) {
            if (number2 >= number3) {
                return number;
            }

            byte octet = (byte)number;
            if (octet < -32) {
                if (octet < -62) {
                    return -1;
                }

                number = number2 + 1;
                if (bytes[number2] > -65) {
                    return -1;
                }
            } else {
                if (octet >= -16) {
                    int number5 = (byte)(~(number >> 8));
                    byte octet2;
                    if (number5 == 0) {
                        number = number2 + 1;
                        number5 = bytes[number2];
                        if (number >= number3) {
                            return b(octet, number5);
                        }

                        octet2 = 0;
                    } else {
                        byte octet3 = (byte)(number >> 16);
                        number = number2;
                        octet2 = octet3;
                    }

                    int number6 = number;
                    byte octet4 = octet2;
                    if (octet2 == 0) {
                        number6 = number + 1;
                        octet4 = bytes[number];
                        if (number6 >= number3) {
                            return c(octet, number5, octet4);
                        }
                    }

                    if (number5 > -65 || (octet << 28) + number5 + 112 >> 30 != 0 || octet4 > -65) {
                        return -1;
                    }

                    number5 = number6 + 1;
                    if (bytes[number6] > -65) {
                        return -1;
                    }

                    return h(bytes, number5, number3);
                }

                byte octet5 = (byte)(~(number >> 8));
                byte octet6 = octet5;
                number4 = number2;
                if (octet5 == 0) {
                    number4 = number2 + 1;
                    octet6 = bytes[number2];
                    if (number4 >= number3) {
                        return b(octet, octet6);
                    }
                }

                if (octet6 > -65 || octet == -32 && octet6 < -96 || octet == -19 && octet6 >= -96) {
                    return -1;
                }

                number = number4 + 1;
                if (bytes[number4] > -65) {
                    return -1;
                }
            }

            number4 = number;
        }

        return h(bytes, number4, number3);
    }

    public static int h(byte[] bytes, int number, int number2) {
        while (number < number2 && bytes[number] >= 0) {
            number++;
        }

        if (number >= number2) {
            number = 0;
        } else {
            number = i(bytes, number, number2);
        }

        return number;
    }

    public static int i(byte[] bytes, int number, int number2) {
        while (true) {
            int number3 = number;
            if (number >= number2) {
                return 0;
            }

            int number4 = number + 1;
            byte octet = bytes[number];
            if (octet < 0) {
                if (octet < -32) {
                    if (number4 >= number2) {
                        return octet;
                    }

                    if (octet >= -62) {
                        number += 2;
                        if (bytes[number4] <= -65) {
                            continue;
                        }
                    }

                    return -1;
                } else if (octet < -16) {
                    if (number4 >= number2 - 1) {
                        return d(bytes, number4, number2);
                    }

                    byte octet2 = bytes[number4];
                    if (octet2 <= -65 && (octet != -32 || octet2 >= -96) && (octet != -19 || octet2 < -96)) {
                        number += 3;
                        if (bytes[number3 + 2] <= -65) {
                            continue;
                        }
                    }

                    return -1;
                } else {
                    if (number4 >= number2 - 2) {
                        return d(bytes, number4, number2);
                    }

                    byte octet3 = bytes[number4];
                    if (octet3 <= -65 && (octet << 28) + octet3 + 112 >> 30 == 0 && bytes[number + 2] <= -65) {
                        number += 4;
                        if (bytes[number3 + 3] <= -65) {
                            continue;
                        }
                    }

                    return -1;
                }
            } else {
                number = number4;
            }
        }
    }
}
