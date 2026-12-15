package d9;

/** LinkScanner.java */
public class c {
    public static int a(CharSequence charSequence, int number) {
        if (number >= charSequence.length()) {
            return -1;
        } else if (charSequence.charAt(number) != '<') {
            return b(charSequence, number);
        } else {
            while (++number < charSequence.length()) {
                int number2 = charSequence.charAt(number);
                if (number2 == 10 || number2 == 60) {
                    break;
                }

                if (number2 == 62) {
                    return number + 1;
                }

                if (number2 == 92) {
                    number2 = number + 1;
                    if (d.g(charSequence, number2)) {
                        number = number2;
                    }
                }
            }

            return -1;
        }
    }

    public static int b(CharSequence charSequence, int number) {
        int number2 = 0;
        int number3 = number;

        while (number3 < charSequence.length()) {
            char character = charSequence.charAt(number3);
            if (character == 0 || character == ' ') {
                if (number3 == number) {
                    number3 = -1;
                }

                return number3;
            }

            int number4;
            int number5;
            if (character != '\\') {
                if (character != '(') {
                    if (character != ')') {
                        number4 = number2;
                        number5 = number3;
                        if (Character.isISOControl(character)) {
                            if (number3 == number) {
                                number3 = -1;
                            }

                            return number3;
                        }
                    } else {
                        if (number2 == 0) {
                            return number3;
                        }

                        number4 = number2 - 1;
                        number5 = number3;
                    }
                } else {
                    number4 = ++number2;
                    number5 = number3;
                    if (number2 > 32) {
                        return -1;
                    }
                }
            } else {
                int number6 = number3 + 1;
                number4 = number2;
                number5 = number3;
                if (d.g(charSequence, number6)) {
                    number5 = number6;
                    number4 = number2;
                }
            }

            number3 = number5 + 1;
            number2 = number4;
        }

        return charSequence.length();
    }

    public static int c(CharSequence charSequence, int number) {
        while (number < charSequence.length()) {
            switch (charSequence.charAt(number)) {
                case '[':
                    return -1;
                case '\\':
                    int number2 = number + 1;
                    if (d.g(charSequence, number2)) {
                        number = number2;
                    }
                default:
                    number++;
                    break;
                case ']':
                    return number;
            }
        }

        return charSequence.length();
    }

    public static int d(CharSequence charSequence, int number) {
        if (number >= charSequence.length()) {
            return -1;
        } else {
            char character = charSequence.charAt(number);
            char character2 = '"';
            if (character != '"') {
                character2 = '\'';
                if (character != '\'') {
                    if (character != '(') {
                        return -1;
                    }

                    character2 = ')';
                }
            }

            number = e(charSequence, number + 1, character2);
            if (number == -1) {
                return -1;
            } else {
                return number < charSequence.length() && charSequence.charAt(number) == character2 ? number + 1 : -1;
            }
        }
    }

    public static int e(CharSequence charSequence, int number, char character) {
        while (number < charSequence.length()) {
            int number2;
            label28: {
                char character2 = charSequence.charAt(number);
                if (character2 == '\\') {
                    number2 = number + 1;
                    if (d.g(charSequence, number2)) {
                        break label28;
                    }
                }

                if (character2 == character) {
                    return number;
                }

                number2 = number;
                if (character == ')') {
                    number2 = number;
                    if (character2 == '(') {
                        return -1;
                    }
                }
            }

            number = number2 + 1;
        }

        return charSequence.length();
    }
}
