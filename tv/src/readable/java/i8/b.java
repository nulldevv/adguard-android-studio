package i8;

import h8.e;
import kotlin.jvm.internal.p;
import m6.E;

/** ByteString.kt */
@kotlin.Metadata(
    d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\b\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\b\f\u0010\r\" \u0010\u0015\u001a\u00020\u000e8\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0016"},
    d2 = {"Lh8/e;", "Lh8/b;", "buffer", "", "offset", "byteCount", "Lm6/E;", "c", "(Lh8/e;Lh8/b;II)V", "", "s", "codePointCount", "b", "([BI)I", "", "a", "[C", "d", "()[C", "getHEX_DIGIT_CHARS$annotations", "()V", "HEX_DIGIT_CHARS", "okio"},
    k = 2,
    mv = {1, 9, 0}
)
public final class b {
    private b() {}

    public static final char[] a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(byte[] bytes, int number) {
        return b(bytes, number);
    }

    public static final int b(byte[] bytes, int number) {
        int number2 = bytes.length;
        int number3 = 0;
        int number4 = 0;
        int number5 = 0;

        label316:
        while (number3 < number2) {
            int number6 = bytes[number3];
            if (number6 >= 0) {
                int number7 = number5 + 1;
                if (number5 == number) {
                    return number4;
                }

                if ((number6 == 10 || number6 == 13 || (number6 < 0 || number6 >= 32) && (127 > number6 || number6 >= 160)) && number6 != 65533) {
                    byte octet;
                    if (number6 < 65536) {
                        octet = 1;
                    } else {
                        octet = 2;
                    }

                    number4 += octet;
                    number6 = number3 + 1;
                    number3 = number7;
                    number7 = number4;

                    while (true) {
                        number3 = number6;
                        number4 = number7;
                        number5 = number3;
                        if (number6 >= number2) {
                            continue label316;
                        }

                        byte octet2 = bytes[number6];
                        number3 = number6;
                        number4 = number7;
                        number5 = number3;
                        if (octet2 < 0) {
                            continue label316;
                        }

                        number6++;
                        number4 = number3 + 1;
                        if (number3 == number) {
                            return number7;
                        }

                        if (octet2 != 10 && octet2 != 13 && (octet2 >= 0 && octet2 < 32 || 127 <= octet2 && octet2 < 160) || octet2 == '�') {
                            return -1;
                        }

                        byte octet3;
                        if (octet2 < 65536) {
                            octet3 = 1;
                        } else {
                            octet3 = 2;
                        }

                        number7 += octet3;
                        number3 = number4;
                    }
                }

                return -1;
            } else if (number6 >> 5 == -2) {
                int number8 = number3 + 1;
                if (number2 <= number8) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                int number9 = bytes[number8];
                if ((number9 & 192) != 128) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                number6 = number9 ^ 3968 ^ number6 << 6;
                if (number6 < 128) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                number9 = number5 + 1;
                if (number5 == number) {
                    return number4;
                }

                if (number6 != 10 && number6 != 13 && (number6 >= 0 && number6 < 32 || 127 <= number6 && number6 < 160) || number6 == 65533) {
                    return -1;
                }

                byte octet4;
                if (number6 < 65536) {
                    octet4 = 1;
                } else {
                    octet4 = 2;
                }

                number4 += octet4;
                E value = E.a;
                number3 += 2;
                number5 = number9;
            } else if (number6 >> 4 == -2) {
                int number10 = number3 + 2;
                if (number2 <= number10) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                int number11 = bytes[number3 + 1];
                if ((number11 & 192) != 128) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                byte octet5 = bytes[number10];
                if ((octet5 & 192) == 128) {
                    number6 = number11 << 6 ^ -123008 ^ octet5 ^ number6 << 12;
                    if (number6 < 2048) {
                        if (number5 == number) {
                            return number4;
                        }

                        return -1;
                    }

                    if (55296 <= number6 && number6 < 57344) {
                        if (number5 == number) {
                            return number4;
                        }

                        return -1;
                    }

                    number11 = number5 + 1;
                    if (number5 == number) {
                        return number4;
                    }

                    if ((number6 == 10 || number6 == 13 || (number6 < 0 || number6 >= 32) && (127 > number6 || number6 >= 160)) && number6 != 65533) {
                        byte octet6;
                        if (number6 < 65536) {
                            octet6 = 1;
                        } else {
                            octet6 = 2;
                        }

                        number4 += octet6;
                        E value2 = E.a;
                        number3 += 3;
                        number5 = number11;
                        continue;
                    }

                    return -1;
                }

                if (number5 == number) {
                    return number4;
                }

                return -1;
            } else {
                if (number6 >> 3 != -2) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                int number12 = number3 + 3;
                if (number2 <= number12) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                int number13 = bytes[number3 + 1];
                if ((number13 & 192) != 128) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                byte octet7 = bytes[number3 + 2];
                if ((octet7 & 192) != 128) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                byte octet8 = bytes[number12];
                if ((octet8 & 192) != 128) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                number6 = octet8 ^ 3678080 ^ octet7 << 6 ^ number13 << 12 ^ number6 << 18;
                if (number6 > 1114111) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                if (55296 <= number6 && number6 < 57344) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                if (number6 < 65536) {
                    if (number5 == number) {
                        return number4;
                    }

                    return -1;
                }

                number13 = number5 + 1;
                if (number5 == number) {
                    return number4;
                }

                if (number6 != 10 && number6 != 13 && (number6 >= 0 && number6 < 32 || 127 <= number6 && number6 < 160) || number6 == 65533) {
                    return -1;
                }

                byte octet9;
                if (number6 < 65536) {
                    octet9 = 1;
                } else {
                    octet9 = 2;
                }

                number4 += octet9;
                E value3 = E.a;
                number3 += 4;
                number5 = number13;
            }
        }

        return number4;
    }

    public static final void c(e value, h8.b buffer, int number, int number2) {
        p.f(value, "<this>");
        p.f(buffer, "buffer");
        buffer.W0(value.i(), number, number2);
    }

    public static final char[] d() {
        return a;
    }
}
