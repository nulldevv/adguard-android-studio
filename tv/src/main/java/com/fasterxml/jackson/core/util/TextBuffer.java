package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.io.NumberInput;
import java.io.Writer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

public final class TextBuffer {
    static final int MAX_SEGMENT_LEN = 65536;
    static final int MIN_SEGMENT_LEN = 500;
    static final char[] NO_CHARS = new char[0];
    private final BufferRecycler _allocator;
    private char[] _currentSegment;
    private int _currentSize;
    private boolean _hasSegments;
    private char[] _inputBuffer;
    private int _inputLen;
    private int _inputStart;
    private char[] _resultArray;
    private String _resultString;
    private int _segmentSize;
    private ArrayList _segments;

    public TextBuffer(BufferRecycler bufferRecycler) {
        this._allocator = bufferRecycler;
    }

    public TextBuffer(BufferRecycler bufferRecycler, char[] characters) {
        this._allocator = bufferRecycler;
        this._currentSegment = characters;
        this._currentSize = characters.length;
        this._inputStart = -1;
    }

    private char[] buf(int number) {
        BufferRecycler bufferRecycler = this._allocator;
        return bufferRecycler != null ? bufferRecycler.allocCharBuffer(2, number) : new char[Math.max(number, 500)];
    }

    private char[] carr(int number) {
        return new char[number];
    }

    private void clearSegments() {
        this._hasSegments = false;
        this._segments.clear();
        this._segmentSize = 0;
        this._currentSize = 0;
    }

    private void expand(int number) {
        if (this._segments == null) {
            this._segments = new ArrayList();
        }

        char[] characters = this._currentSegment;
        this._hasSegments = true;
        this._segments.add(characters);
        this._segmentSize += characters.length;
        this._currentSize = 0;
        number = characters.length;
        int number2 = number + (number >> 1);
        number = 500;
        if (number2 >= 500) {
            int number3 = 65536;
            number = number2;
            if (number2 > 65536) {
                number = number3;
            }
        }

        this._currentSegment = this.carr(number);
    }

    public static TextBuffer fromInitial(char[] characters) {
        return new TextBuffer(null, characters);
    }

    private char[] resultArray() {
        String text = this._resultString;
        if (text != null) {
            return text.toCharArray();
        } else {
            int number = this._inputStart;
            if (number >= 0) {
                int number2 = this._inputLen;
                if (number2 < 1) {
                    return NO_CHARS;
                } else {
                    return number == 0 ? Arrays.copyOf(this._inputBuffer, number2) : Arrays.copyOfRange(this._inputBuffer, number, number2 + number);
                }
            } else {
                int number3 = this.size();
                if (number3 < 1) {
                    return NO_CHARS;
                } else {
                    char[] characters = this.carr(number3);
                    ArrayList arrayList = this._segments;
                    int number4;
                    if (arrayList != null) {
                        int number5 = arrayList.size();
                        number = 0;
                        number3 = 0;

                        while (true) {
                            number4 = number3;
                            if (number >= number5) {
                                break;
                            }

                            char[] characters2 = (char[])this._segments.get(number);
                            number4 = characters2.length;
                            System.arraycopy(characters2, 0, characters, number3, number4);
                            number3 += number4;
                            number++;
                        }
                    } else {
                        number4 = 0;
                    }

                    System.arraycopy(this._currentSegment, 0, characters, number4, this._currentSize);
                    return characters;
                }
            }
        }
    }

    private void unshare(int number) {
        int number2 = this._inputLen;
        this._inputLen = 0;
        char[] characters = this._inputBuffer;
        this._inputBuffer = null;
        int number3 = this._inputStart;
        this._inputStart = -1;
        number += number2;
        char[] characters2 = this._currentSegment;
        if (characters2 == null || number > characters2.length) {
            this._currentSegment = this.buf(number);
        }

        if (number2 > 0) {
            System.arraycopy(characters, number3, this._currentSegment, 0, number2);
        }

        this._segmentSize = 0;
        this._currentSize = number2;
    }

    public void append(char character) {
        if (this._inputStart >= 0) {
            this.unshare(16);
        }

        this._resultString = null;
        this._resultArray = null;
        char[] characters = this._currentSegment;
        char[] characters2 = characters;
        if (this._currentSize >= characters.length) {
            this.expand(1);
            characters2 = this._currentSegment;
        }

        int number = this._currentSize++;
        characters2[number] = character;
    }

