package androidx.emoji2.text;

/** EmojiProcessor.java */
final class EmojiProcessor$CodepointIndexFinder {
    private static final int INVALID_INDEX = -1;

    private EmojiProcessor$CodepointIndexFinder() {
    }

    public static int findIndexBackward(CharSequence charSequence, int number, int number2) {
        int number3 = charSequence.length();
        if (number < 0 || number3 < number) {
            return -1;
        } else if (number2 < 0) {
            return -1;
        } else {
            label43:
            while (true) {
                boolean flag = false;

                while (number2 != 0) {
                    if (--number < 0) {
                        if (flag) {
                            return -1;
                        }

                        return 0;
                    }

                    char character = charSequence.charAt(number);
                    if (flag) {
                        if (!Character.isHighSurrogate(character)) {
                            return -1;
                        }

                        number2--;
                        continue label43;
                    }

                    if (!Character.isSurrogate(character)) {
                        number2--;
                    } else {
                        if (Character.isHighSurrogate(character)) {
                            return -1;
                        }

                        flag = true;
                    }
                }

                return number;
            }
        }
    }

    public static int findIndexForward(CharSequence charSequence, int number, int number2) {
        int number3 = charSequence.length();
        if (number < 0 || number3 < number) {
            return -1;
        } else if (number2 < 0) {
            return -1;
        } else {
            label43:
            while (true) {
                boolean flag = false;

                while (number2 != 0) {
                    if (number >= number3) {
                        if (flag) {
                            return -1;
                        }

                        return number3;
                    }

                    char character = charSequence.charAt(number);
                    if (flag) {
                        if (!Character.isLowSurrogate(character)) {
                            return -1;
                        }

                        number2--;
                        number++;
                        continue label43;
                    }

                    if (!Character.isSurrogate(character)) {
                        number2--;
                        number++;
                    } else {
                        if (Character.isLowSurrogate(character)) {
                            return -1;
                        }

                        number++;
                        flag = true;
                    }
                }

                return number;
            }
        }
    }
}
