package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import java.util.Arrays;

public final class JsonStringEncoder {
    private static final byte[] HB = CharTypes.copyHexBytes();
    private static final char[] HC = CharTypes.copyHexChars();
    private static final int INITIAL_BYTE_BUFFER_SIZE = 200;
    private static final int INITIAL_CHAR_BUFFER_SIZE = 120;
    private static final int SURR1_FIRST = 55296;
    private static final int SURR1_LAST = 56319;
    private static final int SURR2_FIRST = 56320;
    private static final int SURR2_LAST = 57343;
    private static final JsonStringEncoder instance = new JsonStringEncoder();

    private int _appendByte(int number, int number2, ByteArrayBuilder byteArrayBuilder, int number3) {
        byteArrayBuilder.setCurrentSegmentLength(number3);
        byteArrayBuilder.append(92);
        if (number2 < 0) {
            byteArrayBuilder.append(117);
            if (number > 255) {
                byte[] bytes = HB;
                byteArrayBuilder.append(bytes[number >> 12]);
                byteArrayBuilder.append(bytes[number >> 8 & 15]);
                number &= 255;
            } else {
                byteArrayBuilder.append(48);
                byteArrayBuilder.append(48);
            }

            byte[] bytes2 = HB;
            byteArrayBuilder.append(bytes2[number >> 4]);
            byteArrayBuilder.append(bytes2[number & 15]);
        } else {
            byteArrayBuilder.append((byte)number2);
        }

        return byteArrayBuilder.getCurrentSegmentLength();
    }

    private int _appendNamed(int number, char[] characters) {
        characters[1] = (char)number;
        return 2;
    }

    private int _appendNumeric(int number, char[] characters) {
        characters[1] = 'u';
        char[] characters2 = HC;
        characters[4] = characters2[number >> 4];
        characters[5] = characters2[number & 15];
        return 6;
    }

    private static int _convert(int number, int number2) {
        if (number2 >= 56320 && number2 <= 57343) {
            return (number - 55296 << 10) + 65536 + (number2 - 56320);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Broken surrogate pair: first char 0x");
            builder.append(Integer.toHexString(number));
            builder.append(", second 0x");
            builder.append(Integer.toHexString(number2));
            builder.append("; illegal combination");
            throw new IllegalArgumentException(builder.toString());
        }
    }

    private static void _illegal(int number) {
        throw new IllegalArgumentException(UTF8Writer.illegalSurrogateDesc(number));
    }

    private char[] _qbuf() {
        return new char[]{'\\', '\u0000', '0', '0', '\u0000', '\u0000'};
    }

    public static JsonStringEncoder getInstance() {
        return instance;
    }

