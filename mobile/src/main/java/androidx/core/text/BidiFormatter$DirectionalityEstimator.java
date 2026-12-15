package androidx.core.text;

/** BidiFormatter.java */
class BidiFormatter$DirectionalityEstimator {
    private static final byte[] DIR_TYPE_CACHE = new byte[1792];
    private static final int DIR_TYPE_CACHE_SIZE = 1792;
    private int charIndex;
    private final boolean isHtml;
    private char lastChar;
    private final int length;
    private final CharSequence text;

    static {
        for (int index = 0; index < 1792; index++) {
            DIR_TYPE_CACHE[index] = Character.getDirectionality(index);
        }
    }

    public BidiFormatter$DirectionalityEstimator(CharSequence text, boolean isHtml) {
        this.text = text;
        this.isHtml = isHtml;
        this.length = text.length();
    }

    private static byte getCachedDirectionality(char character) {
        byte directionality;
        if (character < 1792) {
            directionality = DIR_TYPE_CACHE[character];
        } else {
            directionality = Character.getDirectionality(character);
        }

        return directionality;
    }

    private byte skipEntityBackward() {
        int charIndex = this.charIndex;

        char character;
        do {
            int charIndex2 = this.charIndex;
            if (charIndex2 <= 0) {
                break;
            }

            CharSequence text = this.text;
            this.charIndex = --charIndex2;
            character = text.charAt(charIndex2);
            this.lastChar = character;
            if (character == '&') {
                return 12;
            }
        } while (character != ';');

        this.charIndex = charIndex;
        this.lastChar = ';';
        return 13;
    }

    private byte skipEntityForward() {
        while (true) {
            int charIndex = this.charIndex;
            if (charIndex < this.length) {
                CharSequence text = this.text;
                this.charIndex = charIndex + 1;
                char character = text.charAt(charIndex);
                this.lastChar = character;
                if (character != ';') {
                    continue;
                }
            }

            return 12;
        }
    }

    private byte skipTagBackward() {
        int charIndex = this.charIndex;

        while (true) {
            int charIndex2 = this.charIndex;
            if (charIndex2 <= 0) {
                break;
            }

            CharSequence text = this.text;
            this.charIndex = --charIndex2;
            char character = text.charAt(charIndex2);
            this.lastChar = character;
            if (character == '<') {
                return 12;
            }

            if (character == '>') {
                break;
            }

            if (character == '"' || character == '\'') {
                while (true) {
                    charIndex2 = this.charIndex;
                    if (charIndex2 <= 0) {
                        break;
                    }

                    text = this.text;
                    this.charIndex = --charIndex2;
                    char character2 = text.charAt(charIndex2);
                    this.lastChar = character2;
                    if (character2 == character) {
                        break;
                    }
                }
            }
        }

        this.charIndex = charIndex;
        this.lastChar = '>';
        return 13;
    }

    private byte skipTagForward() {
        int charIndex = this.charIndex;

        while (true) {
            int charIndex2 = this.charIndex;
            if (charIndex2 >= this.length) {
                this.charIndex = charIndex;
                this.lastChar = '<';
                return 13;
            }

            CharSequence text = this.text;
            this.charIndex = charIndex2 + 1;
            char character = text.charAt(charIndex2);
            this.lastChar = character;
            if (character == '>') {
                return 12;
            }

            if (character == '"' || character == '\'') {
                while (true) {
                    charIndex2 = this.charIndex;
                    if (charIndex2 >= this.length) {
                        break;
                    }

                    text = this.text;
                    this.charIndex = charIndex2 + 1;
                    char character2 = text.charAt(charIndex2);
                    this.lastChar = character2;
                    if (character2 == character) {
                        break;
                    }
                }
            }
        }
    }

