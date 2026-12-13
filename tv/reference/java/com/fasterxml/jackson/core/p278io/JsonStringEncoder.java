package com.fasterxml.jackson.core.p278io;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class JsonStringEncoder {
    private static final int INITIAL_BYTE_BUFFER_SIZE = 200;
    private static final int INITIAL_CHAR_BUFFER_SIZE = 120;
    private static final int SURR1_FIRST = 55296;
    private static final int SURR1_LAST = 56319;
    private static final int SURR2_FIRST = 56320;
    private static final int SURR2_LAST = 57343;

    /* JADX INFO: renamed from: HC */
    private static final char[] f11531HC = CharTypes.copyHexChars();

    /* JADX INFO: renamed from: HB */
    private static final byte[] f11530HB = CharTypes.copyHexBytes();
    private static final JsonStringEncoder instance = new JsonStringEncoder();

    private int _appendByte(int i9, int i10, ByteArrayBuilder byteArrayBuilder, int i11) {
        byteArrayBuilder.setCurrentSegmentLength(i11);
        byteArrayBuilder.append(92);
        if (i10 < 0) {
            byteArrayBuilder.append(117);
            if (i9 > 255) {
                byte[] bArr = f11530HB;
                byteArrayBuilder.append(bArr[i9 >> 12]);
                byteArrayBuilder.append(bArr[(i9 >> 8) & 15]);
                i9 &= 255;
            } else {
                byteArrayBuilder.append(48);
                byteArrayBuilder.append(48);
            }
            byte[] bArr2 = f11530HB;
            byteArrayBuilder.append(bArr2[i9 >> 4]);
            byteArrayBuilder.append(bArr2[i9 & 15]);
        } else {
            byteArrayBuilder.append((byte) i10);
        }
        return byteArrayBuilder.getCurrentSegmentLength();
    }

    private int _appendNamed(int i9, char[] cArr) {
        cArr[1] = (char) i9;
        return 2;
    }

    private int _appendNumeric(int i9, char[] cArr) {
        cArr[1] = 'u';
        char[] cArr2 = f11531HC;
        cArr[4] = cArr2[i9 >> 4];
        cArr[5] = cArr2[i9 & 15];
        return 6;
    }

    private static int _convert(int i9, int i10) {
        if (i10 >= 56320 && i10 <= 57343) {
            return ((i9 - 55296) << 10) + 65536 + (i10 - 56320);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i9) + ", second 0x" + Integer.toHexString(i10) + "; illegal combination");
    }

    private static void _illegal(int i9) {
        throw new IllegalArgumentException(UTF8Writer.illegalSurrogateDesc(i9));
    }

    private char[] _qbuf() {
        return new char[]{CoreConstants.ESCAPE_CHAR, 0, '0', '0', 0, 0};
    }

    public static JsonStringEncoder getInstance() {
        return instance;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[SYNTHETIC] */
    public byte[] encodeAsUTF8(String str) {
        int i9;
        int i10;
        int length = str.length();
        int length2 = 200;
        byte[] bArrFinishCurrentSegment = new byte[200];
        ByteArrayBuilder byteArrayBuilderFromInitial = null;
        int i11 = 0;
        int i12 = 0;
        loop0: while (i11 < length) {
            int i13 = i11 + 1;
            char cCharAt = str.charAt(i11);
            while (cCharAt <= 127) {
                if (i12 >= length2) {
                    if (byteArrayBuilderFromInitial == null) {
                        byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i12);
                    }
                    byte[] bArrFinishCurrentSegment2 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i12 = 0;
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment2;
                    length2 = bArrFinishCurrentSegment2.length;
                }
                int i14 = i12 + 1;
                bArrFinishCurrentSegment[i12] = (byte) cCharAt;
                if (i13 >= length) {
                    i12 = i14;
                    break loop0;
                }
                char cCharAt2 = str.charAt(i13);
                i13++;
                cCharAt = cCharAt2;
                i12 = i14;
            }
            if (byteArrayBuilderFromInitial == null) {
                byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i12);
            }
            if (i12 >= length2) {
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                length2 = bArrFinishCurrentSegment.length;
                i12 = 0;
            }
            if (cCharAt < 2048) {
                i9 = i12 + 1;
                bArrFinishCurrentSegment[i12] = (byte) ((cCharAt >> 6) | 192);
            } else {
                if (cCharAt < 55296 || cCharAt > 57343) {
                    int i15 = i12 + 1;
                    bArrFinishCurrentSegment[i12] = (byte) ((cCharAt >> '\f') | 224);
                    if (i15 >= length2) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        length2 = bArrFinishCurrentSegment.length;
                        i15 = 0;
                    }
                    bArrFinishCurrentSegment[i15] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i9 = i15 + 1;
                } else {
                    if (cCharAt > 56319) {
                        _illegal(cCharAt);
                    }
                    if (i13 >= length) {
                        _illegal(cCharAt);
                    }
                    int i16 = i13 + 1;
                    int i_convert = _convert(cCharAt, str.charAt(i13));
                    if (i_convert > 1114111) {
                        _illegal(i_convert);
                    }
                    int i17 = i12 + 1;
                    bArrFinishCurrentSegment[i12] = (byte) ((i_convert >> 18) | 240);
                    if (i17 >= length2) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        length2 = bArrFinishCurrentSegment.length;
                        i17 = 0;
                    }
                    int i18 = i17 + 1;
                    bArrFinishCurrentSegment[i17] = (byte) (((i_convert >> 12) & 63) | 128);
                    if (i18 >= length2) {
                        byte[] bArrFinishCurrentSegment3 = byteArrayBuilderFromInitial.finishCurrentSegment();
                        i18 = 0;
                        bArrFinishCurrentSegment = bArrFinishCurrentSegment3;
                        length2 = bArrFinishCurrentSegment3.length;
                    }
                    int i19 = i18 + 1;
                    bArrFinishCurrentSegment[i18] = (byte) (((i_convert >> 6) & 63) | 128);
                    i10 = i_convert;
                    i11 = i16;
                    i9 = i19;
                }
                if (i9 >= length2) {
                    byte[] bArrFinishCurrentSegment4 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i9 = 0;
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment4;
                    length2 = bArrFinishCurrentSegment4.length;
                }
                bArrFinishCurrentSegment[i9] = (byte) ((i10 & 63) | 128);
                i12 = i9 + 1;
            }
            i10 = cCharAt;
            i11 = i13;
            if (i9 >= length2) {
                byte[] bArrFinishCurrentSegment5 = byteArrayBuilderFromInitial.finishCurrentSegment();
                i9 = 0;
                bArrFinishCurrentSegment = bArrFinishCurrentSegment5;
                length2 = bArrFinishCurrentSegment5.length;
            }
            bArrFinishCurrentSegment[i9] = (byte) ((i10 & 63) | 128);
            i12 = i9 + 1;
        }
        return byteArrayBuilderFromInitial == null ? Arrays.copyOfRange(bArrFinishCurrentSegment, 0, i12) : byteArrayBuilderFromInitial.completeAndCoalesce(i12);
    }

    public char[] quoteAsString(String str) {
        char[] cArrFinishCurrentSegment = new char[120];
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = str.length();
        TextBuffer textBufferFromInitial = null;
        int i9 = 0;
        int i10 = 0;
        char[] cArr_qbuf = null;
        loop0: while (i9 < length2) {
            while (true) {
                char cCharAt = str.charAt(i9);
                if (cCharAt >= length || iArr[cCharAt] == 0) {
                    if (i10 >= cArrFinishCurrentSegment.length) {
                        if (textBufferFromInitial == null) {
                            textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                        }
                        cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                        i10 = 0;
                    }
                    int i11 = i10 + 1;
                    cArrFinishCurrentSegment[i10] = cCharAt;
                    i9++;
                    if (i9 >= length2) {
                        i10 = i11;
                        break loop0;
                    }
                    i10 = i11;
                }
            }
            if (cArr_qbuf == null) {
                cArr_qbuf = _qbuf();
            }
            int i12 = i9 + 1;
            char cCharAt2 = str.charAt(i9);
            int i13 = iArr[cCharAt2];
            int i_appendNumeric = i13 < 0 ? _appendNumeric(cCharAt2, cArr_qbuf) : _appendNamed(i13, cArr_qbuf);
            int i14 = i10 + i_appendNumeric;
            if (i14 > cArrFinishCurrentSegment.length) {
                int length3 = cArrFinishCurrentSegment.length - i10;
                if (length3 > 0) {
                    System.arraycopy(cArr_qbuf, 0, cArrFinishCurrentSegment, i10, length3);
                }
                if (textBufferFromInitial == null) {
                    textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                }
                cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                int i15 = i_appendNumeric - length3;
                System.arraycopy(cArr_qbuf, length3, cArrFinishCurrentSegment, 0, i15);
                i10 = i15;
            } else {
                System.arraycopy(cArr_qbuf, 0, cArrFinishCurrentSegment, i10, i_appendNumeric);
                i10 = i14;
            }
            i9 = i12;
        }
        if (textBufferFromInitial == null) {
            return Arrays.copyOfRange(cArrFinishCurrentSegment, 0, i10);
        }
        textBufferFromInitial.setCurrentLength(i10);
        return textBufferFromInitial.contentsAsArray();
    }

    public byte[] quoteAsUTF8(String str) {
        int i9;
        int i10;
        int i11;
        int length = str.length();
        byte[] bArrFinishCurrentSegment = new byte[200];
        ByteArrayBuilder byteArrayBuilderFromInitial = null;
        int i12 = 0;
        int i_appendByte = 0;
        loop0: while (i12 < length) {
            int[] iArr = CharTypes.get7BitOutputEscapes();
            while (true) {
                char cCharAt = str.charAt(i12);
                if (cCharAt > 127 || iArr[cCharAt] != 0) {
                    break;
                }
                if (i_appendByte >= bArrFinishCurrentSegment.length) {
                    if (byteArrayBuilderFromInitial == null) {
                        byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i_appendByte);
                    }
                    bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i_appendByte = 0;
                }
                int i13 = i_appendByte + 1;
                bArrFinishCurrentSegment[i_appendByte] = (byte) cCharAt;
                i12++;
                if (i12 >= length) {
                    i_appendByte = i13;
                    break loop0;
                }
                i_appendByte = i13;
            }
            if (byteArrayBuilderFromInitial == null) {
                byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i_appendByte);
            }
            if (i_appendByte >= bArrFinishCurrentSegment.length) {
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                i_appendByte = 0;
            }
            int i14 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 <= 127) {
                i_appendByte = _appendByte(cCharAt2, iArr[cCharAt2], byteArrayBuilderFromInitial, i_appendByte);
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.getCurrentSegment();
            } else {
                if (cCharAt2 <= 2047) {
                    i11 = i_appendByte + 1;
                    bArrFinishCurrentSegment[i_appendByte] = (byte) ((cCharAt2 >> 6) | 192);
                    i10 = (cCharAt2 & '?') | 128;
                } else {
                    if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                        int i15 = i_appendByte + 1;
                        bArrFinishCurrentSegment[i_appendByte] = (byte) ((cCharAt2 >> '\f') | 224);
                        if (i15 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i15 = 0;
                        }
                        bArrFinishCurrentSegment[i15] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                        i9 = i15 + 1;
                        i10 = (cCharAt2 & '?') | 128;
                    } else {
                        if (cCharAt2 > 56319) {
                            _illegal(cCharAt2);
                        }
                        if (i14 >= length) {
                            _illegal(cCharAt2);
                        }
                        int i16 = i12 + 2;
                        int i_convert = _convert(cCharAt2, str.charAt(i14));
                        if (i_convert > 1114111) {
                            _illegal(i_convert);
                        }
                        int i17 = i_appendByte + 1;
                        bArrFinishCurrentSegment[i_appendByte] = (byte) ((i_convert >> 18) | 240);
                        if (i17 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i17 = 0;
                        }
                        int i18 = i17 + 1;
                        bArrFinishCurrentSegment[i17] = (byte) (((i_convert >> 12) & 63) | 128);
                        if (i18 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i18 = 0;
                        }
                        int i19 = i18 + 1;
                        bArrFinishCurrentSegment[i18] = (byte) (((i_convert >> 6) & 63) | 128);
                        i10 = (i_convert & 63) | 128;
                        i9 = i19;
                        i14 = i16;
                    }
                    i11 = i9;
                }
                if (i11 >= bArrFinishCurrentSegment.length) {
                    bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i11 = 0;
                }
                bArrFinishCurrentSegment[i11] = (byte) i10;
                i_appendByte = i11 + 1;
            }
            i12 = i14;
        }
        return byteArrayBuilderFromInitial == null ? Arrays.copyOfRange(bArrFinishCurrentSegment, 0, i_appendByte) : byteArrayBuilderFromInitial.completeAndCoalesce(i_appendByte);
    }

    public char[] quoteAsString(CharSequence charSequence) {
        int i_appendNamed;
        if (charSequence instanceof String) {
            return quoteAsString((String) charSequence);
        }
        char[] cArrFinishCurrentSegment = new char[120];
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = charSequence.length();
        TextBuffer textBufferFromInitial = null;
        char[] cArr_qbuf = null;
        int i9 = 0;
        int i10 = 0;
        loop0: while (i9 < length2) {
            while (true) {
                char cCharAt = charSequence.charAt(i9);
                if (cCharAt >= length || iArr[cCharAt] == 0) {
                    if (i10 >= cArrFinishCurrentSegment.length) {
                        if (textBufferFromInitial == null) {
                            textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                        }
                        cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                        i10 = 0;
                    }
                    int i11 = i10 + 1;
                    cArrFinishCurrentSegment[i10] = cCharAt;
                    i9++;
                    if (i9 >= length2) {
                        i10 = i11;
                        break loop0;
                    }
                    i10 = i11;
                }
            }
            if (cArr_qbuf == null) {
                cArr_qbuf = _qbuf();
            }
            int i12 = i9 + 1;
            char cCharAt2 = charSequence.charAt(i9);
            int i13 = iArr[cCharAt2];
            if (i13 < 0) {
                i_appendNamed = _appendNumeric(cCharAt2, cArr_qbuf);
            } else {
                i_appendNamed = _appendNamed(i13, cArr_qbuf);
            }
            int i14 = i10 + i_appendNamed;
            if (i14 > cArrFinishCurrentSegment.length) {
                int length3 = cArrFinishCurrentSegment.length - i10;
                if (length3 > 0) {
                    System.arraycopy(cArr_qbuf, 0, cArrFinishCurrentSegment, i10, length3);
                }
                if (textBufferFromInitial == null) {
                    textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                }
                cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                int i15 = i_appendNamed - length3;
                System.arraycopy(cArr_qbuf, length3, cArrFinishCurrentSegment, 0, i15);
                i10 = i15;
            } else {
                System.arraycopy(cArr_qbuf, 0, cArrFinishCurrentSegment, i10, i_appendNamed);
                i10 = i14;
            }
            i9 = i12;
        }
        if (textBufferFromInitial == null) {
            return Arrays.copyOfRange(cArrFinishCurrentSegment, 0, i10);
        }
        textBufferFromInitial.setCurrentLength(i10);
        return textBufferFromInitial.contentsAsArray();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[SYNTHETIC] */
    public byte[] encodeAsUTF8(CharSequence charSequence) {
        int i9;
        int i10;
        int length = charSequence.length();
        int length2 = 200;
        byte[] bArrFinishCurrentSegment = new byte[200];
        ByteArrayBuilder byteArrayBuilderFromInitial = null;
        int i11 = 0;
        int i12 = 0;
        loop0: while (i11 < length) {
            int i13 = i11 + 1;
            char cCharAt = charSequence.charAt(i11);
            while (cCharAt <= 127) {
                if (i12 >= length2) {
                    if (byteArrayBuilderFromInitial == null) {
                        byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i12);
                    }
                    byte[] bArrFinishCurrentSegment2 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i12 = 0;
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment2;
                    length2 = bArrFinishCurrentSegment2.length;
                }
                int i14 = i12 + 1;
                bArrFinishCurrentSegment[i12] = (byte) cCharAt;
                if (i13 >= length) {
                    i12 = i14;
                    break loop0;
                }
                char cCharAt2 = charSequence.charAt(i13);
                i13++;
                cCharAt = cCharAt2;
                i12 = i14;
            }
            if (byteArrayBuilderFromInitial == null) {
                byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i12);
            }
            if (i12 >= length2) {
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                length2 = bArrFinishCurrentSegment.length;
                i12 = 0;
            }
            if (cCharAt < 2048) {
                i9 = i12 + 1;
                bArrFinishCurrentSegment[i12] = (byte) ((cCharAt >> 6) | 192);
            } else {
                if (cCharAt >= 55296 && cCharAt <= 57343) {
                    if (cCharAt > 56319) {
                        _illegal(cCharAt);
                    }
                    if (i13 >= length) {
                        _illegal(cCharAt);
                    }
                    int i15 = i13 + 1;
                    int i_convert = _convert(cCharAt, charSequence.charAt(i13));
                    if (i_convert > 1114111) {
                        _illegal(i_convert);
                    }
                    int i16 = i12 + 1;
                    bArrFinishCurrentSegment[i12] = (byte) ((i_convert >> 18) | 240);
                    if (i16 >= length2) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        length2 = bArrFinishCurrentSegment.length;
                        i16 = 0;
                    }
                    int i17 = i16 + 1;
                    bArrFinishCurrentSegment[i16] = (byte) (((i_convert >> 12) & 63) | 128);
                    if (i17 >= length2) {
                        byte[] bArrFinishCurrentSegment3 = byteArrayBuilderFromInitial.finishCurrentSegment();
                        i17 = 0;
                        bArrFinishCurrentSegment = bArrFinishCurrentSegment3;
                        length2 = bArrFinishCurrentSegment3.length;
                    }
                    int i18 = i17 + 1;
                    bArrFinishCurrentSegment[i17] = (byte) (((i_convert >> 6) & 63) | 128);
                    i10 = i_convert;
                    i11 = i15;
                    i9 = i18;
                } else {
                    int i19 = i12 + 1;
                    bArrFinishCurrentSegment[i12] = (byte) ((cCharAt >> '\f') | 224);
                    if (i19 >= length2) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        length2 = bArrFinishCurrentSegment.length;
                        i19 = 0;
                    }
                    bArrFinishCurrentSegment[i19] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i9 = i19 + 1;
                }
                if (i9 >= length2) {
                    byte[] bArrFinishCurrentSegment4 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i9 = 0;
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment4;
                    length2 = bArrFinishCurrentSegment4.length;
                }
                bArrFinishCurrentSegment[i9] = (byte) ((i10 & 63) | 128);
                i12 = i9 + 1;
            }
            i10 = cCharAt;
            i11 = i13;
            if (i9 >= length2) {
                byte[] bArrFinishCurrentSegment5 = byteArrayBuilderFromInitial.finishCurrentSegment();
                i9 = 0;
                bArrFinishCurrentSegment = bArrFinishCurrentSegment5;
                length2 = bArrFinishCurrentSegment5.length;
            }
            bArrFinishCurrentSegment[i9] = (byte) ((i10 & 63) | 128);
            i12 = i9 + 1;
        }
        if (byteArrayBuilderFromInitial == null) {
            return Arrays.copyOfRange(bArrFinishCurrentSegment, 0, i12);
        }
        return byteArrayBuilderFromInitial.completeAndCoalesce(i12);
    }

    public void quoteAsString(CharSequence charSequence, StringBuilder sb) {
        int i_appendNamed;
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = charSequence.length();
        char[] cArr_qbuf = null;
        int i9 = 0;
        while (i9 < length2) {
            do {
                char cCharAt = charSequence.charAt(i9);
                if (cCharAt < length && iArr[cCharAt] != 0) {
                    if (cArr_qbuf == null) {
                        cArr_qbuf = _qbuf();
                    }
                    int i10 = i9 + 1;
                    char cCharAt2 = charSequence.charAt(i9);
                    int i11 = iArr[cCharAt2];
                    if (i11 < 0) {
                        i_appendNamed = _appendNumeric(cCharAt2, cArr_qbuf);
                    } else {
                        i_appendNamed = _appendNamed(i11, cArr_qbuf);
                    }
                    sb.append(cArr_qbuf, 0, i_appendNamed);
                    i9 = i10;
                } else {
                    sb.append(cCharAt);
                    i9++;
                }
            } while (i9 < length2);
            return;
        }
    }
}
