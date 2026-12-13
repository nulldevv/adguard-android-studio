package com.google.crypto.tink.shaded.protobuf;

import com.fasterxml.jackson.core.base.GeneratorBase;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0, reason: use source file name */
/* JADX INFO: compiled from: Utf8.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Utf83 {

    /* JADX INFO: renamed from: a */
    public static final b f26332a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$a */
    /* JADX INFO: compiled from: Utf8.java */
    public static class a {
        /* JADX INFO: renamed from: h */
        public static void m25814h(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws InvalidProtocolBufferException {
            if (m25819m(b11) || (((b10 << 28) + (b11 + 112)) >> 30) != 0 || m25819m(b12) || m25819m(b13)) {
                throw InvalidProtocolBufferException.m24971d();
            }
            int iM25824r = ((b10 & 7) << 18) | (m25824r(b11) << 12) | (m25824r(b12) << 6) | m25824r(b13);
            cArr[i10] = m25818l(iM25824r);
            cArr[i10 + 1] = m25823q(iM25824r);
        }

        /* JADX INFO: renamed from: i */
        public static void m25815i(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        /* JADX INFO: renamed from: j */
        public static void m25816j(byte b10, byte b11, byte b12, char[] cArr, int i10) throws InvalidProtocolBufferException {
            if (m25819m(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || m25819m(b12)))) {
                throw InvalidProtocolBufferException.m24971d();
            }
            cArr[i10] = (char) (((b10 & 15) << 12) | (m25824r(b11) << 6) | m25824r(b12));
        }

        /* JADX INFO: renamed from: k */
        public static void m25817k(byte b10, byte b11, char[] cArr, int i10) throws InvalidProtocolBufferException {
            if (b10 < -62 || m25819m(b11)) {
                throw InvalidProtocolBufferException.m24971d();
            }
            cArr[i10] = (char) (((b10 & 31) << 6) | m25824r(b11));
        }

        /* JADX INFO: renamed from: l */
        public static char m25818l(int i10) {
            return (char) ((i10 >>> 10) + 55232);
        }

        /* JADX INFO: renamed from: m */
        public static boolean m25819m(byte b10) {
            return b10 > -65;
        }

        /* JADX INFO: renamed from: n */
        public static boolean m25820n(byte b10) {
            return b10 >= 0;
        }

        /* JADX INFO: renamed from: o */
        public static boolean m25821o(byte b10) {
            return b10 < -16;
        }

        /* JADX INFO: renamed from: p */
        public static boolean m25822p(byte b10) {
            return b10 < -32;
        }

        /* JADX INFO: renamed from: q */
        public static char m25823q(int i10) {
            return (char) ((i10 & 1023) + GeneratorBase.SURR2_FIRST);
        }

        /* JADX INFO: renamed from: r */
        public static int m25824r(byte b10) {
            return b10 & 63;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$b */
    /* JADX INFO: compiled from: Utf8.java */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract String mo25825a(byte[] bArr, int i10, int i11);

        /* JADX INFO: renamed from: b */
        public abstract int mo25826b(CharSequence charSequence, byte[] bArr, int i10, int i11);

        /* JADX INFO: renamed from: c */
        public final boolean m25827c(byte[] bArr, int i10, int i11) {
            return mo25828d(0, bArr, i10, i11) == 0;
        }

        /* JADX INFO: renamed from: d */
        public abstract int mo25828d(int i10, byte[] bArr, int i11, int i12);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$c */
    /* JADX INFO: compiled from: Utf8.java */
    public static final class c extends b {
        /* JADX INFO: renamed from: e */
        public static int m25829e(byte[] bArr, int i10, int i11) {
            while (i10 < i11 && bArr[i10] >= 0) {
                i10++;
            }
            if (i10 >= i11) {
                return 0;
            }
            return m25830f(bArr, i10, i11);
        }

        /* JADX INFO: renamed from: f */
        public static int m25830f(byte[] bArr, int i10, int i11) {
            while (i10 < i11) {
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 < 0) {
                    if (b10 < -32) {
                        if (i12 >= i11) {
                            return b10;
                        }
                        if (b10 >= -62) {
                            i10 += 2;
                            if (bArr[i12] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b10 >= -16) {
                        if (i12 >= i11 - 2) {
                            return Utf83.m25804l(bArr, i12, i11);
                        }
                        int i13 = i10 + 2;
                        byte b11 = bArr[i12];
                        if (b11 <= -65 && (((b10 << 28) + (b11 + 112)) >> 30) == 0) {
                            int i14 = i10 + 3;
                            if (bArr[i13] <= -65) {
                                i10 += 4;
                                if (bArr[i14] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i12 >= i11 - 1) {
                        return Utf83.m25804l(bArr, i12, i11);
                    }
                    int i15 = i10 + 2;
                    byte b12 = bArr[i12];
                    if (b12 <= -65 && ((b10 != -32 || b12 >= -96) && (b10 != -19 || b12 < -96))) {
                        i10 += 3;
                        if (bArr[i15] > -65) {
                        }
                    }
                    return -1;
                }
                i10 = i12;
            }
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf83.b
        /* JADX INFO: renamed from: a */
        public String mo25825a(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = bArr[i10];
                if (!a.m25820n(b10)) {
                    break;
                }
                i10++;
                a.m25815i(b10, cArr, i13);
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte b11 = bArr[i10];
                if (a.m25820n(b11)) {
                    int i16 = i14 + 1;
                    a.m25815i(b11, cArr, i14);
                    while (i15 < i12) {
                        byte b12 = bArr[i15];
                        if (!a.m25820n(b12)) {
                            break;
                        }
                        i15++;
                        a.m25815i(b12, cArr, i16);
                        i16++;
                    }
                    i14 = i16;
                    i10 = i15;
                } else if (a.m25822p(b11)) {
                    if (i15 >= i12) {
                        throw InvalidProtocolBufferException.m24971d();
                    }
                    i10 += 2;
                    a.m25817k(b11, bArr[i15], cArr, i14);
                    i14++;
                } else if (a.m25821o(b11)) {
                    if (i15 >= i12 - 1) {
                        throw InvalidProtocolBufferException.m24971d();
                    }
                    int i17 = i10 + 2;
                    i10 += 3;
                    a.m25816j(b11, bArr[i15], bArr[i17], cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw InvalidProtocolBufferException.m24971d();
                    }
                    byte b13 = bArr[i15];
                    int i18 = i10 + 3;
                    byte b14 = bArr[i10 + 2];
                    i10 += 4;
                    a.m25814h(b11, b13, b14, bArr[i18], cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf83.b
        /* JADX INFO: renamed from: b */
        public int mo25826b(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            int i12;
            int i13;
            char cCharAt;
            int length = charSequence.length();
            int i14 = i11 + i10;
            int i15 = 0;
            while (i15 < length && (i13 = i15 + i10) < i14 && (cCharAt = charSequence.charAt(i15)) < 128) {
                bArr[i13] = (byte) cCharAt;
                i15++;
            }
            if (i15 == length) {
                return i10 + length;
            }
            int i16 = i10 + i15;
            while (i15 < length) {
                char cCharAt2 = charSequence.charAt(i15);
                if (cCharAt2 < 128 && i16 < i14) {
                    bArr[i16] = (byte) cCharAt2;
                    i16++;
                } else if (cCharAt2 < 2048 && i16 <= i14 - 2) {
                    int i17 = i16 + 1;
                    bArr[i16] = (byte) ((cCharAt2 >>> 6) | 960);
                    i16 += 2;
                    bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i16 > i14 - 3) {
                        if (i16 > i14 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i15 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i12)))) {
                                throw new d(i15, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i16);
                        }
                        int i18 = i15 + 1;
                        if (i18 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i18);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i19 = i16 + 3;
                                bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i16 += 4;
                                bArr[i19] = (byte) ((codePoint & 63) | 128);
                                i15 = i18;
                            } else {
                                i15 = i18;
                            }
                        }
                        throw new d(i15 - 1, length);
                    }
                    bArr[i16] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i20 = i16 + 2;
                    bArr[i16 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i16 += 3;
                    bArr[i20] = (byte) ((cCharAt2 & '?') | 128);
                }
                i15++;
            }
            return i16;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Utf83.b
        /* JADX INFO: renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo25828d(int r7, byte[] r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L86
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1c
                r7 = -62
                if (r0 < r7) goto L1b
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
                goto L1b
            L18:
                r9 = r7
                goto L86
            L1b:
                return r2
            L1c:
                r4 = -16
                if (r0 >= r4) goto L49
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L34
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r7 < r10) goto L31
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf83.m25793a(r0, r9)
                return r7
            L31:
                r5 = r9
                r9 = r7
                r7 = r5
            L34:
                if (r7 > r3) goto L48
                r4 = -96
                if (r0 != r1) goto L3c
                if (r7 < r4) goto L48
            L3c:
                r1 = -19
                if (r0 != r1) goto L42
                if (r7 >= r4) goto L48
            L42:
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
            L48:
                return r2
            L49:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L5c
                int r7 = r9 + 1
                r1 = r8[r9]
                if (r7 < r10) goto L5a
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf83.m25793a(r0, r1)
                return r7
            L5a:
                r9 = 0
                goto L62
            L5c:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L62:
                if (r9 != 0) goto L72
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r9 < r10) goto L6f
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf83.m25794b(r0, r1, r7)
                return r7
            L6f:
                r5 = r9
                r9 = r7
                r7 = r5
            L72:
                if (r1 > r3) goto L85
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r0 = r0 + r1
                int r0 = r0 >> 30
                if (r0 != 0) goto L85
                if (r9 > r3) goto L85
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r7 <= r3) goto L86
            L85:
                return r2
            L86:
                int r7 = m25829e(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf83.c.mo25828d(int, byte[], int, int):int");
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$d */
    /* JADX INFO: compiled from: Utf8.java */
    public static class d extends IllegalArgumentException {
        public d(int i10, int i11) {
            super("Unpaired surrogate at index " + i10 + " of " + i11);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$e */
    /* JADX INFO: compiled from: Utf8.java */
    public static final class e extends b {
        /* JADX INFO: renamed from: e */
        public static boolean m25831e() {
            return UnsafeUtil.m25731E() && UnsafeUtil.m25732F();
        }

        /* JADX INFO: renamed from: f */
        public static int m25832f(byte[] bArr, long j10, int i10) {
            int iM25833g = m25833g(bArr, j10, i10);
            int i11 = i10 - iM25833g;
            long j11 = j10 + ((long) iM25833g);
            while (true) {
                byte bM25767u = 0;
                while (i11 > 0) {
                    long j12 = j11 + 1;
                    bM25767u = UnsafeUtil.m25767u(bArr, j11);
                    if (bM25767u < 0) {
                        j11 = j12;
                        break;
                    }
                    i11--;
                    j11 = j12;
                }
                if (i11 == 0) {
                    return 0;
                }
                int i12 = i11 - 1;
                if (bM25767u < -32) {
                    if (i12 == 0) {
                        return bM25767u;
                    }
                    i11 -= 2;
                    if (bM25767u >= -62) {
                        long j13 = 1 + j11;
                        if (UnsafeUtil.m25767u(bArr, j11) <= -65) {
                            j11 = j13;
                        }
                    }
                    return -1;
                }
                if (bM25767u >= -16) {
                    if (i12 < 3) {
                        return m25834h(bArr, bM25767u, j11, i12);
                    }
                    i11 -= 4;
                    long j14 = 1 + j11;
                    byte bM25767u2 = UnsafeUtil.m25767u(bArr, j11);
                    if (bM25767u2 <= -65 && (((bM25767u << 28) + (bM25767u2 + 112)) >> 30) == 0) {
                        long j15 = 2 + j11;
                        if (UnsafeUtil.m25767u(bArr, j14) <= -65) {
                            j11 += 3;
                            if (UnsafeUtil.m25767u(bArr, j15) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i12 < 2) {
                    return m25834h(bArr, bM25767u, j11, i12);
                }
                i11 -= 3;
                long j16 = 1 + j11;
                byte bM25767u3 = UnsafeUtil.m25767u(bArr, j11);
                if (bM25767u3 <= -65 && ((bM25767u != -32 || bM25767u3 >= -96) && (bM25767u != -19 || bM25767u3 < -96))) {
                    j11 += 2;
                    if (UnsafeUtil.m25767u(bArr, j16) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: g */
        public static int m25833g(byte[] bArr, long j10, int i10) {
            int i11 = 0;
            if (i10 < 16) {
                return 0;
            }
            int i12 = 8 - (((int) j10) & 7);
            while (i11 < i12) {
                long j11 = 1 + j10;
                if (UnsafeUtil.m25767u(bArr, j10) < 0) {
                    return i11;
                }
                i11++;
                j10 = j11;
            }
            while (true) {
                int i13 = i11 + 8;
                if (i13 > i10 || (UnsafeUtil.m25727A(bArr, UnsafeUtil.f26315h + j10) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j10 += 8;
                i11 = i13;
            }
            while (i11 < i10) {
                long j12 = j10 + 1;
                if (UnsafeUtil.m25767u(bArr, j10) < 0) {
                    return i11;
                }
                i11++;
                j10 = j12;
            }
            return i10;
        }

        /* JADX INFO: renamed from: h */
        public static int m25834h(byte[] bArr, int i10, long j10, int i11) {
            if (i11 == 0) {
                return Utf83.m25801i(i10);
            }
            if (i11 == 1) {
                return Utf83.m25802j(i10, UnsafeUtil.m25767u(bArr, j10));
            }
            if (i11 == 2) {
                return Utf83.m25803k(i10, UnsafeUtil.m25767u(bArr, j10), UnsafeUtil.m25767u(bArr, j10 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf83.b
        /* JADX INFO: renamed from: a */
        public String mo25825a(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            Charset charset = Internal2.f26122b;
            String str = new String(bArr, i10, i11, charset);
            if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i10, i11 + i10))) {
                throw InvalidProtocolBufferException.m24971d();
            }
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf83.b
        /* JADX INFO: renamed from: b */
        public int mo25826b(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            long j10;
            String str;
            String str2;
            int i12;
            long j11;
            char cCharAt;
            long j12 = i10;
            long j13 = ((long) i11) + j12;
            int length = charSequence.length();
            String str3 = " at index ";
            String str4 = "Failed writing ";
            if (length > i11 || bArr.length - i11 < i10) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i10 + i11));
            }
            int i13 = 0;
            while (true) {
                j10 = 1;
                if (i13 >= length || (cCharAt = charSequence.charAt(i13)) >= 128) {
                    break;
                }
                UnsafeUtil.m25737K(bArr, j12, (byte) cCharAt);
                i13++;
                j12 = 1 + j12;
            }
            if (i13 == length) {
                return (int) j12;
            }
            while (i13 < length) {
                char cCharAt2 = charSequence.charAt(i13);
                if (cCharAt2 >= 128 || j12 >= j13) {
                    if (cCharAt2 >= 2048 || j12 > j13 - 2) {
                        str = str3;
                        str2 = str4;
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j12 > j13 - 3) {
                            if (j12 > j13 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i13 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i12)))) {
                                    throw new d(i13, length);
                                }
                                throw new ArrayIndexOutOfBoundsException(str2 + cCharAt2 + str + j12);
                            }
                            int i14 = i13 + 1;
                            if (i14 != length) {
                                char cCharAt3 = charSequence.charAt(i14);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    j11 = 1;
                                    UnsafeUtil.m25737K(bArr, j12, (byte) ((codePoint >>> 18) | 240));
                                    UnsafeUtil.m25737K(bArr, j12 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j14 = j12 + 3;
                                    UnsafeUtil.m25737K(bArr, j12 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j12 += 4;
                                    UnsafeUtil.m25737K(bArr, j14, (byte) ((codePoint & 63) | 128));
                                    i13 = i14;
                                } else {
                                    i13 = i14;
                                }
                            }
                            throw new d(i13 - 1, length);
                        }
                        UnsafeUtil.m25737K(bArr, j12, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j15 = j12 + 2;
                        UnsafeUtil.m25737K(bArr, j12 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        j12 += 3;
                        UnsafeUtil.m25737K(bArr, j15, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        str = str3;
                        str2 = str4;
                        long j16 = j12 + j10;
                        UnsafeUtil.m25737K(bArr, j12, (byte) ((cCharAt2 >>> 6) | 960));
                        j12 += 2;
                        UnsafeUtil.m25737K(bArr, j16, (byte) ((cCharAt2 & '?') | 128));
                    }
                    j11 = 1;
                } else {
                    UnsafeUtil.m25737K(bArr, j12, (byte) cCharAt2);
                    str2 = str4;
                    j11 = j10;
                    j12 += j10;
                    str = str3;
                }
                i13++;
                str3 = str;
                str4 = str2;
                j10 = j11;
                j13 = j13;
            }
            return (int) j12;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m25767u(r12, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m25767u(r12, r0) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Utf83.b
        /* JADX INFO: renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo25828d(int r11, byte[] r12, int r13, int r14) {
            /*
                r10 = this;
                r0 = r13 | r14
                int r1 = r12.length
                int r1 = r1 - r14
                r0 = r0 | r1
                if (r0 < 0) goto La8
                long r0 = (long) r13
                long r13 = (long) r14
                if (r11 == 0) goto La1
                int r2 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
                if (r2 < 0) goto L10
                return r11
            L10:
                byte r2 = (byte) r11
                r3 = -32
                r4 = -1
                r5 = -65
                r6 = 1
                if (r2 >= r3) goto L2a
                r11 = -62
                if (r2 < r11) goto L29
                long r6 = r6 + r0
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m25767u(r12, r0)
                if (r11 <= r5) goto L26
                goto L29
            L26:
                r0 = r6
                goto La1
            L29:
                return r4
            L2a:
                r8 = -16
                if (r2 >= r8) goto L5e
                int r11 = r11 >> 8
                int r11 = ~r11
                byte r11 = (byte) r11
                if (r11 != 0) goto L44
                long r8 = r0 + r6
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m25767u(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L43
                int r11 = com.google.crypto.tink.shaded.protobuf.Utf83.m25793a(r2, r11)
                return r11
            L43:
                r0 = r8
            L44:
                if (r11 > r5) goto L5d
                r8 = -96
                if (r2 != r3) goto L4c
                if (r11 < r8) goto L5d
            L4c:
                r3 = -19
                if (r2 != r3) goto L52
                if (r11 >= r8) goto L5d
            L52:
                long r2 = r0 + r6
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m25767u(r12, r0)
                if (r11 <= r5) goto L5b
                goto L5d
            L5b:
                r0 = r2
                goto La1
            L5d:
                return r4
            L5e:
                int r3 = r11 >> 8
                int r3 = ~r3
                byte r3 = (byte) r3
                if (r3 != 0) goto L76
                long r8 = r0 + r6
                byte r3 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m25767u(r12, r0)
                int r11 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r11 < 0) goto L73
                int r11 = com.google.crypto.tink.shaded.protobuf.Utf83.m25793a(r2, r3)
                return r11
            L73:
                r11 = 0
                r0 = r8
                goto L79
            L76:
                int r11 = r11 >> 16
                byte r11 = (byte) r11
            L79:
                if (r11 != 0) goto L8b
                long r8 = r0 + r6
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m25767u(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L8a
                int r11 = com.google.crypto.tink.shaded.protobuf.Utf83.m25794b(r2, r3, r11)
                return r11
            L8a:
                r0 = r8
            L8b:
                if (r3 > r5) goto La0
                int r2 = r2 << 28
                int r3 = r3 + 112
                int r2 = r2 + r3
                int r2 = r2 >> 30
                if (r2 != 0) goto La0
                if (r11 > r5) goto La0
                long r2 = r0 + r6
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m25767u(r12, r0)
                if (r11 <= r5) goto L5b
            La0:
                return r4
            La1:
                long r13 = r13 - r0
                int r11 = (int) r13
                int r11 = m25832f(r12, r0, r11)
                return r11
            La8:
                java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
                int r12 = r12.length
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
                java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
                java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r14}
                java.lang.String r13 = "Array length=%d, index=%d, limit=%d"
                java.lang.String r12 = java.lang.String.format(r13, r12)
                r11.<init>(r12)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf83.e.mo25828d(int, byte[], int, int):int");
        }
    }

    static {
        f26332a = (!e.m25831e() || Android.m25185c()) ? new c() : new e();
    }

    /* JADX INFO: renamed from: e */
    public static String m25797e(byte[] bArr, int i10, int i11) {
        return f26332a.mo25825a(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public static int m25798f(CharSequence charSequence, byte[] bArr, int i10, int i11) {
        return f26332a.mo25826b(charSequence, bArr, i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public static int m25799g(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length && charSequence.charAt(i10) < 128) {
            i10++;
        }
        int iM25800h = length;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt >= 2048) {
                iM25800h += m25800h(charSequence, i10);
                break;
            }
            iM25800h += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (iM25800h >= length) {
            return iM25800h;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM25800h) + 4294967296L));
    }

    /* JADX INFO: renamed from: h */
    public static int m25800h(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt < 2048) {
                i11 += (127 - cCharAt) >>> 31;
            } else {
                i11 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i10) < 65536) {
                        throw new d(i10, length);
                    }
                    i10++;
                }
            }
            i10++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: i */
    public static int m25801i(int i10) {
        if (i10 > -12) {
            return -1;
        }
        return i10;
    }

    /* JADX INFO: renamed from: j */
    public static int m25802j(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    /* JADX INFO: renamed from: k */
    public static int m25803k(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }

    /* JADX INFO: renamed from: l */
    public static int m25804l(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            return m25801i(b10);
        }
        if (i12 == 1) {
            return m25802j(b10, bArr[i10]);
        }
        if (i12 == 2) {
            return m25803k(b10, bArr[i10], bArr[i10 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m25805m(byte[] bArr) {
        return f26332a.m25827c(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m25806n(byte[] bArr, int i10, int i11) {
        return f26332a.m25827c(bArr, i10, i11);
    }
}
