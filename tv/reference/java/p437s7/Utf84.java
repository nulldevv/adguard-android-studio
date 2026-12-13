package p437s7;

/* JADX INFO: renamed from: s7.y, reason: use source file name */
/* JADX INFO: compiled from: Utf8.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Utf84 {
    /* JADX INFO: renamed from: a */
    public static int m24232a(int i9) {
        if (i9 > -12) {
            return -1;
        }
        return i9;
    }

    /* JADX INFO: renamed from: b */
    public static int m24233b(int i9, int i10) {
        if (i9 > -12 || i10 > -65) {
            return -1;
        }
        return i9 ^ (i10 << 8);
    }

    /* JADX INFO: renamed from: c */
    public static int m24234c(int i9, int i10, int i11) {
        if (i9 > -12 || i10 > -65 || i11 > -65) {
            return -1;
        }
        return (i9 ^ (i10 << 8)) ^ (i11 << 16);
    }

    /* JADX INFO: renamed from: d */
    public static int m24235d(byte[] bArr, int i9, int i10) {
        byte b9 = bArr[i9 - 1];
        int i11 = i10 - i9;
        if (i11 == 0) {
            return m24232a(b9);
        }
        if (i11 == 1) {
            return m24233b(b9, bArr[i9]);
        }
        if (i11 == 2) {
            return m24234c(b9, bArr[i9], bArr[i9 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m24236e(byte[] bArr) {
        return m24237f(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m24237f(byte[] bArr, int i9, int i10) {
        return m24239h(bArr, i9, i10) == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r7[r8] > (-65)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        if (r7[r8] > (-65)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
    
        if (r7[r6] > (-65)) goto L53;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m24238g(int r6, byte[] r7, int r8, int r9) {
        /*
            if (r6 == 0) goto L86
            if (r8 < r9) goto L5
            return r6
        L5:
            byte r0 = (byte) r6
            r1 = -32
            r2 = -1
            r3 = -65
            if (r0 >= r1) goto L1c
            r6 = -62
            if (r0 < r6) goto L1b
            int r6 = r8 + 1
            r8 = r7[r8]
            if (r8 <= r3) goto L18
            goto L1b
        L18:
            r8 = r6
            goto L86
        L1b:
            return r2
        L1c:
            r4 = -16
            if (r0 >= r4) goto L49
            int r6 = r6 >> 8
            int r6 = ~r6
            byte r6 = (byte) r6
            if (r6 != 0) goto L34
            int r6 = r8 + 1
            r8 = r7[r8]
            if (r6 < r9) goto L31
            int r6 = m24233b(r0, r8)
            return r6
        L31:
            r5 = r8
            r8 = r6
            r6 = r5
        L34:
            if (r6 > r3) goto L48
            r4 = -96
            if (r0 != r1) goto L3c
            if (r6 < r4) goto L48
        L3c:
            r1 = -19
            if (r0 != r1) goto L42
            if (r6 >= r4) goto L48
        L42:
            int r6 = r8 + 1
            r8 = r7[r8]
            if (r8 <= r3) goto L18
        L48:
            return r2
        L49:
            int r1 = r6 >> 8
            int r1 = ~r1
            byte r1 = (byte) r1
            if (r1 != 0) goto L5c
            int r6 = r8 + 1
            r1 = r7[r8]
            if (r6 < r9) goto L5a
            int r6 = m24233b(r0, r1)
            return r6
        L5a:
            r8 = 0
            goto L62
        L5c:
            int r6 = r6 >> 16
            byte r6 = (byte) r6
            r5 = r8
            r8 = r6
            r6 = r5
        L62:
            if (r8 != 0) goto L72
            int r8 = r6 + 1
            r6 = r7[r6]
            if (r8 < r9) goto L6f
            int r6 = m24234c(r0, r1, r6)
            return r6
        L6f:
            r5 = r8
            r8 = r6
            r6 = r5
        L72:
            if (r1 > r3) goto L85
            int r0 = r0 << 28
            int r1 = r1 + 112
            int r0 = r0 + r1
            int r0 = r0 >> 30
            if (r0 != 0) goto L85
            if (r8 > r3) goto L85
            int r8 = r6 + 1
            r6 = r7[r6]
            if (r6 <= r3) goto L86
        L85:
            return r2
        L86:
            int r6 = m24239h(r7, r8, r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p437s7.Utf84.m24238g(int, byte[], int, int):int");
    }

    /* JADX INFO: renamed from: h */
    public static int m24239h(byte[] bArr, int i9, int i10) {
        while (i9 < i10 && bArr[i9] >= 0) {
            i9++;
        }
        if (i9 >= i10) {
            return 0;
        }
        return m24240i(bArr, i9, i10);
    }

    /* JADX INFO: renamed from: i */
    public static int m24240i(byte[] bArr, int i9, int i10) {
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
                        return m24235d(bArr, i11, i10);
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
                    return m24235d(bArr, i11, i10);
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
}
