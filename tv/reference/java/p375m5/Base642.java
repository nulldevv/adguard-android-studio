package p375m5;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: m5.g, reason: use source file name */
/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Base642 {

    /* JADX INFO: renamed from: a */
    public static final Charset f18481a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: m5.g$a */
    /* JADX INFO: compiled from: Base64.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        public byte[] f18482a;

        /* JADX INFO: renamed from: b */
        public int f18483b;
    }

    /* JADX INFO: renamed from: m5.g$b */
    /* JADX INFO: compiled from: Base64.java */
    public static class b extends a {

        /* JADX INFO: renamed from: f */
        public static final int[] f18484f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: g */
        public static final int[] f18485g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: c */
        public int f18486c;

        /* JADX INFO: renamed from: d */
        public int f18487d;

        /* JADX INFO: renamed from: e */
        public final int[] f18488e;

        public b(int i9, byte[] bArr) {
            this.f18482a = bArr;
            this.f18488e = (i9 & 8) == 0 ? f18484f : f18485g;
            this.f18486c = 0;
            this.f18487d = 0;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
        /* JADX INFO: renamed from: a */
        public boolean m21533a(byte[] bArr, int i9, int i10, boolean z9) {
            int i11 = this.f18486c;
            if (i11 == 6) {
                return false;
            }
            int i12 = i10 + i9;
            int i13 = this.f18487d;
            byte[] bArr2 = this.f18482a;
            int[] iArr = this.f18488e;
            int i14 = 0;
            int i15 = i13;
            int i16 = i11;
            int i17 = i9;
            while (i17 < i12) {
                if (i16 == 0) {
                    while (true) {
                        int i18 = i17 + 4;
                        if (i18 > i12 || (i15 = (iArr[bArr[i17] & 255] << 18) | (iArr[bArr[i17 + 1] & 255] << 12) | (iArr[bArr[i17 + 2] & 255] << 6) | iArr[bArr[i17 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i14 + 2] = (byte) i15;
                        bArr2[i14 + 1] = (byte) (i15 >> 8);
                        bArr2[i14] = (byte) (i15 >> 16);
                        i14 += 3;
                        i17 = i18;
                    }
                    if (i17 >= i12) {
                        break;
                    }
                }
                int i19 = i17 + 1;
                int i20 = iArr[bArr[i17] & 255];
                if (i16 != 0) {
                    if (i16 != 1) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                if (i16 != 4) {
                                    if (i16 == 5 && i20 != -1) {
                                        this.f18486c = 6;
                                        return false;
                                    }
                                } else if (i20 == -2) {
                                    i16++;
                                } else if (i20 != -1) {
                                    this.f18486c = 6;
                                    return false;
                                }
                            } else if (i20 >= 0) {
                                int i21 = i20 | (i15 << 6);
                                bArr2[i14 + 2] = (byte) i21;
                                bArr2[i14 + 1] = (byte) (i21 >> 8);
                                bArr2[i14] = (byte) (i21 >> 16);
                                i14 += 3;
                                i15 = i21;
                                i16 = 0;
                            } else if (i20 == -2) {
                                bArr2[i14 + 1] = (byte) (i15 >> 2);
                                bArr2[i14] = (byte) (i15 >> 10);
                                i14 += 2;
                                i16 = 5;
                            } else if (i20 != -1) {
                                this.f18486c = 6;
                                return false;
                            }
                        } else if (i20 >= 0) {
                            i20 |= i15 << 6;
                            i16++;
                            i15 = i20;
                        } else if (i20 == -2) {
                            bArr2[i14] = (byte) (i15 >> 4);
                            i14++;
                            i16 = 4;
                        } else if (i20 != -1) {
                            this.f18486c = 6;
                            return false;
                        }
                    } else if (i20 >= 0) {
                        i20 |= i15 << 6;
                        i16++;
                        i15 = i20;
                    } else if (i20 != -1) {
                        this.f18486c = 6;
                        return false;
                    }
                } else if (i20 >= 0) {
                    i16++;
                    i15 = i20;
                } else if (i20 != -1) {
                    this.f18486c = 6;
                    return false;
                }
                i17 = i19;
            }
            if (!z9) {
                this.f18486c = i16;
                this.f18487d = i15;
                this.f18483b = i14;
                return true;
            }
            if (i16 == 1) {
                this.f18486c = 6;
                return false;
            }
            if (i16 == 2) {
                bArr2[i14] = (byte) (i15 >> 4);
                i14++;
            } else if (i16 == 3) {
                int i22 = i14 + 1;
                bArr2[i14] = (byte) (i15 >> 10);
                i14 += 2;
                bArr2[i22] = (byte) (i15 >> 2);
            } else if (i16 == 4) {
                this.f18486c = 6;
                return false;
            }
            this.f18486c = i16;
            this.f18483b = i14;
            return true;
        }
    }

    /* JADX INFO: renamed from: m5.g$c */
    /* JADX INFO: compiled from: Base64.java */
    public static class c extends a {

        /* JADX INFO: renamed from: j */
        public static final byte[] f18489j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: k */
        public static final byte[] f18490k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: c */
        public final byte[] f18491c;

        /* JADX INFO: renamed from: d */
        public int f18492d;

        /* JADX INFO: renamed from: e */
        public int f18493e;

        /* JADX INFO: renamed from: f */
        public final boolean f18494f;

        /* JADX INFO: renamed from: g */
        public final boolean f18495g;

        /* JADX INFO: renamed from: h */
        public final boolean f18496h;

        /* JADX INFO: renamed from: i */
        public final byte[] f18497i;

        public c(int i9, byte[] bArr) {
            this.f18482a = bArr;
            this.f18494f = (i9 & 1) == 0;
            boolean z9 = (i9 & 2) == 0;
            this.f18495g = z9;
            this.f18496h = (i9 & 4) != 0;
            this.f18497i = (i9 & 8) == 0 ? f18489j : f18490k;
            this.f18491c = new byte[2];
            this.f18492d = 0;
            this.f18493e = z9 ? 19 : -1;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        /* JADX WARN: Code duplicated, block: B:27:0x0094  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dd A[EDGE_INSN: B:32:0x00dd->B:22:0x008a BREAK  A[LOOP:0: B:25:0x0090->B:33:0x00e3]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00e3 A[LOOP:0: B:25:0x0090->B:33:0x00e3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:89:0x00d4 A[SYNTHETIC] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: a */
        public boolean m21534a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instruction units count: 479
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p375m5.Base642.c.m21534a(byte[], int, int, boolean):boolean");
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m21526a(String str, int i9) {
        return m21527b(str.getBytes(f18481a), i9);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m21527b(byte[] bArr, int i9) {
        return m21528c(bArr, 0, bArr.length, i9);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m21528c(byte[] bArr, int i9, int i10, int i11) {
        b bVar = new b(i11, new byte[(i10 * 3) / 4]);
        if (!bVar.m21533a(bArr, i9, i10, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i12 = bVar.f18483b;
        byte[] bArr2 = bVar.f18482a;
        if (i12 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i12];
        System.arraycopy(bArr2, 0, bArr3, 0, i12);
        return bArr3;
    }

    /* JADX INFO: renamed from: d */
    public static String m21529d(byte[] bArr) {
        return m21532g(bArr, 2);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m21530e(byte[] bArr, int i9) {
        return m21531f(bArr, 0, bArr.length, i9);
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m21531f(byte[] bArr, int i9, int i10, int i11) {
        c cVar = new c(i11, null);
        int i12 = (i10 / 3) * 4;
        if (!cVar.f18494f) {
            int i13 = i10 % 3;
            if (i13 == 1) {
                i12 += 2;
            } else if (i13 == 2) {
                i12 += 3;
            }
        } else if (i10 % 3 > 0) {
            i12 += 4;
        }
        if (cVar.f18495g && i10 > 0) {
            i12 += (((i10 - 1) / 57) + 1) * (cVar.f18496h ? 2 : 1);
        }
        cVar.f18482a = new byte[i12];
        cVar.m21534a(bArr, i9, i10, true);
        return cVar.f18482a;
    }

    /* JADX INFO: renamed from: g */
    public static String m21532g(byte[] bArr, int i9) {
        try {
            return new String(m21530e(bArr, i9), "US-ASCII");
        } catch (UnsupportedEncodingException e9) {
            throw new AssertionError(e9);
        }
    }
}
