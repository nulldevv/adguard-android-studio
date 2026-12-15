package androidx.core.view;

/** WindowInsetsCompat.java */
final class WindowInsetsCompat$TypeImpl30 {
    private WindowInsetsCompat$TypeImpl30() {
    }

    public static int toPlatformType(int number) {
        int number2 = 0;
        byte octet = 1;

        while (octet <= 256) {
            int number3 = number2;
            label40:
            if ((number & octet) != 0) {
                if (octet != 1) {
                    if (octet != 2) {
                        if (octet != 4) {
                            if (octet != 8) {
                                if (octet != 16) {
                                    if (octet != 32) {
                                        if (octet != 64) {
                                            if (octet != 128) {
                                                number3 = number2;
                                                break label40;
                                            }

                                            number3 = F0.a();
                                        } else {
                                            number3 = E0.a();
                                        }
                                    } else {
                                        number3 = D0.a();
                                    }
                                } else {
                                    number3 = C0.a();
                                }
                            } else {
                                number3 = x.a();
                            }
                        } else {
                            number3 = B0.a();
                        }
                    } else {
                        number3 = A0.a();
                    }
                } else {
                    number3 = z0.a();
                }

                number3 = number2 | number3;
            }

            octet <<= 1;
            number2 = number3;
        }

        return number2;
    }
}