    public void append(String text, int number, int number2) {
        if (this._inputStart >= 0) {
            this.unshare(number2);
        }

        this._resultString = null;
        this._resultArray = null;
        char[] characters = this._currentSegment;
        int number3 = characters.length;
        int number4 = this._currentSize;
        int number5 = number3 - number4;
        if (number5 >= number2) {
            text.getChars(number, number + number2, characters, number4);
            this._currentSize += number2;
        } else {
            number3 = number;
            int number6 = number2;
            if (number5 > 0) {
                number3 = number + number5;
                text.getChars(number, number3, characters, number4);
                number6 = number2 - number5;
            }

            while (true) {
                this.expand(number6);
                number2 = Math.min(this._currentSegment.length, number6);
                number = number3 + number2;
                text.getChars(number3, number, this._currentSegment, 0);
                this._currentSize += number2;
                number6 -= number2;
                if (number6 <= 0) {
                    return;
                }

                number3 = number;
            }
        }
    }

    public void append(char[] characters, int number, int number2) {
        if (this._inputStart >= 0) {
            this.unshare(number2);
        }

        this._resultString = null;
        this._resultArray = null;
        char[] characters2 = this._currentSegment;
        int number3 = characters2.length;
        int number4 = this._currentSize;
        int number5 = number3 - number4;
        if (number5 >= number2) {
            System.arraycopy(characters, number, characters2, number4, number2);
            this._currentSize += number2;
        } else {
            int number6 = number;
            number3 = number2;
            if (number5 > 0) {
                System.arraycopy(characters, number, characters2, number4, number5);
                number6 = number + number5;
                number3 = number2 - number5;
            }

            do {
                this.expand(number3);
                int number7 = Math.min(this._currentSegment.length, number3);
                System.arraycopy(characters, number6, this._currentSegment, 0, number7);
                this._currentSize += number7;
                number6 += number7;
                number = number3 - number7;
                number3 = number;
            } while (number > 0);
        }
    }

    public char[] contentsAsArray() {
        char[] characters = this._resultArray;
        char[] characters2 = characters;
        if (characters == null) {
            characters2 = this.resultArray();
            this._resultArray = characters2;
        }

        return characters2;
    }

    public BigDecimal contentsAsDecimal() {
        char[] characters = this._resultArray;
        if (characters != null) {
            return NumberInput.parseBigDecimal(characters);
        } else {
            int number = this._inputStart;
            if (number >= 0) {
                characters = this._inputBuffer;
                if (characters != null) {
                    return NumberInput.parseBigDecimal(characters, number, this._inputLen);
                }
            }

            if (this._segmentSize == 0) {
                characters = this._currentSegment;
                if (characters != null) {
                    return NumberInput.parseBigDecimal(characters, 0, this._currentSize);
                }
            }

            return NumberInput.parseBigDecimal(this.contentsAsArray());
        }
    }

    public double contentsAsDouble() {
        return NumberInput.parseDouble(this.contentsAsString());
    }

    public int contentsAsInt(boolean flag) {
        int number = this._inputStart;
        if (number >= 0) {
            char[] characters = this._inputBuffer;
            if (characters != null) {
                if (flag) {
                    return -NumberInput.parseInt(characters, number + 1, this._inputLen - 1);
                }

                return NumberInput.parseInt(characters, number, this._inputLen);
            }
        }

        return flag ? -NumberInput.parseInt(this._currentSegment, 1, this._currentSize - 1) : NumberInput.parseInt(this._currentSegment, 0, this._currentSize);
    }

    public long contentsAsLong(boolean flag) {
        int number = this._inputStart;
        if (number >= 0) {
            char[] characters = this._inputBuffer;
            if (characters != null) {
                if (flag) {
                    return -NumberInput.parseLong(characters, number + 1, this._inputLen - 1);
                }

                return NumberInput.parseLong(characters, number, this._inputLen);
            }
        }

        return flag
            ? -NumberInput.parseLong(this._currentSegment, 1, this._currentSize - 1)
            : NumberInput.parseLong(this._currentSegment, 0, this._currentSize);
    }

