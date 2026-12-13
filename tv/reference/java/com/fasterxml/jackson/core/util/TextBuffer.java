package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.p278io.NumberInput;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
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
    private ArrayList<char[]> _segments;

    public TextBuffer(BufferRecycler bufferRecycler) {
        this._allocator = bufferRecycler;
    }

    private char[] buf(int i9) {
        BufferRecycler bufferRecycler = this._allocator;
        return bufferRecycler != null ? bufferRecycler.allocCharBuffer(2, i9) : new char[Math.max(i9, 500)];
    }

    private char[] carr(int i9) {
        return new char[i9];
    }

    private void clearSegments() {
        this._hasSegments = false;
        this._segments.clear();
        this._segmentSize = 0;
        this._currentSize = 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026 A[PHI: r0
  0x0026: PHI (r0v8 int) = (r0v6 int), (r0v7 int) binds: [B:6:0x0024, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    private void expand(int i9) {
        if (this._segments == null) {
            this._segments = new ArrayList<>();
        }
        char[] cArr = this._currentSegment;
        this._hasSegments = true;
        this._segments.add(cArr);
        this._segmentSize += cArr.length;
        this._currentSize = 0;
        int length = cArr.length;
        int i10 = length + (length >> 1);
        int i11 = 500;
        if (i10 < 500) {
            i10 = i11;
        } else {
            i11 = 65536;
            if (i10 > 65536) {
                i10 = i11;
            }
        }
        this._currentSegment = carr(i10);
    }

    public static TextBuffer fromInitial(char[] cArr) {
        return new TextBuffer(null, cArr);
    }

    private char[] resultArray() {
        int i9;
        String str = this._resultString;
        if (str != null) {
            return str.toCharArray();
        }
        int i10 = this._inputStart;
        if (i10 >= 0) {
            int i11 = this._inputLen;
            if (i11 < 1) {
                return NO_CHARS;
            }
            return i10 == 0 ? Arrays.copyOf(this._inputBuffer, i11) : Arrays.copyOfRange(this._inputBuffer, i10, i11 + i10);
        }
        int size = size();
        if (size < 1) {
            return NO_CHARS;
        }
        char[] carr = carr(size);
        ArrayList<char[]> arrayList = this._segments;
        if (arrayList != null) {
            int size2 = arrayList.size();
            i9 = 0;
            for (int i12 = 0; i12 < size2; i12++) {
                char[] cArr = this._segments.get(i12);
                int length = cArr.length;
                System.arraycopy(cArr, 0, carr, i9, length);
                i9 += length;
            }
        } else {
            i9 = 0;
        }
        System.arraycopy(this._currentSegment, 0, carr, i9, this._currentSize);
        return carr;
    }

    private void unshare(int i9) {
        int i10 = this._inputLen;
        this._inputLen = 0;
        char[] cArr = this._inputBuffer;
        this._inputBuffer = null;
        int i11 = this._inputStart;
        this._inputStart = -1;
        int i12 = i9 + i10;
        char[] cArr2 = this._currentSegment;
        if (cArr2 == null || i12 > cArr2.length) {
            this._currentSegment = buf(i12);
        }
        if (i10 > 0) {
            System.arraycopy(cArr, i11, this._currentSegment, 0, i10);
        }
        this._segmentSize = 0;
        this._currentSize = i10;
    }

    public void append(char c9) {
        if (this._inputStart >= 0) {
            unshare(16);
        }
        this._resultString = null;
        this._resultArray = null;
        char[] cArr = this._currentSegment;
        if (this._currentSize >= cArr.length) {
            expand(1);
            cArr = this._currentSegment;
        }
        int i9 = this._currentSize;
        this._currentSize = i9 + 1;
        cArr[i9] = c9;
    }

    public char[] contentsAsArray() {
        char[] cArr = this._resultArray;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrResultArray = resultArray();
        this._resultArray = cArrResultArray;
        return cArrResultArray;
    }

    public BigDecimal contentsAsDecimal() {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this._resultArray;
        if (cArr3 != null) {
            return NumberInput.parseBigDecimal(cArr3);
        }
        int i9 = this._inputStart;
        if (i9 < 0 || (cArr2 = this._inputBuffer) == null) {
            return (this._segmentSize != 0 || (cArr = this._currentSegment) == null) ? NumberInput.parseBigDecimal(contentsAsArray()) : NumberInput.parseBigDecimal(cArr, 0, this._currentSize);
        }
        return NumberInput.parseBigDecimal(cArr2, i9, this._inputLen);
    }

    public double contentsAsDouble() {
        return NumberInput.parseDouble(contentsAsString());
    }

    public int contentsAsInt(boolean z9) {
        char[] cArr;
        int i9 = this._inputStart;
        if (i9 < 0 || (cArr = this._inputBuffer) == null) {
            return z9 ? -NumberInput.parseInt(this._currentSegment, 1, this._currentSize - 1) : NumberInput.parseInt(this._currentSegment, 0, this._currentSize);
        }
        return z9 ? -NumberInput.parseInt(cArr, i9 + 1, this._inputLen - 1) : NumberInput.parseInt(cArr, i9, this._inputLen);
    }

    public long contentsAsLong(boolean z9) {
        char[] cArr;
        int i9 = this._inputStart;
        if (i9 < 0 || (cArr = this._inputBuffer) == null) {
            return z9 ? -NumberInput.parseLong(this._currentSegment, 1, this._currentSize - 1) : NumberInput.parseLong(this._currentSegment, 0, this._currentSize);
        }
        return z9 ? -NumberInput.parseLong(cArr, i9 + 1, this._inputLen - 1) : NumberInput.parseLong(cArr, i9, this._inputLen);
    }

    public String contentsAsString() {
        if (this._resultString == null) {
            char[] cArr = this._resultArray;
            if (cArr != null) {
                this._resultString = new String(cArr);
            } else {
                int i9 = this._inputStart;
                if (i9 >= 0) {
                    int i10 = this._inputLen;
                    if (i10 < 1) {
                        this._resultString = "";
                        return "";
                    }
                    this._resultString = new String(this._inputBuffer, i9, i10);
                } else {
                    int i11 = this._segmentSize;
                    int i12 = this._currentSize;
                    if (i11 == 0) {
                        this._resultString = i12 != 0 ? new String(this._currentSegment, 0, i12) : "";
                    } else {
                        StringBuilder sb = new StringBuilder(i11 + i12);
                        ArrayList<char[]> arrayList = this._segments;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                char[] cArr2 = this._segments.get(i13);
                                sb.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb.append(this._currentSegment, 0, this._currentSize);
                        this._resultString = sb.toString();
                    }
                }
            }
        }
        return this._resultString;
    }

    public int contentsToWriter(Writer writer) throws IOException {
        int i9;
        char[] cArr = this._resultArray;
        if (cArr != null) {
            writer.write(cArr);
            return this._resultArray.length;
        }
        String str = this._resultString;
        if (str != null) {
            writer.write(str);
            return this._resultString.length();
        }
        int i10 = this._inputStart;
        if (i10 >= 0) {
            int i11 = this._inputLen;
            if (i11 > 0) {
                writer.write(this._inputBuffer, i10, i11);
            }
            return i11;
        }
        ArrayList<char[]> arrayList = this._segments;
        if (arrayList != null) {
            int size = arrayList.size();
            i9 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                char[] cArr2 = this._segments.get(i12);
                int length = cArr2.length;
                writer.write(cArr2, 0, length);
                i9 += length;
            }
        } else {
            i9 = 0;
        }
        int i13 = this._currentSize;
        if (i13 <= 0) {
            return i9;
        }
        writer.write(this._currentSegment, 0, i13);
        return i9 + i13;
    }

    public char[] emptyAndGetCurrentSegment() {
        this._inputStart = -1;
        this._currentSize = 0;
        this._inputLen = 0;
        this._inputBuffer = null;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            clearSegments();
        }
        char[] cArr = this._currentSegment;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrBuf = buf(0);
        this._currentSegment = cArrBuf;
        return cArrBuf;
    }

    public void ensureNotShared() {
        if (this._inputStart >= 0) {
            unshare(16);
        }
    }

    public char[] expandCurrentSegment() {
        char[] cArr = this._currentSegment;
        int length = cArr.length;
        int i9 = (length >> 1) + length;
        if (i9 > 65536) {
            i9 = (length >> 2) + length;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i9);
        this._currentSegment = cArrCopyOf;
        return cArrCopyOf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r1
  0x0027: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:6:0x0025, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    public char[] finishCurrentSegment() {
        if (this._segments == null) {
            this._segments = new ArrayList<>();
        }
        this._hasSegments = true;
        this._segments.add(this._currentSegment);
        int length = this._currentSegment.length;
        this._segmentSize += length;
        this._currentSize = 0;
        int i9 = length + (length >> 1);
        int i10 = 500;
        if (i9 < 500) {
            i9 = i10;
        } else {
            i10 = 65536;
            if (i9 > 65536) {
                i9 = i10;
            }
        }
        char[] carr = carr(i9);
        this._currentSegment = carr;
        return carr;
    }

    public char[] getBufferWithoutReset() {
        return this._currentSegment;
    }

    public char[] getCurrentSegment() {
        if (this._inputStart >= 0) {
            unshare(1);
        } else {
            char[] cArr = this._currentSegment;
            if (cArr == null) {
                this._currentSegment = buf(0);
            } else if (this._currentSize >= cArr.length) {
                expand(1);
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
        }
        char[] cArr = this._resultArray;
        if (cArr != null) {
            return cArr;
        }
        String str = this._resultString;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this._resultArray = charArray;
            return charArray;
        }
        if (this._hasSegments) {
            return contentsAsArray();
        }
        char[] cArr2 = this._currentSegment;
        return cArr2 == null ? NO_CHARS : cArr2;
    }

    public int getTextOffset() {
        int i9 = this._inputStart;
        if (i9 >= 0) {
            return i9;
        }
        return 0;
    }

    public boolean hasTextAsCharacters() {
        return this._inputStart >= 0 || this._resultArray != null || this._resultString == null;
    }

    public void releaseBuffers() {
        char[] cArr;
        this._inputStart = -1;
        this._currentSize = 0;
        this._inputLen = 0;
        this._inputBuffer = null;
        this._resultArray = null;
        if (this._hasSegments) {
            clearSegments();
        }
        BufferRecycler bufferRecycler = this._allocator;
        if (bufferRecycler == null || (cArr = this._currentSegment) == null) {
            return;
        }
        this._currentSegment = null;
        bufferRecycler.releaseCharBuffer(2, cArr);
    }

    public void resetWith(char c9) {
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            clearSegments();
        } else if (this._currentSegment == null) {
            this._currentSegment = buf(1);
        }
        this._currentSegment[0] = c9;
        this._segmentSize = 1;
        this._currentSize = 1;
    }

    public void resetWithCopy(char[] cArr, int i9, int i10) {
        this._inputBuffer = null;
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            clearSegments();
        } else if (this._currentSegment == null) {
            this._currentSegment = buf(i10);
        }
        this._segmentSize = 0;
        this._currentSize = 0;
        append(cArr, i9, i10);
    }

    public void resetWithEmpty() {
        this._inputStart = -1;
        this._currentSize = 0;
        this._inputLen = 0;
        this._inputBuffer = null;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            clearSegments();
        }
    }

    public void resetWithShared(char[] cArr, int i9, int i10) {
        this._resultString = null;
        this._resultArray = null;
        this._inputBuffer = cArr;
        this._inputStart = i9;
        this._inputLen = i10;
        if (this._hasSegments) {
            clearSegments();
        }
    }

    public void resetWithString(String str) {
        this._inputBuffer = null;
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = str;
        this._resultArray = null;
        if (this._hasSegments) {
            clearSegments();
        }
        this._currentSize = 0;
    }

    public String setCurrentAndReturn(int i9) {
        this._currentSize = i9;
        if (this._segmentSize > 0) {
            return contentsAsString();
        }
        String str = i9 == 0 ? "" : new String(this._currentSegment, 0, i9);
        this._resultString = str;
        return str;
    }

    public void setCurrentLength(int i9) {
        this._currentSize = i9;
    }

    public int size() {
        if (this._inputStart >= 0) {
            return this._inputLen;
        }
        char[] cArr = this._resultArray;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this._resultString;
        return str != null ? str.length() : this._segmentSize + this._currentSize;
    }

    public String toString() {
        return contentsAsString();
    }

    public TextBuffer(BufferRecycler bufferRecycler, char[] cArr) {
        this._allocator = bufferRecycler;
        this._currentSegment = cArr;
        this._currentSize = cArr.length;
        this._inputStart = -1;
    }

    public char[] expandCurrentSegment(int i9) {
        char[] cArr = this._currentSegment;
        if (cArr.length >= i9) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i9);
        this._currentSegment = cArrCopyOf;
        return cArrCopyOf;
    }

    public void append(char[] cArr, int i9, int i10) {
        if (this._inputStart >= 0) {
            unshare(i10);
        }
        this._resultString = null;
        this._resultArray = null;
        char[] cArr2 = this._currentSegment;
        int length = cArr2.length;
        int i11 = this._currentSize;
        int i12 = length - i11;
        if (i12 >= i10) {
            System.arraycopy(cArr, i9, cArr2, i11, i10);
            this._currentSize += i10;
            return;
        }
        if (i12 > 0) {
            System.arraycopy(cArr, i9, cArr2, i11, i12);
            i9 += i12;
            i10 -= i12;
        }
        do {
            expand(i10);
            int iMin = Math.min(this._currentSegment.length, i10);
            System.arraycopy(cArr, i9, this._currentSegment, 0, iMin);
            this._currentSize += iMin;
            i9 += iMin;
            i10 -= iMin;
        } while (i10 > 0);
    }

    public void resetWithCopy(String str, int i9, int i10) {
        this._inputBuffer = null;
        this._inputStart = -1;
        this._inputLen = 0;
        this._resultString = null;
        this._resultArray = null;
        if (this._hasSegments) {
            clearSegments();
        } else if (this._currentSegment == null) {
            this._currentSegment = buf(i10);
        }
        this._segmentSize = 0;
        this._currentSize = 0;
        append(str, i9, i10);
    }

    public void append(String str, int i9, int i10) {
        if (this._inputStart >= 0) {
            unshare(i10);
        }
        this._resultString = null;
        this._resultArray = null;
        char[] cArr = this._currentSegment;
        int length = cArr.length;
        int i11 = this._currentSize;
        int i12 = length - i11;
        if (i12 >= i10) {
            str.getChars(i9, i9 + i10, cArr, i11);
            this._currentSize += i10;
            return;
        }
        if (i12 > 0) {
            int i13 = i9 + i12;
            str.getChars(i9, i13, cArr, i11);
            i10 -= i12;
            i9 = i13;
        }
        while (true) {
            expand(i10);
            int iMin = Math.min(this._currentSegment.length, i10);
            int i14 = i9 + iMin;
            str.getChars(i9, i14, this._currentSegment, 0);
            this._currentSize += iMin;
            i10 -= iMin;
            if (i10 <= 0) {
                return;
            } else {
                i9 = i14;
            }
        }
    }
}