    public byte[] encodeAsUTF8(CharSequence charSequence) {
        int number = charSequence.length();
        int number2 = 200;
        byte[] bytes = new byte[200];
        ByteArrayBuilder byteArrayBuilder = null;
        int number3 = 0;
        int number4 = 0;

        while (true) {
            if (number3 >= number) {
                return byteArrayBuilder == null ? Arrays.copyOfRange(bytes, 0, number4) : byteArrayBuilder.completeAndCoalesce(number4);
            }

            int number5 = number3 + 1;

            int number6;
            ByteArrayBuilder byteArrayBuilder2;
            for (number6 = charSequence.charAt(number3); number6 <= 127; byteArrayBuilder = byteArrayBuilder2) {
                number3 = number2;
                byte[] bytes2 = bytes;
                byteArrayBuilder2 = byteArrayBuilder;
                int number7 = number4;
                if (number4 >= number2) {
                    byteArrayBuilder2 = byteArrayBuilder;
                    if (byteArrayBuilder == null) {
                        byteArrayBuilder2 = ByteArrayBuilder.fromInitial(bytes, number4);
                    }

                    bytes2 = byteArrayBuilder2.finishCurrentSegment();
                    number3 = bytes2.length;
                    number7 = 0;
                }

                number4 = number7 + 1;
                bytes2[number7] = (byte)number6;
                if (number5 >= number) {
                    return byteArrayBuilder2 == null ? Arrays.copyOfRange(bytes2, 0, number4) : byteArrayBuilder2.completeAndCoalesce(number4);
                }

                number6 = charSequence.charAt(number5);
                number5++;
                number2 = number3;
                bytes = bytes2;
            }

            byteArrayBuilder2 = byteArrayBuilder;
            if (byteArrayBuilder == null) {
                byteArrayBuilder2 = ByteArrayBuilder.fromInitial(bytes, number4);
            }

            number3 = number2;
            byte[] bytes3 = bytes;
            int number8 = number4;
            if (number4 >= number2) {
                bytes3 = byteArrayBuilder2.finishCurrentSegment();
                number3 = bytes3.length;
                number8 = 0;
            }

            label76: {
                if (number6 < 2048) {
                    number2 = number8 + 1;
                    bytes3[number8] = (byte)(number6 >> 6 | 192);
                } else {
                    if (number6 >= 55296 && number6 <= 57343) {
                        if (number6 > 56319) {
                            _illegal(number6);
                        }

                        if (number5 >= number) {
                            _illegal(number6);
                        }

                        number2 = _convert(number6, charSequence.charAt(number5));
                        if (number2 > 1114111) {
                            _illegal(number2);
                        }

                        int number9 = number8 + 1;
                        bytes3[number8] = (byte)(number2 >> 18 | 240);
                        number4 = number3;
                        number6 = number9;
                        if (number9 >= number3) {
                            bytes3 = byteArrayBuilder2.finishCurrentSegment();
                            number4 = bytes3.length;
                            number6 = 0;
                        }

                        number8 = number6 + 1;
                        bytes3[number6] = (byte)(number2 >> 12 & 63 | 128);
                        number3 = number4;
                        number6 = number8;
                        if (number8 >= number4) {
                            bytes3 = byteArrayBuilder2.finishCurrentSegment();
                            number3 = bytes3.length;
                            number6 = 0;
                        }

                        bytes3[number6] = (byte)(number2 >> 6 & 63 | 128);
                        number8 = number5 + 1;
                        number5 = number6 + 1;
                        number4 = number3;
                        number3 = number8;
                        number6 = number2;
                        break label76;
                    }

                    int number10 = number8 + 1;
                    bytes3[number8] = (byte)(number6 >> 12 | 224);
                    number4 = number3;
                    number2 = number10;
                    if (number10 >= number3) {
                        bytes3 = byteArrayBuilder2.finishCurrentSegment();
                        number4 = bytes3.length;
                        number2 = 0;
                    }

                    bytes3[number2] = (byte)(number6 >> 6 & 63 | 128);
                    number2++;
                    number3 = number4;
                }

                number4 = number3;
                number3 = number5;
                number5 = number2;
            }

            number2 = number4;
            bytes = bytes3;
            number8 = number5;
            if (number5 >= number4) {
                bytes = byteArrayBuilder2.finishCurrentSegment();
                number2 = bytes.length;
                number8 = 0;
            }

            bytes[number8] = (byte)(number6 & 63 | 128);
            number4 = number8 + 1;
            byteArrayBuilder = byteArrayBuilder2;
        }
    }