    public String contentsAsString() {
        if (this._resultString == null) {
            char[] characters = this._resultArray;
            if (characters != null) {
                this._resultString = new String(characters);
            } else {
                int number = this._inputStart;
                String text = "";
                if (number >= 0) {
                    int number2 = this._inputLen;
                    if (number2 < 1) {
                        this._resultString = "";
                        return "";
                    }

                    this._resultString = new String(this._inputBuffer, number, number2);
                } else {
                    number = this._segmentSize;
                    int number3 = this._currentSize;
                    if (number == 0) {
                        if (number3 != 0) {
                            text = new String(this._currentSegment, 0, number3);
                        }

                        this._resultString = text;
                    } else {
                        StringBuilder builder = new StringBuilder(number + number3);
                        ArrayList arrayList = this._segments;
                        if (arrayList != null) {
                            number = arrayList.size();

                            for (int index = 0; index < number; index++) {
                                char[] characters2 = (char[])this._segments.get(index);
                                builder.append(characters2, 0, characters2.length);
                            }
                        }

                        builder.append(this._currentSegment, 0, this._currentSize);
                        this._resultString = builder.toString();
                    }
                }
            }
        }

        return this._resultString;
    }

    public int contentsToWriter(Writer writer) throws java.io.IOException {
        char[] characters = this._resultArray;
        if (characters != null) {
            writer.write(characters);
            return this._resultArray.length;
        } else {
            String text = this._resultString;
            if (text != null) {
                writer.write(text);
                return this._resultString.length();
            } else {
                int number = this._inputStart;
                if (number >= 0) {
                    int number2 = this._inputLen;
                    if (number2 > 0) {
                        writer.write(this._inputBuffer, number, number2);
                    }

                    return number2;
                } else {
                    ArrayList arrayList = this._segments;
                    int number3;
                    if (arrayList != null) {
                        int number4 = arrayList.size();
                        int number5 = 0;
                        number = 0;

                        while (true) {
                            number3 = number;
                            if (number5 >= number4) {
                                break;
                            }

                            characters = (char[])this._segments.get(number5);
                            number3 = characters.length;
                            writer.write(characters, 0, number3);
                            number += number3;
                            number5++;
                        }
                    } else {
                        number3 = 0;
                    }

                    int number6 = this._currentSize;
                    number = number3;
                    if (number6 > 0) {
                        writer.write(this._currentSegment, 0, number6);
                        number = number3 + number6;
                    }

                    return number;
                }
            }
        }
    }

    public char[] emptyAndGetCurrentSegment() {
        this._inputStart = -1;
        this._currentSize = 0;
        this._inputLen = 0;
        this._inputBuffer = null;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            this.clearSegments();
        }

        char[] characters = this._currentSegment;
        char[] characters2 = characters;
        if (characters == null) {
            characters2 = this.buf(0);
            this._currentSegment = characters2;
        }

