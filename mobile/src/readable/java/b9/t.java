package b9;

import e9.x;
import g9.a;
import g9.c;
import g9.h;

/** ThematicBreakParser.java */
public class t extends a {
    public final x a = new x();

    public static boolean i(CharSequence charSequence, int number) {
        return j(charSequence, number);
    }

    public static boolean j(CharSequence charSequence, int number) {
        int number2 = charSequence.length();
        boolean flag = false;
        int number3 = 0;
        int number4 = 0;
        int number5 = number4;

        while (number < number2) {
            char character = charSequence.charAt(number);
            int number6 = number3;
            int number7 = number4;
            int number8 = number5;
            if (character != '\t') {
                number6 = number3;
                number7 = number4;
                number8 = number5;
                if (character != ' ') {
                    if (character != '*') {
                        if (character != '-') {
                            if (character != '_') {
                                return false;
                            }

                            number7 = number4 + 1;
                            number6 = number3;
                            number8 = number5;
                        } else {
                            number6 = number3 + 1;
                            number7 = number4;
                            number8 = number5;
                        }
                    } else {
                        number8 = number5 + 1;
                        number7 = number4;
                        number6 = number3;
                    }
                }
            }

            number++;
            number3 = number6;
            number4 = number7;
            number5 = number8;
        }

        if ((number3 < 3 || number4 != 0 || number5 != 0) && (number4 < 3 || number3 != 0 || number5 != 0)) {
            if (number5 < 3) {
                return flag;
            }

            if (number3 != 0) {
                return flag;
            }

            if (number4 != 0) {
                return flag;
            }
        }

        return true;
    }

    public c e(h value) {
        return c.d();
    }

    public e9.a g() {
        return this.a;
    }
}