    public byte[] encodeAsUTF8(String text) {
        int number = text.length();
        int number2 = 200;
        byte[] bytes = new byte[200];
        ByteArrayBuilder byteArrayBuilder = null;
        int number3 = 0;
        int number4 = 0;

        while (true) {
            if (number3 >= number) {
                return byteArrayBuilder == null ? Arrays.copyOfRange(bytes, 0, number4) : byteArrayBuilder.completeAndCoalesce(number4);
            }

            int number5 = number3 + 1;

            int number6;
            ByteArrayBuilder byteArrayBuilder2;
            for (number6 = text.charAt(number3); number6 <= 127; byteArrayBuilder = byteArrayBuilder2) {
                number3 = number2;
                byte[] bytes2 = bytes;
                byteArrayBuilder2 = byteArrayBuilder;
                int number7 = number4;
                if (number4 >= number2) {
                    byteArrayBuilder2 = byteArrayBuilder;
                    if (byteArrayBuilder == null) {
                        byteArrayBuilder2 = ByteArrayBuilder.fromInitial(bytes, number4);
                    }

                    bytes2 = byteArrayBuilder2.finishCurrentSegment();
                    number3 = bytes2.length;
                    number7 = 0;
                }

                number4 = number7 + 1;
                bytes2[number7] = (byte)number6;
                if (number5 >= number) {
                    return byteArrayBuilder2 == null ? Arrays.copyOfRange(bytes2, 0, number4) : byteArrayBuilder2.completeAndCoalesce(number4);
                }

                number6 = text.charAt(number5);
                number5++;
                number2 = number3;
                bytes = bytes2;
            }

            byteArrayBuilder2 = byteArrayBuilder;
            if (byteArrayBuilder == null) {
                byteArrayBuilder2 = ByteArrayBuilder.fromInitial(bytes, number4);
            }

            number3 = number2;
            byte[] bytes3 = bytes;
            int number8 = number4;
            if (number4 >= number2) {
                bytes3 = byteArrayBuilder2.finishCurrentSegment();
                number3 = bytes3.length;
                number8 = 0;
            }

            label76: {
                if (number6 < 2048) {
                    number2 = number8 + 1;
                    bytes3[number8] = (byte)(number6 >> 6 | 192);
                } else {
                    if (number6 >= 55296 && number6 <= 57343) {
                        if (number6 > 56319) {
                            _illegal(number6);
                        }

                        if (number5 >= number) {
                            _illegal(number6);
                        }

                        number2 = _convert(number6, text.charAt(number5));
                        if (number2 > 1114111) {
                            _illegal(number2);
                        }

                        int number9 = number8 + 1;
                        bytes3[number8] = (byte)(number2 >> 18 | 240);
                        number6 = number3;
                        number4 = number9;
                        if (number9 >= number3) {
                            bytes3 = byteArrayBuilder2.finishCurrentSegment();
                            number6 = bytes3.length;
                            number4 = 0;
                        }

                        number8 = number4 + 1;
                        bytes3[number4] = (byte)(number2 >> 12 & 63 | 128);
                        number4 = number6;
                        number3 = number8;
                        if (number8 >= number6) {
                            bytes3 = byteArrayBuilder2.finishCurrentSegment();
                            number4 = bytes3.length;
                            number3 = 0;
                        }

                        bytes3[number3] = (byte)(number2 >> 6 & 63 | 128);
                        number6 = number2;
                        number2 = number5 + 1;
                        number5 = number3 + 1;
                        number3 = number2;
                        break label76;
                    }

                    int number10 = number8 + 1;
                    bytes3[number8] = (byte)(number6 >> 12 | 224);
                    number4 = number3;
                    number2 = number10;
                    if (number10 >= number3) {
                        bytes3 = byteArrayBuilder2.finishCurrentSegment();
                        number4 = bytes3.length;
                        number2 = 0;
                    }

                    bytes3[number2] = (byte)(number6 >> 6 & 63 | 128);
                    number2++;
                    number3 = number4;
                }

                number4 = number3;
                number3 = number5;
                number5 = number2;
            }

            number2 = number4;
            bytes = bytes3;
            number8 = number5;
            if (number5 >= number4) {
                bytes = byteArrayBuilder2.finishCurrentSegment();
                number2 = bytes.length;
                number8 = 0;
            }

            bytes[number8] = (byte)(number6 & 63 | 128);
            number4 = number8 + 1;
            byteArrayBuilder = byteArrayBuilder2;
        }
    }

    public void quoteAsString(CharSequence charSequence, StringBuilder builder) {
        int[] indices = CharTypes.get7BitOutputEscapes();
        int number = indices.length;
        int number2 = charSequence.length();
        char[] characters = null;
        int number3 = 0;

        while (number3 < number2) {
            char character = charSequence.charAt(number3);
            if (character < number && indices[character] != 0) {
                char[] characters2 = characters;
                if (characters == null) {
                    characters2 = this._qbuf();
                }

                char character2 = charSequence.charAt(number3);
                int number4 = indices[character2];
                if (number4 < 0) {
                    number4 = this._appendNumeric(character2, characters2);
                } else {
                    number4 = this._appendNamed(number4, characters2);
                }

                builder.append(characters2, 0, number4);
                number3++;
                characters = characters2;
            } else {
                builder.append(character);
                int number5 = number3 + 1;
                number3 = number5;
                if (number5 >= number2) {
                    break;
                }
            }
        }
    }