        return characters2;
    }

    public void ensureNotShared() {
        if (this._inputStart >= 0) {
            this.unshare(16);
        }
    }

    public char[] expandCurrentSegment() {
        char[] characters = this._currentSegment;
        int number = characters.length;
        int number2 = (number >> 1) + number;
        int number3 = number2;
        if (number2 > 65536) {
            number3 = (number >> 2) + number;
        }

        characters = Arrays.copyOf(characters, number3);
        this._currentSegment = characters;
        return characters;
    }

    public char[] expandCurrentSegment(int number) {
        char[] characters = this._currentSegment;
        if (characters.length >= number) {
            return characters;
        } else {
            characters = Arrays.copyOf(characters, number);
            this._currentSegment = characters;
            return characters;
        }
    }

    public char[] finishCurrentSegment() {
        if (this._segments == null) {
            this._segments = new ArrayList();
        }

        this._hasSegments = true;
        this._segments.add(this._currentSegment);
        int number = this._currentSegment.length;
        this._segmentSize += number;
        this._currentSize = 0;
        int number2 = number + (number >> 1);
        number = 500;
        if (number2 >= 500) {
            int number3 = 65536;
            number = number2;
            if (number2 > 65536) {
                number = number3;
            }
        }

        char[] characters = this.carr(number);
        this._currentSegment = characters;
        return characters;
    }

    public char[] getBufferWithoutReset() {
        return this._currentSegment;
    }

    public char[] getCurrentSegment() {
        if (this._inputStart >= 0) {
            this.unshare(1);
        } else {
            char[] characters = this._currentSegment;
            if (characters == null) {
                this._currentSegment = this.buf(0);
            } else if (this._currentSize >= characters.length) {
                this.expand(1);
            }
        }

        return this._currentSegment;
    }

    public int getCurrentSegmentSize() {
        return this._currentSize;
    }

    public char[] getTextBuffer() {
        if (this._inputStart >= 0) {
            return this._inputBuffer;
        } else {
            char[] characters = this._resultArray;
            if (characters != null) {
                return characters;
            } else {
                String text = this._resultString;
                if (text != null) {
                    characters = text.toCharArray();
                    this._resultArray = characters;
                    return characters;
                } else if (!this._hasSegments) {
                    char[] characters2 = this._currentSegment;
                    characters = characters2;
                    if (characters2 == null) {
                        characters = NO_CHARS;
                    }

                    return characters;
                } else {
                    return this.contentsAsArray();
                }
            }
        }
    }

    public int getTextOffset() {
        int number = this._inputStart;
        if (number < 0) {
            number = 0;
        }

        return number;
    }

    public boolean hasTextAsCharacters() {
        return this._inputStart >= 0 || this._resultArray != null || this._resultString == null;
    }

    public void releaseBuffers() {
        this._inputStart = -1;
        this._currentSize = 0;
        this._inputLen = 0;
        this._inputBuffer = null;
        this._resultArray = null;
        if (this._hasSegments) {
            this.clearSegments();
        }

        BufferRecycler bufferRecycler = this._allocator;
        if (bufferRecycler != null) {
            char[] characters = this._currentSegment;
            if (characters != null) {
                this._currentSegment = null;
                bufferRecycler.releaseCharBuffer(2, characters);
            }
        }
    }

    public void resetWith(char character) {
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            this.clearSegments();
        } else if (this._currentSegment == null) {
            this._currentSegment = this.buf(1);
        }

        this._currentSegment[0] = character;
        this._segmentSize = 1;
        this._currentSize = 1;
    }

    public void resetWithCopy(String text, int number, int number2) {
        this._inputBuffer = null;
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            this.clearSegments();
        } else if (this._currentSegment == null) {
            this._currentSegment = this.buf(number2);
        }

        this._segmentSize = 0;
        this._currentSize = 0;
        this.append(text, number, number2);
    }

    public void resetWithCopy(char[] characters, int number, int number2) {
        this._inputBuffer = null;
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            this.clearSegments();
        } else if (this._currentSegment == null) {
            this._currentSegment = this.buf(number2);
        }

        this._segmentSize = 0;
        this._currentSize = 0;
        this.append(characters, number, number2);
    }

    public void resetWithEmpty() {
        this._inputStart = -1;
        this._currentSize = 0;
        this._inputLen = 0;
        this._inputBuffer = null;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            this.clearSegments();
        }
    }

    public void resetWithShared(char[] characters, int number, int number2) {
        this._resultString = null;
        this._resultArray = null;
        this._inputBuffer = characters;
        this._inputStart = number;
        this._inputLen = number2;
        if (this._hasSegments) {
            this.clearSegments();
        }
    }

    public void resetWithString(String text) {
        this._inputBuffer = null;
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = text;
        this._resultArray = null;
        if (this._hasSegments) {
            this.clearSegments();
        }

        this._currentSize = 0;
    }

    public String setCurrentAndReturn(int number) {
        this._currentSize = number;
        if (this._segmentSize > 0) {
            return this.contentsAsString();
        } else {
            String text;
            if (number == 0) {
                text = "";
            } else {
                text = new String(this._currentSegment, 0, number);
            }

            this._resultString = text;
            return text;
        }
    }

    public void setCurrentLength(int number) {
        this._currentSize = number;
    }

    public int size() {
        if (this._inputStart >= 0) {
            return this._inputLen;
        } else {
            char[] characters = this._resultArray;
            if (characters != null) {
                return characters.length;
            } else {
                String text = this._resultString;
                return text != null ? text.length() : this._segmentSize + this._currentSize;
            }
        }
    }

    public String toString() {
        return this.contentsAsString();
    }
}
