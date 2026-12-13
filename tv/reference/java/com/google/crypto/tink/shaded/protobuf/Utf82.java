package com.google.crypto.tink.shaded.protobuf;

import com.fasterxml.jackson.core.base.GeneratorBase;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0, reason: use source file name */
/* JADX INFO: compiled from: Utf8.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Utf82 {

    /* JADX INFO: renamed from: a */
    public static final b f11945a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$a */
    /* JADX INFO: compiled from: Utf8.java */
    public static class a {
        /* JADX INFO: renamed from: h */
        public static void m13835h(byte b9, byte b10, byte b11, byte b12, char[] cArr, int i9) throws InvalidProtocolBufferException {
            if (m13840m(b10) || (((b9 << 28) + (b10 + 112)) >> 30) != 0 || m13840m(b11) || m13840m(b12)) {
                throw InvalidProtocolBufferException.m12992d();
            }
            int iM13845r = ((b9 & 7) << 18) | (m13845r(b10) << 12) | (m13845r(b11) << 6) | m13845r(b12);
            cArr[i9] = m13839l(iM13845r);
            cArr[i9 + 1] = m13844q(iM13845r);
        }

        /* JADX INFO: renamed from: i */
        public static void m13836i(byte b9, char[] cArr, int i9) {
            cArr[i9] = (char) b9;
        }

        /* JADX INFO: renamed from: j */
        public static void m13837j(byte b9, byte b10, byte b11, char[] cArr, int i9) throws InvalidProtocolBufferException {
            if (m13840m(b10) || ((b9 == -32 && b10 < -96) || ((b9 == -19 && b10 >= -96) || m13840m(b11)))) {
                throw InvalidProtocolBufferException.m12992d();
            }
            cArr[i9] = (char) (((b9 & 15) << 12) | (m13845r(b10) << 6) | m13845r(b11));
        }

        /* JADX INFO: renamed from: k */
        public static void m13838k(byte b9, byte b10, char[] cArr, int i9) throws InvalidProtocolBufferException {
            if (b9 < -62 || m13840m(b10)) {
                throw InvalidProtocolBufferException.m12992d();
            }
            cArr[i9] = (char) (((b9 & 31) << 6) | m13845r(b10));
        }

        /* JADX INFO: renamed from: l */
        public static char m13839l(int i9) {
            return (char) ((i9 >>> 10) + 55232);
        }

        /* JADX INFO: renamed from: m */
        public static boolean m13840m(byte b9) {
            return b9 > -65;
        }

        /* JADX INFO: renamed from: n */
        public static boolean m13841n(byte b9) {
            return b9 >= 0;
        }

        /* JADX INFO: renamed from: o */
        public static boolean m13842o(byte b9) {
            return b9 < -16;
        }

        /* JADX INFO: renamed from: p */
        public static boolean m13843p(byte b9) {
            return b9 < -32;
        }

        /* JADX INFO: renamed from: q */
        public static char m13844q(int i9) {
            return (char) ((i9 & 1023) + GeneratorBase.SURR2_FIRST);
        }

        /* JADX INFO: renamed from: r */
        public static int m13845r(byte b9) {
            return b9 & 63;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$b */
    /* JADX INFO: compiled from: Utf8.java */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract String mo13846a(byte[] bArr, int i9, int i10);

        /* JADX INFO: renamed from: b */
        public abstract int mo13847b(CharSequence charSequence, byte[] bArr, int i9, int i10);

        /* JADX INFO: renamed from: c */
        public final boolean m13848c(byte[] bArr, int i9, int i10) {
            return mo13849d(0, bArr, i9, i10) == 0;
        }

        /* JADX INFO: renamed from: d */
        public abstract int mo13849d(int i9, byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$c */
    /* JADX INFO: compiled from: Utf8.java */
    public static final class c extends b {
        /* JADX INFO: renamed from: e */
        public static int m13850e(byte[] bArr, int i9, int i10) {
            while (i9 < i10 && bArr[i9] >= 0) {
                i9++;
            }
            if (i9 >= i10) {
                return 0;
            }
            return m13851f(bArr, i9, i10);
        }

        /* JADX INFO: renamed from: f */
        public static int m13851f(byte[] bArr, int i9, int i10) {
            while (i9 < i10) {
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 < 0) {
                    if (b9 < -32) {
                        if (i11 >= i10) {
                            return b9;
                        }
                        if (b9 >= -62) {
                            i9 += 2;
                            if (bArr[i11] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b9 >= -16) {
                        if (i11 >= i10 - 2) {
                            return Utf82.m13825l(bArr, i11, i10);
                        }
                        int i12 = i9 + 2;
                        byte b10 = bArr[i11];
                        if (b10 <= -65 && (((b9 << 28) + (b10 + 112)) >> 30) == 0) {
                            int i13 = i9 + 3;
                            if (bArr[i12] <= -65) {
                                i9 += 4;
                                if (bArr[i13] > -65) {
                                }
                            }
                        }
                        return -1;
                    }
                    if (i11 >= i10 - 1) {
                        return Utf82.m13825l(bArr, i11, i10);
                    }
                    int i14 = i9 + 2;
                    byte b11 = bArr[i11];
                    if (b11 <= -65 && ((b9 != -32 || b11 >= -96) && (b9 != -19 || b11 < -96))) {
                        i9 += 3;
                        if (bArr[i14] > -65) {
                        }
                    }
                    return -1;
                }
                i9 = i11;
            }
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf82.b
        /* JADX INFO: renamed from: a */
        public String mo13846a(byte[] bArr, int i9, int i10) throws InvalidProtocolBufferException {
            if ((i9 | i10 | ((bArr.length - i9) - i10)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i9), Integer.valueOf(i10)));
            }
            int i11 = i9 + i10;
            char[] cArr = new char[i10];
            int i12 = 0;
            while (i9 < i11) {
                byte b9 = bArr[i9];
                if (!a.m13841n(b9)) {
                    break;
                }
                i9++;
                a.m13836i(b9, cArr, i12);
                i12++;
            }
            int i13 = i12;
            while (i9 < i11) {
                int i14 = i9 + 1;
                byte b10 = bArr[i9];
                if (a.m13841n(b10)) {
                    int i15 = i13 + 1;
                    a.m13836i(b10, cArr, i13);
                    while (i14 < i11) {
                        byte b11 = bArr[i14];
                        if (!a.m13841n(b11)) {
                            break;
                        }
                        i14++;
                        a.m13836i(b11, cArr, i15);
                        i15++;
                    }
                    i13 = i15;
                    i9 = i14;
                } else if (a.m13843p(b10)) {
                    if (i14 >= i11) {
                        throw InvalidProtocolBufferException.m12992d();
                    }
                    i9 += 2;
                    a.m13838k(b10, bArr[i14], cArr, i13);
                    i13++;
                } else if (a.m13842o(b10)) {
                    if (i14 >= i11 - 1) {
                        throw InvalidProtocolBufferException.m12992d();
                    }
                    int i16 = i9 + 2;
                    i9 += 3;
                    a.m13837j(b10, bArr[i14], bArr[i16], cArr, i13);
                    i13++;
                } else {
                    if (i14 >= i11 - 2) {
                        throw InvalidProtocolBufferException.m12992d();
                    }
                    byte b12 = bArr[i14];
                    int i17 = i9 + 3;
                    byte b13 = bArr[i9 + 2];
                    i9 += 4;
                    a.m13835h(b10, b12, b13, bArr[i17], cArr, i13);
                    i13 += 2;
                }
            }
            return new String(cArr, 0, i13);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf82.b
        /* JADX INFO: renamed from: b */
        public int mo13847b(CharSequence charSequence, byte[] bArr, int i9, int i10) {
            int i11;
            int i12;
            char cCharAt;
            int length = charSequence.length();
            int i13 = i10 + i9;
            int i14 = 0;
            while (i14 < length && (i12 = i14 + i9) < i13 && (cCharAt = charSequence.charAt(i14)) < 128) {
                bArr[i12] = (byte) cCharAt;
                i14++;
            }
            if (i14 == length) {
                return i9 + length;
            }
            int i15 = i9 + i14;
            while (i14 < length) {
                char cCharAt2 = charSequence.charAt(i14);
                if (cCharAt2 < 128 && i15 < i13) {
                    bArr[i15] = (byte) cCharAt2;
                    i15++;
                } else if (cCharAt2 < 2048 && i15 <= i13 - 2) {
                    int i16 = i15 + 1;
                    bArr[i15] = (byte) ((cCharAt2 >>> 6) | 960);
                    i15 += 2;
                    bArr[i16] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i15 > i13 - 3) {
                        if (i15 > i13 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i11 = i14 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i11)))) {
                                throw new d(i14, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i15);
                        }
                        int i17 = i14 + 1;
                        if (i17 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i17);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i15] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i15 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i18 = i15 + 3;
                                bArr[i15 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i15 += 4;
                                bArr[i18] = (byte) ((codePoint & 63) | 128);
                                i14 = i17;
                            } else {
                                i14 = i17;
                            }
                        }
                        throw new d(i14 - 1, length);
                    }
                    bArr[i15] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i19 = i15 + 2;
                    bArr[i15 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i15 += 3;
                    bArr[i19] = (byte) ((cCharAt2 & '?') | 128);
                }
                i14++;
            }
            return i15;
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
        @Override // com.google.crypto.tink.shaded.protobuf.Utf82.b
        /* JADX INFO: renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo13849d(int r7, byte[] r8, int r9, int r10) {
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
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf82.m13814a(r0, r9)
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
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf82.m13814a(r0, r1)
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
                int r7 = com.google.crypto.tink.shaded.protobuf.Utf82.m13815b(r0, r1, r7)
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
                int r7 = m13850e(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf82.c.mo13849d(int, byte[], int, int):int");
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$d */
    /* JADX INFO: compiled from: Utf8.java */
    public static class d extends IllegalArgumentException {
        public d(int i9, int i10) {
            super("Unpaired surrogate at index " + i9 + " of " + i10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.t0$e */
    /* JADX INFO: compiled from: Utf8.java */
    public static final class e extends b {
        /* JADX INFO: renamed from: e */
        public static boolean m13852e() {
            return UnsafeUtil.m13752E() && UnsafeUtil.m13753F();
        }

        /* JADX INFO: renamed from: f */
        public static int m13853f(byte[] bArr, long j9, int i9) {
            int iM13854g = m13854g(bArr, j9, i9);
            int i10 = i9 - iM13854g;
            long j10 = j9 + ((long) iM13854g);
            while (true) {
                byte bM13788u = 0;
                while (i10 > 0) {
                    long j11 = j10 + 1;
                    bM13788u = UnsafeUtil.m13788u(bArr, j10);
                    if (bM13788u < 0) {
                        j10 = j11;
                        break;
                    }
                    i10--;
                    j10 = j11;
                }
                if (i10 == 0) {
                    return 0;
                }
                int i11 = i10 - 1;
                if (bM13788u < -32) {
                    if (i11 == 0) {
                        return bM13788u;
                    }
                    i10 -= 2;
                    if (bM13788u >= -62) {
                        long j12 = 1 + j10;
                        if (UnsafeUtil.m13788u(bArr, j10) <= -65) {
                            j10 = j12;
                        }
                    }
                    return -1;
                }
                if (bM13788u >= -16) {
                    if (i11 < 3) {
                        return m13855h(bArr, bM13788u, j10, i11);
                    }
                    i10 -= 4;
                    long j13 = 1 + j10;
                    byte bM13788u2 = UnsafeUtil.m13788u(bArr, j10);
                    if (bM13788u2 <= -65 && (((bM13788u << 28) + (bM13788u2 + 112)) >> 30) == 0) {
                        long j14 = 2 + j10;
                        if (UnsafeUtil.m13788u(bArr, j13) <= -65) {
                            j10 += 3;
                            if (UnsafeUtil.m13788u(bArr, j14) > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i11 < 2) {
                    return m13855h(bArr, bM13788u, j10, i11);
                }
                i10 -= 3;
                long j15 = 1 + j10;
                byte bM13788u3 = UnsafeUtil.m13788u(bArr, j10);
                if (bM13788u3 <= -65 && ((bM13788u != -32 || bM13788u3 >= -96) && (bM13788u != -19 || bM13788u3 < -96))) {
                    j10 += 2;
                    if (UnsafeUtil.m13788u(bArr, j15) > -65) {
                    }
                }
                return -1;
            }
        }

        /* JADX INFO: renamed from: g */
        public static int m13854g(byte[] bArr, long j9, int i9) {
            int i10 = 0;
            if (i9 < 16) {
                return 0;
            }
            int i11 = 8 - (((int) j9) & 7);
            while (i10 < i11) {
                long j10 = 1 + j9;
                if (UnsafeUtil.m13788u(bArr, j9) < 0) {
                    return i10;
                }
                i10++;
                j9 = j10;
            }
            while (true) {
                int i12 = i10 + 8;
                if (i12 > i9 || (UnsafeUtil.m13748A(bArr, UnsafeUtil.f11928h + j9) & (-9187201950435737472L)) != 0) {
                    break;
                }
                j9 += 8;
                i10 = i12;
            }
            while (i10 < i9) {
                long j11 = j9 + 1;
                if (UnsafeUtil.m13788u(bArr, j9) < 0) {
                    return i10;
                }
                i10++;
                j9 = j11;
            }
            return i9;
        }

        /* JADX INFO: renamed from: h */
        public static int m13855h(byte[] bArr, int i9, long j9, int i10) {
            if (i10 == 0) {
                return Utf82.m13822i(i9);
            }
            if (i10 == 1) {
                return Utf82.m13823j(i9, UnsafeUtil.m13788u(bArr, j9));
            }
            if (i10 == 2) {
                return Utf82.m13824k(i9, UnsafeUtil.m13788u(bArr, j9), UnsafeUtil.m13788u(bArr, j9 + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf82.b
        /* JADX INFO: renamed from: a */
        public String mo13846a(byte[] bArr, int i9, int i10) throws InvalidProtocolBufferException {
            Charset charset = Internal2.f11735b;
            String str = new String(bArr, i9, i10, charset);
            if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i9, i10 + i9))) {
                throw InvalidProtocolBufferException.m12992d();
            }
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Utf82.b
        /* JADX INFO: renamed from: b */
        public int mo13847b(CharSequence charSequence, byte[] bArr, int i9, int i10) {
            long j9;
            String str;
            String str2;
            int i11;
            long j10;
            char cCharAt;
            long j11 = i9;
            long j12 = ((long) i10) + j11;
            int length = charSequence.length();
            String str3 = " at index ";
            String str4 = "Failed writing ";
            if (length > i10 || bArr.length - i10 < i9) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i9 + i10));
            }
            int i12 = 0;
            while (true) {
                j9 = 1;
                if (i12 >= length || (cCharAt = charSequence.charAt(i12)) >= 128) {
                    break;
                }
                UnsafeUtil.m13758K(bArr, j11, (byte) cCharAt);
                i12++;
                j11 = 1 + j11;
            }
            if (i12 == length) {
                return (int) j11;
            }
            while (i12 < length) {
                char cCharAt2 = charSequence.charAt(i12);
                if (cCharAt2 >= 128 || j11 >= j12) {
                    if (cCharAt2 >= 2048 || j11 > j12 - 2) {
                        str = str3;
                        str2 = str4;
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j11 > j12 - 3) {
                            if (j11 > j12 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i11 = i12 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i11)))) {
                                    throw new d(i12, length);
                                }
                                throw new ArrayIndexOutOfBoundsException(str2 + cCharAt2 + str + j11);
                            }
                            int i13 = i12 + 1;
                            if (i13 != length) {
                                char cCharAt3 = charSequence.charAt(i13);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    j10 = 1;
                                    UnsafeUtil.m13758K(bArr, j11, (byte) ((codePoint >>> 18) | 240));
                                    UnsafeUtil.m13758K(bArr, j11 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j13 = j11 + 3;
                                    UnsafeUtil.m13758K(bArr, j11 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j11 += 4;
                                    UnsafeUtil.m13758K(bArr, j13, (byte) ((codePoint & 63) | 128));
                                    i12 = i13;
                                } else {
                                    i12 = i13;
                                }
                            }
                            throw new d(i12 - 1, length);
                        }
                        UnsafeUtil.m13758K(bArr, j11, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j14 = j11 + 2;
                        UnsafeUtil.m13758K(bArr, j11 + 1, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        j11 += 3;
                        UnsafeUtil.m13758K(bArr, j14, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        str = str3;
                        str2 = str4;
                        long j15 = j11 + j9;
                        UnsafeUtil.m13758K(bArr, j11, (byte) ((cCharAt2 >>> 6) | 960));
                        j11 += 2;
                        UnsafeUtil.m13758K(bArr, j15, (byte) ((cCharAt2 & '?') | 128));
                    }
                    j10 = 1;
                } else {
                    UnsafeUtil.m13758K(bArr, j11, (byte) cCharAt2);
                    str2 = str4;
                    j10 = j9;
                    j11 += j9;
                    str = str3;
                }
                i12++;
                str3 = str;
                str4 = str2;
                j9 = j10;
                j12 = j12;
            }
            return (int) j11;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m13788u(r12, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m13788u(r12, r0) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.Utf82.b
        /* JADX INFO: renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int mo13849d(int r11, byte[] r12, int r13, int r14) {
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
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m13788u(r12, r0)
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
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m13788u(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L43
                int r11 = com.google.crypto.tink.shaded.protobuf.Utf82.m13814a(r2, r11)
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
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m13788u(r12, r0)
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
                byte r3 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m13788u(r12, r0)
                int r11 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r11 < 0) goto L73
                int r11 = com.google.crypto.tink.shaded.protobuf.Utf82.m13814a(r2, r3)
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
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m13788u(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L8a
                int r11 = com.google.crypto.tink.shaded.protobuf.Utf82.m13815b(r2, r3, r11)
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
                byte r11 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.m13788u(r12, r0)
                if (r11 <= r5) goto L5b
            La0:
                return r4
            La1:
                long r13 = r13 - r0
                int r11 = (int) r13
                int r11 = m13853f(r12, r0, r11)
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.Utf82.e.mo13849d(int, byte[], int, int):int");
        }
    }

    static {
        f11945a = (!e.m13852e() || Android.m13206c()) ? new c() : new e();
    }

    /* JADX INFO: renamed from: e */
    public static String m13818e(byte[] bArr, int i9, int i10) {
        return f11945a.mo13846a(bArr, i9, i10);
    }

    /* JADX INFO: renamed from: f */
    public static int m13819f(CharSequence charSequence, byte[] bArr, int i9, int i10) {
        return f11945a.mo13847b(charSequence, bArr, i9, i10);
    }

    /* JADX INFO: renamed from: g */
    public static int m13820g(CharSequence charSequence) {
        int length = charSequence.length();
        int i9 = 0;
        while (i9 < length && charSequence.charAt(i9) < 128) {
            i9++;
        }
        int iM13821h = length;
        while (i9 < length) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt >= 2048) {
                iM13821h += m13821h(charSequence, i9);
                break;
            }
            iM13821h += (127 - cCharAt) >>> 31;
            i9++;
        }
        if (iM13821h >= length) {
            return iM13821h;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM13821h) + 4294967296L));
    }

    /* JADX INFO: renamed from: h */
    public static int m13821h(CharSequence charSequence, int i9) {
        int length = charSequence.length();
        int i10 = 0;
        while (i9 < length) {
            char cCharAt = charSequence.charAt(i9);
            if (cCharAt < 2048) {
                i10 += (127 - cCharAt) >>> 31;
            } else {
                i10 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i9) < 65536) {
                        throw new d(i9, length);
                    }
                    i9++;
                }
            }
            i9++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public static int m13822i(int i9) {
        if (i9 > -12) {
            return -1;
        }
        return i9;
    }

    /* JADX INFO: renamed from: j */
    public static int m13823j(int i9, int i10) {
        if (i9 > -12 || i10 > -65) {
            return -1;
        }
        return i9 ^ (i10 << 8);
    }

    /* JADX INFO: renamed from: k */
    public static int m13824k(int i9, int i10, int i11) {
        if (i9 > -12 || i10 > -65 || i11 > -65) {
            return -1;
        }
        return (i9 ^ (i10 << 8)) ^ (i11 << 16);
    }

    /* JADX INFO: renamed from: l */
    public static int m13825l(byte[] bArr, int i9, int i10) {
        byte b9 = bArr[i9 - 1];
        int i11 = i10 - i9;
        if (i11 == 0) {
            return m13822i(b9);
        }
        if (i11 == 1) {
            return m13823j(b9, bArr[i9]);
        }
        if (i11 == 2) {
            return m13824k(b9, bArr[i9], bArr[i9 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m13826m(byte[] bArr) {
        return f11945a.m13848c(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m13827n(byte[] bArr, int i9, int i10) {
        return f11945a.m13848c(bArr, i9, i10);
    }
}