    public char[] quoteAsString(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return this.quoteAsString((String)charSequence);
        } else {
            char[] characters = new char[120];
            int[] indices = CharTypes.get7BitOutputEscapes();
            int number = indices.length;
            int number2 = charSequence.length();
            TextBuffer textBuffer = null;
            char[] characters2 = null;
            int number3 = 0;
            int number4 = 0;

            int number5;
            TextBuffer textBuffer2;
            char[] characters3;
            label62:
            while (true) {
                characters3 = characters;
                textBuffer2 = textBuffer;
                number5 = number4;
                if (number3 >= number2) {
                    break;
                }

                while (true) {
                    char character = charSequence.charAt(number3);
                    if (character < number && indices[character] != 0) {
                        characters3 = characters2;
                        if (characters2 == null) {
                            characters3 = this._qbuf();
                        }

                        int number6 = charSequence.charAt(number3);
                        number5 = indices[number6];
                        if (number5 < 0) {
                            number5 = this._appendNumeric(number6, characters3);
                        } else {
                            number5 = this._appendNamed(number5, characters3);
                        }

                        number6 = number4 + number5;
                        if (number6 > characters.length) {
                            number6 = characters.length - number4;
                            if (number6 > 0) {
                                System.arraycopy(characters3, 0, characters, number4, number6);
                            }

                            textBuffer2 = textBuffer;
                            if (textBuffer == null) {
                                textBuffer2 = TextBuffer.fromInitial(characters);
                            }

                            characters = textBuffer2.finishCurrentSegment();
                            number4 = number5 - number6;
                            System.arraycopy(characters3, number6, characters, 0, number4);
                            textBuffer = textBuffer2;
                        } else {
                            System.arraycopy(characters3, 0, characters, number4, number5);
                            number4 = number6;
                        }

                        number3++;
                        characters2 = characters3;
                        break;
                    }

                    characters3 = characters;
                    textBuffer2 = textBuffer;
                    number5 = number4;
                    if (number4 >= characters.length) {
                        textBuffer2 = textBuffer;
                        if (textBuffer == null) {
                            textBuffer2 = TextBuffer.fromInitial(characters);
                        }

                        characters3 = textBuffer2.finishCurrentSegment();
                        number5 = 0;
                    }

                    number4 = number5 + 1;
                    characters3[number5] = character;
                    if (++number3 >= number2) {
                        number5 = number4;
                        break label62;
                    }

                    characters = characters3;
                    textBuffer = textBuffer2;
                }
            }

            if (textBuffer2 == null) {
                return Arrays.copyOfRange(characters3, 0, number5);
            } else {
                textBuffer2.setCurrentLength(number5);
                return textBuffer2.contentsAsArray();
            }
        }
    }

    public char[] quoteAsString(String text) {
        char[] characters = new char[120];
        int[] indices = CharTypes.get7BitOutputEscapes();
        int number = indices.length;
        int number2 = text.length();
        TextBuffer textBuffer = null;
        int number3 = 0;
        int number4 = 0;
        char[] characters2 = null;

        int number5;
        TextBuffer textBuffer2;
        char[] characters3;
        label58:
        while (true) {
            characters3 = characters;
            textBuffer2 = textBuffer;
            number5 = number4;
            if (number3 >= number2) {
                break;
            }

            while (true) {
                char character = text.charAt(number3);
                if (character < number && indices[character] != 0) {
                    characters3 = characters2;
                    if (characters2 == null) {
                        characters3 = this._qbuf();
                    }

                    int number6 = text.charAt(number3);
                    number5 = indices[number6];
                    if (number5 < 0) {
                        number5 = this._appendNumeric(number6, characters3);
                    } else {
                        number5 = this._appendNamed(number5, characters3);
                    }

                    number6 = number4 + number5;
                    if (number6 > characters.length) {
                        number6 = characters.length - number4;
                        if (number6 > 0) {
                            System.arraycopy(characters3, 0, characters, number4, number6);
                        }

                        textBuffer2 = textBuffer;
                        if (textBuffer == null) {
                            textBuffer2 = TextBuffer.fromInitial(characters);
                        }

                        characters = textBuffer2.finishCurrentSegment();
                        number4 = number5 - number6;
                        System.arraycopy(characters3, number6, characters, 0, number4);
                        textBuffer = textBuffer2;
                    } else {
                        System.arraycopy(characters3, 0, characters, number4, number5);
                        number4 = number6;
                    }

                    number3++;
                    characters2 = characters3;
                    break;
                }

                characters3 = characters;
                textBuffer2 = textBuffer;
                number5 = number4;
                if (number4 >= characters.length) {
                    textBuffer2 = textBuffer;
                    if (textBuffer == null) {
                        textBuffer2 = TextBuffer.fromInitial(characters);
                    }

                    characters3 = textBuffer2.finishCurrentSegment();
                    number5 = 0;
                }

                number4 = number5 + 1;
                characters3[number5] = character;
                if (++number3 >= number2) {
                    number5 = number4;
                    break label58;
                }

                characters = characters3;
                textBuffer = textBuffer2;
            }
        }

        if (textBuffer2 == null) {
            return Arrays.copyOfRange(characters3, 0, number5);
        } else {
            textBuffer2.setCurrentLength(number5);
            return textBuffer2.contentsAsArray();
        }
    }

    public byte[] quoteAsUTF8(String text) {
        int number = text.length();
        byte[] currentSegment = new byte[200];
        ByteArrayBuilder byteArrayBuilder = null;
        int number2 = 0;
        int number3 = 0;

        while (true) {
            if (number2 >= number) {
                return byteArrayBuilder == null ? Arrays.copyOfRange(currentSegment, 0, number3) : byteArrayBuilder.completeAndCoalesce(number3);
            }

            int[] indices = CharTypes.get7BitOutputEscapes();

            while (true) {
                int number4 = text.charAt(number2);
                if (number4 > 127 || indices[number4] != 0) {
                    ByteArrayBuilder byteArrayBuilder2 = byteArrayBuilder;
                    if (byteArrayBuilder == null) {
                        byteArrayBuilder2 = ByteArrayBuilder.fromInitial(currentSegment, number3);
                    }

                    byte[] bytes = currentSegment;
                    int number5 = number3;
                    if (number3 >= currentSegment.length) {
                        bytes = byteArrayBuilder2.finishCurrentSegment();
                        number5 = 0;
                    }

                    number3 = number2 + 1;
                    number4 = text.charAt(number2);
                    if (number4 <= 127) {
                        number5 = this._appendByte(number4, indices[number4], byteArrayBuilder2, number5);
                        currentSegment = byteArrayBuilder2.getCurrentSegment();
                    } else {
                        if (number4 <= 2047) {
                            number2 = number5 + 1;
                            bytes[number5] = (byte)(number4 >> 6 | 192);
                            number4 = number4 & '?' | 128;
                            number5 = number2;
                            number2 = number4;
                        } else if (number4 >= '\ud800' && number4 <= '\udfff') {
                            if (number4 > '\udbff') {
                                _illegal(number4);
                            }

                            if (number3 >= number) {
                                _illegal(number4);
                            }

                            int number6 = _convert(number4, text.charAt(number3));
                            if (number6 > 1114111) {
                                _illegal(number6);
                            }

                            number4 = number5 + 1;
                            bytes[number5] = (byte)(number6 >> 18 | 240);
                            currentSegment = bytes;
                            number3 = number4;
                            if (number4 >= bytes.length) {
                                currentSegment = byteArrayBuilder2.finishCurrentSegment();
                                number3 = 0;
                            }

                            number5 = number3 + 1;
                            currentSegment[number3] = (byte)(number6 >> 12 & 63 | 128);
                            bytes = currentSegment;
                            number3 = number5;
                            if (number5 >= currentSegment.length) {
                                bytes = byteArrayBuilder2.finishCurrentSegment();
                                number3 = 0;
                            }

                            bytes[number3] = (byte)(number6 >> 6 & 63 | 128);
                            number4 = number6 & 63 | 128;
                            number5 = number3 + 1;
                            number3 = number2 + 2;
                            number2 = number4;
                        } else {
                            number2 = number5 + 1;
                            bytes[number5] = (byte)(number4 >> '\f' | 224);
                            currentSegment = bytes;
                            number5 = number2;
                            if (number2 >= bytes.length) {
                                currentSegment = byteArrayBuilder2.finishCurrentSegment();
                                number5 = 0;
                            }

                            currentSegment[number5] = (byte)(number4 >> 6 & 63 | 128);
                            number5++;
                            number2 = number4 & '?' | 128;
                            bytes = currentSegment;
                        }

                        currentSegment = bytes;
                        number4 = number5;
                        if (number5 >= bytes.length) {
                            currentSegment = byteArrayBuilder2.finishCurrentSegment();
                            number4 = 0;
                        }

                        currentSegment[number4] = (byte)number2;
                        number5 = number4 + 1;
                    }

                    byteArrayBuilder = byteArrayBuilder2;
                    number2 = number3;
                    number3 = number5;
                    break;
                }

                byte[] bytes2 = currentSegment;
                ByteArrayBuilder byteArrayBuilder3 = byteArrayBuilder;
                int number7 = number3;
                if (number3 >= currentSegment.length) {
                    byteArrayBuilder3 = byteArrayBuilder;
                    if (byteArrayBuilder == null) {
                        byteArrayBuilder3 = ByteArrayBuilder.fromInitial(currentSegment, number3);
                    }

                    bytes2 = byteArrayBuilder3.finishCurrentSegment();
                    number7 = 0;
                }

                number3 = number7 + 1;
                bytes2[number7] = (byte)number4;
                if (++number2 >= number) {
                    return byteArrayBuilder3 == null ? Arrays.copyOfRange(bytes2, 0, number3) : byteArrayBuilder3.completeAndCoalesce(number3);
                }

                currentSegment = bytes2;
                byteArrayBuilder = byteArrayBuilder3;
            }
        }
    }
}
