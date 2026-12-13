package p485x5;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p395o5.WriterException;
import p425r5.CharacterSetECI;
import p425r5.ECIInput;
import p425r5.MinimalECIInput;

/* JADX INFO: renamed from: x5.g, reason: use source file name */
/* JADX INFO: compiled from: PDF417HighLevelEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PDF417HighLevelEncoder {

    /* JADX INFO: renamed from: c */
    public static final byte[] f21395c;

    /* JADX INFO: renamed from: a */
    public static final byte[] f21393a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    public static final byte[] f21394b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* JADX INFO: renamed from: d */
    public static final byte[] f21396d = new byte[128];

    /* JADX INFO: renamed from: e */
    public static final Charset f21397e = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: x5.g$a */
    /* JADX INFO: compiled from: PDF417HighLevelEncoder.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21398a;

        static {
            int[] iArr = new int[Compaction.values().length];
            f21398a = iArr;
            try {
                iArr[Compaction.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21398a[Compaction.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21398a[Compaction.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: x5.g$b */
    /* JADX INFO: compiled from: PDF417HighLevelEncoder.java */
    public static final class b implements ECIInput {

        /* JADX INFO: renamed from: a */
        public String f21399a;

        public /* synthetic */ b(String str, a aVar) {
            this(str);
        }

        @Override // p425r5.ECIInput
        /* JADX INFO: renamed from: a */
        public int mo23760a(int i9) {
            return -1;
        }

        @Override // p425r5.ECIInput
        /* JADX INFO: renamed from: b */
        public boolean mo23761b(int i9) {
            return false;
        }

        @Override // p425r5.ECIInput
        public char charAt(int i9) {
            return this.f21399a.charAt(i9);
        }

        @Override // p425r5.ECIInput
        public int length() {
            return this.f21399a.length();
        }

        @Override // p425r5.ECIInput
        public CharSequence subSequence(int i9, int i10) {
            return this.f21399a.subSequence(i9, i10);
        }

        public String toString() {
            return this.f21399a;
        }

        public b(String str) {
            this.f21399a = str;
        }
    }

    static {
        int i9 = 0;
        byte[] bArr = new byte[128];
        f21395c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i10 = 0;
        while (true) {
            byte[] bArr2 = f21393a;
            if (i10 >= bArr2.length) {
                break;
            }
            byte b9 = bArr2[i10];
            if (b9 > 0) {
                f21395c[b9] = (byte) i10;
            }
            i10++;
        }
        Arrays.fill(f21396d, (byte) -1);
        while (true) {
            byte[] bArr3 = f21394b;
            if (i9 >= bArr3.length) {
                return;
            }
            byte b10 = bArr3[i9];
            if (b10 > 0) {
                f21396d[b10] = (byte) i9;
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m25768a(ECIInput eCIInput, int i9, Charset charset) throws WriterException {
        CharsetEncoder charsetEncoderNewEncoder = charset == null ? null : charset.newEncoder();
        int length = eCIInput.length();
        int i10 = i9;
        while (i10 < length) {
            int i11 = 0;
            int i12 = i10;
            while (i11 < 13 && !eCIInput.mo23761b(i12) && m25779l(eCIInput.charAt(i12)) && (i12 = i10 + (i11 = i11 + 1)) < length) {
            }
            if (i11 >= 13) {
                return i10 - i9;
            }
            if (charsetEncoderNewEncoder != null && !charsetEncoderNewEncoder.canEncode(eCIInput.charAt(i10))) {
                char cCharAt = eCIInput.charAt(i10);
                throw new WriterException("Non-encodable character detected: " + cCharAt + " (Unicode: " + ((int) cCharAt) + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            }
            i10++;
        }
        return i10 - i9;
    }

    /* JADX INFO: renamed from: b */
    public static int m25769b(ECIInput eCIInput, int i9) {
        int length = eCIInput.length();
        int i10 = 0;
        if (i9 < length) {
            while (i9 < length && !eCIInput.mo23761b(i9) && m25779l(eCIInput.charAt(i9))) {
                i10++;
                i9++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static int m25770c(ECIInput eCIInput, int i9) {
        int length = eCIInput.length();
        int i10 = i9;
        while (i10 < length) {
            int i11 = 0;
            while (i11 < 13 && i10 < length && !eCIInput.mo23761b(i10) && m25779l(eCIInput.charAt(i10))) {
                i11++;
                i10++;
            }
            if (i11 >= 13) {
                return (i10 - i9) - i11;
            }
            if (i11 <= 0) {
                if (eCIInput.mo23761b(i10) || !m25782o(eCIInput.charAt(i10))) {
                    break;
                }
                i10++;
            }
        }
        return i10 - i9;
    }

    /* JADX INFO: renamed from: d */
    public static void m25771d(byte[] bArr, int i9, int i10, int i11, StringBuilder sb) {
        int i12;
        if (i10 == 1 && i11 == 0) {
            sb.append((char) 913);
        } else if (i10 % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        if (i10 >= 6) {
            char[] cArr = new char[5];
            i12 = i9;
            while ((i9 + i10) - i12 >= 6) {
                long j9 = 0;
                for (int i13 = 0; i13 < 6; i13++) {
                    j9 = (j9 << 8) + ((long) (bArr[i12 + i13] & 255));
                }
                for (int i14 = 0; i14 < 5; i14++) {
                    cArr[i14] = (char) (j9 % 900);
                    j9 /= 900;
                }
                for (int i15 = 4; i15 >= 0; i15--) {
                    sb.append(cArr[i15]);
                }
                i12 += 6;
            }
        } else {
            i12 = i9;
        }
        while (i12 < i9 + i10) {
            sb.append((char) (bArr[i12] & 255));
            i12++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m25772e(String str, Compaction compaction, Charset charset, boolean z9) throws WriterException {
        ECIInput bVar;
        CharacterSetECI characterSetECI;
        if (str.isEmpty()) {
            throw new WriterException("Empty message not allowed");
        }
        if (charset == null && !z9) {
            for (int i9 = 0; i9 < str.length(); i9++) {
                if (str.charAt(i9) > 255) {
                    throw new WriterException("Non-encodable character detected: " + str.charAt(i9) + " (Unicode: " + ((int) str.charAt(i9)) + "). Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET.");
                }
            }
        }
        StringBuilder sb = new StringBuilder(str.length());
        a aVar = null;
        if (z9) {
            bVar = new MinimalECIInput(str, charset, -1);
        } else {
            bVar = new b(str, aVar);
            if (charset == null) {
                charset = f21397e;
            } else if (!f21397e.equals(charset) && (characterSetECI = CharacterSetECI.getCharacterSetECI(charset)) != null) {
                m25776i(characterSetECI.getValue(), sb);
            }
        }
        int length = bVar.length();
        int i10 = a.f21398a[compaction.ordinal()];
        if (i10 == 1) {
            m25775h(bVar, 0, length, sb, 0);
        } else if (i10 != 2) {
            if (i10 != 3) {
                int i11 = 0;
                int iM25775h = 0;
                int i12 = 0;
                while (i11 < length) {
                    while (i11 < length && bVar.mo23761b(i11)) {
                        m25776i(bVar.mo23760a(i11), sb);
                        i11++;
                    }
                    if (i11 >= length) {
                        break;
                    }
                    int iM25769b = m25769b(bVar, i11);
                    if (iM25769b >= 13) {
                        sb.append((char) 902);
                        m25774g(bVar, i11, iM25769b, sb);
                        i11 += iM25769b;
                        iM25775h = 0;
                        i12 = 2;
                    } else {
                        int iM25770c = m25770c(bVar, i11);
                        if (iM25770c >= 5 || iM25769b == length) {
                            if (i12 != 0) {
                                sb.append((char) 900);
                                iM25775h = 0;
                                i12 = 0;
                            }
                            iM25775h = m25775h(bVar, i11, iM25770c, sb, iM25775h);
                            i11 += iM25770c;
                        } else {
                            int iM25768a = m25768a(bVar, i11, z9 ? null : charset);
                            if (iM25768a == 0) {
                                iM25768a = 1;
                            }
                            byte[] bytes = z9 ? null : bVar.subSequence(i11, i11 + iM25768a).toString().getBytes(charset);
                            if ((!(bytes == null && iM25768a == 1) && (bytes == null || bytes.length != 1)) || i12 != 0) {
                                if (z9) {
                                    m25773f(bVar, i11, i11 + iM25768a, i12, sb);
                                } else {
                                    m25771d(bytes, 0, bytes.length, i12, sb);
                                }
                                iM25775h = 0;
                                i12 = 1;
                            } else if (z9) {
                                m25773f(bVar, i11, 1, 0, sb);
                            } else {
                                m25771d(bytes, 0, 1, 0, sb);
                            }
                            i11 += iM25768a;
                        }
                    }
                }
            } else {
                sb.append((char) 902);
                m25774g(bVar, 0, length, sb);
            }
        } else if (z9) {
            m25773f(bVar, 0, bVar.length(), 0, sb);
        } else {
            byte[] bytes2 = bVar.toString().getBytes(charset);
            m25771d(bytes2, 0, bytes2.length, 1, sb);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m25773f(ECIInput eCIInput, int i9, int i10, int i11, StringBuilder sb) throws WriterException {
        int iMin = Math.min(i10 + i9, eCIInput.length());
        int i12 = i9;
        while (true) {
            if (i12 >= iMin || !eCIInput.mo23761b(i12)) {
                int i13 = i12;
                while (i13 < iMin && !eCIInput.mo23761b(i13)) {
                    i13++;
                }
                int i14 = i13 - i12;
                if (i14 <= 0) {
                    return;
                }
                m25771d(m25783p(eCIInput, i12, i13), 0, i14, i12 == i9 ? i11 : 1, sb);
                i12 = i13;
            } else {
                m25776i(eCIInput.mo23760a(i12), sb);
                i12++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m25774g(ECIInput eCIInput, int i9, int i10, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i10 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i11 = 0;
        while (i11 < i10) {
            sb2.setLength(0);
            int iMin = Math.min(44, i10 - i11);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("1");
            int i12 = i9 + i11;
            sb3.append((Object) eCIInput.subSequence(i12, i12 + iMin));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i11 += iMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x000f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x010b A[EDGE_INSN: B:80:0x010b->B:60:0x010b BREAK  A[LOOP:0: B:3:0x000f->B:98:0x000f], SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public static int m25775h(ECIInput eCIInput, int i9, int i10, StringBuilder sb, int i11) throws WriterException {
        StringBuilder sb2 = new StringBuilder(i10);
        int i12 = i11;
        int i13 = 0;
        while (true) {
            int i14 = i9 + i13;
            if (!eCIInput.mo23761b(i14)) {
                char cCharAt = eCIInput.charAt(i14);
                if (i12 == 0) {
                    if (m25778k(cCharAt)) {
                        if (cCharAt == ' ') {
                            sb2.append((char) 26);
                        } else {
                            sb2.append((char) (cCharAt - 'A'));
                        }
                    } else if (m25777j(cCharAt)) {
                        sb2.append((char) 27);
                        i12 = 1;
                    } else if (m25780m(cCharAt)) {
                        sb2.append((char) 28);
                        i12 = 2;
                    } else {
                        sb2.append((char) 29);
                        sb2.append((char) f21396d[cCharAt]);
                    }
                    i13++;
                    if (i13 >= i10) {
                        break;
                        break;
                    }
                } else {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (m25781n(cCharAt)) {
                                sb2.append((char) f21396d[cCharAt]);
                            } else {
                                sb2.append((char) 29);
                                i12 = 0;
                            }
                        } else if (m25780m(cCharAt)) {
                            sb2.append((char) f21395c[cCharAt]);
                        } else if (m25778k(cCharAt)) {
                            sb2.append((char) 28);
                            i12 = 0;
                        } else if (m25777j(cCharAt)) {
                            sb2.append((char) 27);
                            i12 = 1;
                        } else {
                            int i15 = i14 + 1;
                            if (i15 >= i10 || eCIInput.mo23761b(i15) || !m25781n(eCIInput.charAt(i15))) {
                                sb2.append((char) 29);
                                sb2.append((char) f21396d[cCharAt]);
                            } else {
                                sb2.append((char) 25);
                                i12 = 3;
                            }
                        }
                    } else if (m25777j(cCharAt)) {
                        if (cCharAt == ' ') {
                            sb2.append((char) 26);
                        } else {
                            sb2.append((char) (cCharAt - 'a'));
                        }
                    } else if (m25778k(cCharAt)) {
                        sb2.append((char) 27);
                        sb2.append((char) (cCharAt - 'A'));
                    } else if (m25780m(cCharAt)) {
                        sb2.append((char) 28);
                        i12 = 2;
                    } else {
                        sb2.append((char) 29);
                        sb2.append((char) f21396d[cCharAt]);
                    }
                    i13++;
                    if (i13 >= i10) {
                        break;
                    }
                }
            } else {
                m25776i(eCIInput.mo23760a(i14), sb);
                i13++;
            }
        }
        int length = sb2.length();
        char cCharAt2 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 % 2 != 0) {
                cCharAt2 = (char) ((cCharAt2 * 30) + sb2.charAt(i16));
                sb.append(cCharAt2);
            } else {
                cCharAt2 = sb2.charAt(i16);
            }
        }
        if (length % 2 != 0) {
            sb.append((char) ((cCharAt2 * 30) + 29));
        }
        return i12;
    }

    /* JADX INFO: renamed from: i */
    public static void m25776i(int i9, StringBuilder sb) throws WriterException {
        if (i9 >= 0 && i9 < 900) {
            sb.append((char) 927);
            sb.append((char) i9);
            return;
        }
        if (i9 < 810900) {
            sb.append((char) 926);
            sb.append((char) ((i9 / TypedValues.Custom.TYPE_INT) - 1));
            sb.append((char) (i9 % TypedValues.Custom.TYPE_INT));
        } else if (i9 < 811800) {
            sb.append((char) 925);
            sb.append((char) (810900 - i9));
        } else {
            throw new WriterException("ECI number not in valid range from 0..811799, but was " + i9);
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m25777j(char c9) {
        return c9 == ' ' || (c9 >= 'a' && c9 <= 'z');
    }

    /* JADX INFO: renamed from: k */
    public static boolean m25778k(char c9) {
        return c9 == ' ' || (c9 >= 'A' && c9 <= 'Z');
    }

    /* JADX INFO: renamed from: l */
    public static boolean m25779l(char c9) {
        return c9 >= '0' && c9 <= '9';
    }

    /* JADX INFO: renamed from: m */
    public static boolean m25780m(char c9) {
        return f21395c[c9] != -1;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m25781n(char c9) {
        return f21396d[c9] != -1;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m25782o(char c9) {
        return c9 == '\t' || c9 == '\n' || c9 == '\r' || (c9 >= ' ' && c9 <= '~');
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m25783p(ECIInput eCIInput, int i9, int i10) {
        byte[] bArr = new byte[i10 - i9];
        for (int i11 = i9; i11 < i10; i11++) {
            bArr[i11 - i9] = (byte) (eCIInput.charAt(i11) & 255);
        }
        return bArr;
    }
}