    public byte dirTypeBackward() {
        char character = this.text.charAt(this.charIndex - 1);
        this.lastChar = character;
        if (Character.isLowSurrogate(character)) {
            int number = Character.codePointBefore(this.text, this.charIndex);
            this.charIndex = this.charIndex - Character.charCount(number);
            return Character.getDirectionality(number);
        } else {
            this.charIndex--;
            byte octet = getCachedDirectionality(this.lastChar);
            byte octet2 = octet;
            if (this.isHtml) {
                char lastChar = this.lastChar;
                if (lastChar == '>') {
                    octet2 = this.skipTagBackward();
                } else {
                    octet2 = octet;
                    if (lastChar == ';') {
                        octet2 = this.skipEntityBackward();
                    }
                }
            }

            return octet2;
        }
    }

    public byte dirTypeForward() {
        char character = this.text.charAt(this.charIndex);
        this.lastChar = character;
        if (Character.isHighSurrogate(character)) {
            int number = Character.codePointAt(this.text, this.charIndex);
            this.charIndex = this.charIndex + Character.charCount(number);
            return Character.getDirectionality(number);
        } else {
            this.charIndex++;
            byte octet = getCachedDirectionality(this.lastChar);
            byte octet2 = octet;
            if (this.isHtml) {
                char lastChar = this.lastChar;
                if (lastChar == '<') {
                    octet2 = this.skipTagForward();
                } else {
                    octet2 = octet;
                    if (lastChar == '&') {
                        octet2 = this.skipEntityForward();
                    }
                }
            }

            return octet2;
        }
    }

    public int getEntryDir() {
        this.charIndex = 0;
        int number = 0;
        byte octet = 0;
        int number2 = octet;

        while (this.charIndex < this.length && number == 0) {
            byte octet2 = this.dirTypeForward();
            if (octet2 != 0) {
                if (octet2 != 1 && octet2 != 2) {
                    if (octet2 == 9) {
                        continue;
                    }

                    switch (octet2) {
                        case 14:
                        case 15:
                            number2++;
                            octet = -1;
                            continue;
                        case 16:
                        case 17:
                            number2++;
                            octet = 1;
                            continue;
                        case 18:
                            number2--;
                            octet = 0;
                            continue;
                    }
                } else if (number2 == 0) {
                    return 1;
                }
            } else if (number2 == 0) {
                return -1;
            }

            number = number2;
        }

        if (number == 0) {
            return 0;
        } else if (octet != 0) {
            return octet;
        } else {
            while (this.charIndex > 0) {
                switch (this.dirTypeBackward()) {
                    case 14:
                    case 15:
                        if (number == number2) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (number == number2) {
                            return 1;
                        }
                        break;
                    case 18:
                        number2++;
                    default:
                        continue;
                }

                number2--;
            }

            return 0;
        }
    }

    public int getExitDir() {
        this.charIndex = this.length;
        int number = 0;

        while (true) {
            int number2 = number;
            number = number;

            int number3;
            label50:
            while (true) {
                number3 = number;
                if (this.charIndex <= 0) {
                    return 0;
                }

                byte octet = this.dirTypeBackward();
                if (octet != 0) {
                    if (octet != 1 && octet != 2) {
                        number = number;
                        if (octet != 9) {
                            switch (octet) {
                                case 14:
                                case 15:
                                    if (number2 == number3) {
                                        return -1;
                                    }
                                    break;
                                case 16:
                                case 17:
                                    if (number2 == number3) {
                                        return 1;
                                    }
                                    break;
                                case 18:
                                    number = number3 + 1;
                                    continue;
                                default:
                                    number = number3;
                                    if (number2 == 0) {
                                        break label50;
                                    }
                                    continue;
                            }

                            number = number3 - 1;
                        }
                    } else {
                        if (number == 0) {
                            return 1;
                        }

                        number = number;
                        if (number2 == 0) {
                            break;
                        }
                    }
                } else {
                    if (number == 0) {
                        return -1;
                    }

                    number = number;
                    if (number2 == 0) {
                        break;
                    }
                }
            }

            number = number3;
        }
    }
}
