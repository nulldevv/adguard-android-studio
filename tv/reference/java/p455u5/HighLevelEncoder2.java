package p455u5;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import p395o5.Dimension2;

/* JADX INFO: renamed from: u5.j, reason: use source file name */
/* JADX INFO: compiled from: HighLevelEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HighLevelEncoder2 {
    /* JADX INFO: renamed from: a */
    public static int m25176a(CharSequence charSequence, int i9) {
        int length = charSequence.length();
        int i10 = i9;
        while (i10 < length && m25181f(charSequence.charAt(i10))) {
            i10++;
        }
        return i10 - i9;
    }

    /* JADX INFO: renamed from: b */
    public static String m25177b(String str, SymbolShapeHint symbolShapeHint, Dimension2 dimension2, Dimension2 dimension3, boolean z9) {
        C40Encoder c40Encoder = new C40Encoder();
        int iM25159e = 0;
        Encoder4[] encoder4Arr = {new ASCIIEncoder(), c40Encoder, new TextEncoder(), new X12Encoder(), new EdifactEncoder(), new Base256Encoder()};
        EncoderContext encoderContext = new EncoderContext(str);
        encoderContext.m25168n(symbolShapeHint);
        encoderContext.m25166l(dimension2, dimension3);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            encoderContext.m25172r((char) 236);
            encoderContext.m25167m(2);
            encoderContext.f20975f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            encoderContext.m25172r((char) 237);
            encoderContext.m25167m(2);
            encoderContext.f20975f += 7;
        }
        if (z9) {
            c40Encoder.m25136d(encoderContext);
            iM25159e = encoderContext.m25159e();
            encoderContext.m25164j();
        }
        while (encoderContext.m25163i()) {
            encoder4Arr[iM25159e].mo25128a(encoderContext);
            if (encoderContext.m25159e() >= 0) {
                iM25159e = encoderContext.m25159e();
                encoderContext.m25164j();
            }
        }
        int iM25155a = encoderContext.m25155a();
        encoderContext.m25170p();
        int iM25243a = encoderContext.m25161g().m25243a();
        if (iM25155a < iM25243a && iM25159e != 0 && iM25159e != 5 && iM25159e != 4) {
            encoderContext.m25172r((char) 254);
        }
        StringBuilder sbM25156b = encoderContext.m25156b();
        if (sbM25156b.length() < iM25243a) {
            sbM25156b.append((char) 129);
        }
        while (sbM25156b.length() < iM25243a) {
            sbM25156b.append(m25193r(sbM25156b.length() + 1));
        }
        return encoderContext.m25156b().toString();
    }

    /* JADX INFO: renamed from: c */
    public static int m25178c(float[] fArr, int[] iArr, int i9, byte[] bArr) {
        for (int i10 = 0; i10 < 6; i10++) {
            int iCeil = (int) Math.ceil(fArr[i10]);
            iArr[i10] = iCeil;
            if (i9 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i9 = iCeil;
            }
            if (i9 == iCeil) {
                bArr[i10] = (byte) (bArr[i10] + 1);
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: d */
    public static int m25179d(byte[] bArr) {
        int i9 = 0;
        for (int i10 = 0; i10 < 6; i10++) {
            i9 += bArr[i10];
        }
        return i9;
    }

    /* JADX INFO: renamed from: e */
    public static void m25180e(char c9) {
        String hexString = Integer.toHexString(c9);
        throw new IllegalArgumentException("Illegal character: " + c9 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m25181f(char c9) {
        return c9 >= '0' && c9 <= '9';
    }

    /* JADX INFO: renamed from: g */
    public static boolean m25182g(char c9) {
        return c9 >= 128 && c9 <= 255;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m25183h(char c9) {
        return c9 == ' ' || (c9 >= '0' && c9 <= '9') || (c9 >= 'A' && c9 <= 'Z');
    }

    /* JADX INFO: renamed from: i */
    public static boolean m25184i(char c9) {
        return c9 >= ' ' && c9 <= '^';
    }

    /* JADX INFO: renamed from: j */
    public static boolean m25185j(char c9) {
        return c9 == ' ' || (c9 >= '0' && c9 <= '9') || (c9 >= 'a' && c9 <= 'z');
    }

    /* JADX INFO: renamed from: k */
    public static boolean m25186k(char c9) {
        return m25188m(c9) || c9 == ' ' || (c9 >= '0' && c9 <= '9') || (c9 >= 'A' && c9 <= 'Z');
    }

    /* JADX INFO: renamed from: l */
    public static boolean m25187l(char c9) {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m25188m(char c9) {
        return c9 == '\r' || c9 == '*' || c9 == '>';
    }

    /* JADX INFO: renamed from: n */
    public static int m25189n(CharSequence charSequence, int i9, int i10) {
        int iM25190o = m25190o(charSequence, i9, i10);
        if (i10 == 3 && iM25190o == 3) {
            int iMin = Math.min(i9 + 3, charSequence.length());
            while (i9 < iMin) {
                if (!m25186k(charSequence.charAt(i9))) {
                    return 0;
                }
                i9++;
            }
        } else if (i10 == 4 && iM25190o == 4) {
            int iMin2 = Math.min(i9 + 4, charSequence.length());
            while (i9 < iMin2) {
                if (!m25184i(charSequence.charAt(i9))) {
                    return 0;
                }
                i9++;
            }
        }
        return iM25190o;
    }

    /* JADX INFO: renamed from: o */
    public static int m25190o(CharSequence charSequence, int i9, int i10) {
        float[] fArr;
        int i11;
        int i12;
        int i13;
        int i14;
        if (i9 >= charSequence.length()) {
            return i10;
        }
        float f9 = 2.0f;
        int i15 = 5;
        int i16 = 2;
        int i17 = 4;
        int i18 = 3;
        if (i10 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i10] = 0.0f;
        }
        byte[] bArr = new byte[6];
        int[] iArr = new int[6];
        int i19 = 0;
        while (true) {
            int i20 = i9 + i19;
            if (i20 == charSequence.length()) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                int iM25178c = m25178c(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iM25179d = m25179d(bArr);
                if (iArr[0] == iM25178c) {
                    return 0;
                }
                if (iM25179d == 1) {
                    if (bArr[i15] > 0) {
                        return i15;
                    }
                    if (bArr[i17] > 0) {
                        return i17;
                    }
                    if (bArr[i16] > 0) {
                        return i16;
                    }
                    if (bArr[i18] > 0) {
                        return i18;
                    }
                }
                return 1;
            }
            char cCharAt = charSequence.charAt(i20);
            i19++;
            if (m25181f(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (m25182g(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f9;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + 1.0f;
            }
            if (m25183h(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (m25182g(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (m25185j(cCharAt)) {
                fArr[i16] = fArr[i16] + 0.6666667f;
            } else if (m25182g(cCharAt)) {
                fArr[i16] = fArr[i16] + 2.6666667f;
            } else {
                fArr[i16] = fArr[i16] + 1.3333334f;
            }
            if (m25186k(cCharAt)) {
                fArr[i18] = fArr[i18] + 0.6666667f;
            } else if (m25182g(cCharAt)) {
                fArr[i18] = fArr[i18] + 4.3333335f;
            } else {
                fArr[i18] = fArr[i18] + 3.3333333f;
            }
            if (m25184i(cCharAt)) {
                fArr[i17] = fArr[i17] + 0.75f;
            } else if (m25182g(cCharAt)) {
                fArr[i17] = fArr[i17] + 4.25f;
            } else {
                fArr[i17] = fArr[i17] + 3.25f;
            }
            if (m25187l(cCharAt)) {
                i11 = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                i11 = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i19 >= i17) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                m25178c(fArr, iArr, Integer.MAX_VALUE, bArr);
                if (iArr[0] < m25192q(iArr[i11], iArr[1], iArr[i16], iArr[i18], iArr[i17])) {
                    return 0;
                }
                int i21 = iArr[i11];
                if (i21 < iArr[0] || i21 + 1 < m25191p(iArr[1], iArr[2], iArr[3], iArr[i17])) {
                    return 5;
                }
                if (iArr[i17] + 1 < m25192q(iArr[5], iArr[1], iArr[2], iArr[3], iArr[0])) {
                    return i17;
                }
                if (iArr[2] + 1 < m25192q(iArr[5], iArr[1], iArr[i17], iArr[3], iArr[0])) {
                    return 2;
                }
                if (iArr[3] + 1 < m25192q(iArr[5], iArr[1], iArr[4], iArr[2], iArr[0])) {
                    return 3;
                }
                i12 = 4;
                i14 = 2;
                if (iArr[1] + 1 < m25191p(iArr[0], iArr[5], iArr[4], iArr[2])) {
                    int i22 = iArr[1];
                    int i23 = iArr[3];
                    if (i22 < i23) {
                        return 1;
                    }
                    if (i22 == i23) {
                        for (int i24 = i9 + i19 + 1; i24 < charSequence.length(); i24++) {
                            char cCharAt2 = charSequence.charAt(i24);
                            if (m25188m(cCharAt2)) {
                                return 3;
                            }
                            if (!m25186k(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                    i13 = 3;
                } else {
                    i13 = 3;
                }
                i15 = 5;
            } else {
                i15 = i11;
                i12 = i17;
                i13 = i18;
                i14 = i16;
            }
            i17 = i12;
            i16 = i14;
            i18 = i13;
            f9 = 2.0f;
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m25191p(int i9, int i10, int i11, int i12) {
        return Math.min(i9, Math.min(i10, Math.min(i11, i12)));
    }

    /* JADX INFO: renamed from: q */
    public static int m25192q(int i9, int i10, int i11, int i12, int i13) {
        return Math.min(m25191p(i9, i10, i11, i12), i13);
    }

    /* JADX INFO: renamed from: r */
    public static char m25193r(int i9) {
        int i10 = (i9 * 149) % 253;
        int i11 = i10 + 130;
        if (i11 > 254) {
            i11 = i10 - 124;
        }
        return (char) i11;
    }
}
