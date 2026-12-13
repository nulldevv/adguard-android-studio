package p006A5;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p395o5.EncodeHintType;
import p395o5.WriterException;
import p425r5.BitArray;
import p425r5.CharacterSetECI;
import p425r5.StringUtils2;
import p435s5.GenericGF;
import p435s5.ReedSolomonEncoder;
import p505z5.ErrorCorrectionLevel;
import p505z5.Mode2;
import p505z5.Version3;

/* JADX INFO: renamed from: A5.c, reason: use source file name */
/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Encoder2 {

    /* JADX INFO: renamed from: a */
    public static final int[] f104a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b */
    public static final Charset f105b = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: A5.c$a */
    /* JADX INFO: compiled from: Encoder.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f106a;

        static {
            int[] iArr = new int[Mode2.values().length];
            f106a = iArr;
            try {
                iArr[Mode2.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f106a[Mode2.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f106a[Mode2.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f106a[Mode2.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m128a(String str, BitArray bitArray, Charset charset) {
        for (byte b9 : str.getBytes(charset)) {
            bitArray.m23736c(b9, 8);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m129b(CharSequence charSequence, BitArray bitArray) throws WriterException {
        int length = charSequence.length();
        int i9 = 0;
        while (i9 < length) {
            int iM143p = m143p(charSequence.charAt(i9));
            if (iM143p == -1) {
                throw new WriterException();
            }
            int i10 = i9 + 1;
            if (i10 < length) {
                int iM143p2 = m143p(charSequence.charAt(i10));
                if (iM143p2 == -1) {
                    throw new WriterException();
                }
                bitArray.m23736c((iM143p * 45) + iM143p2, 11);
                i9 += 2;
            } else {
                bitArray.m23736c(iM143p, 6);
                i9 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m130c(String str, Mode2 mode2, BitArray bitArray, Charset charset) {
        int i9 = a.f106a[mode2.ordinal()];
        if (i9 == 1) {
            m135h(str, bitArray);
            return;
        }
        if (i9 == 2) {
            m129b(str, bitArray);
            return;
        }
        if (i9 == 3) {
            m128a(str, bitArray, charset);
        } else {
            if (i9 == 4) {
                m132e(str, bitArray);
                return;
            }
            throw new WriterException("Invalid mode: " + mode2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m131d(CharacterSetECI characterSetECI, BitArray bitArray) {
        bitArray.m23736c(Mode2.ECI.getBits(), 4);
        bitArray.m23736c(characterSetECI.getValue(), 8);
    }

    /* JADX INFO: renamed from: e */
    public static void m132e(String str, BitArray bitArray) throws WriterException {
        int i9;
        byte[] bytes = str.getBytes(StringUtils2.f20113b);
        if (bytes.length % 2 != 0) {
            throw new WriterException("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i10 = 0; i10 < length; i10 += 2) {
            int i11 = ((bytes[i10] & 255) << 8) | (bytes[i10 + 1] & 255);
            int i12 = 33088;
            if (i11 >= 33088 && i11 <= 40956) {
                i9 = i11 - i12;
            } else if (i11 < 57408 || i11 > 60351) {
                i9 = -1;
            } else {
                i12 = 49472;
                i9 = i11 - i12;
            }
            if (i9 == -1) {
                throw new WriterException("Invalid byte sequence");
            }
            bitArray.m23736c(((i9 >> 8) * 192) + (i9 & 255), 13);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m133f(int i9, Version3 version3, Mode2 mode2, BitArray bitArray) throws WriterException {
        int characterCountBits = mode2.getCharacterCountBits(version3);
        int i10 = 1 << characterCountBits;
        if (i9 < i10) {
            bitArray.m23736c(i9, characterCountBits);
            return;
        }
        throw new WriterException(i9 + " is bigger than " + (i10 - 1));
    }

    /* JADX INFO: renamed from: g */
    public static void m134g(Mode2 mode2, BitArray bitArray) {
        bitArray.m23736c(mode2.getBits(), 4);
    }

    /* JADX INFO: renamed from: h */
    public static void m135h(CharSequence charSequence, BitArray bitArray) {
        int length = charSequence.length();
        int i9 = 0;
        while (i9 < length) {
            int iCharAt = charSequence.charAt(i9) - '0';
            int i10 = i9 + 2;
            if (i10 < length) {
                bitArray.m23736c((iCharAt * 100) + ((charSequence.charAt(i9 + 1) - '0') * 10) + (charSequence.charAt(i10) - '0'), 10);
                i9 += 3;
            } else {
                i9++;
                if (i9 < length) {
                    bitArray.m23736c((iCharAt * 10) + (charSequence.charAt(i9) - '0'), 7);
                    i9 = i10;
                } else {
                    bitArray.m23736c(iCharAt, 4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m136i(Mode2 mode2, BitArray bitArray, BitArray bitArray2, Version3 version3) {
        return bitArray.m23740g() + mode2.getCharacterCountBits(version3) + bitArray2.m23740g();
    }

    /* JADX INFO: renamed from: j */
    public static int m137j(ByteMatrix byteMatrix) {
        return MaskUtil.m150a(byteMatrix) + MaskUtil.m152c(byteMatrix) + MaskUtil.m153d(byteMatrix) + MaskUtil.m154e(byteMatrix);
    }

    /* JADX INFO: renamed from: k */
    public static int m138k(BitArray bitArray, ErrorCorrectionLevel errorCorrectionLevel, Version3 version3, ByteMatrix byteMatrix) throws WriterException {
        int i9 = Integer.MAX_VALUE;
        int i10 = -1;
        for (int i11 = 0; i11 < 8; i11++) {
            MatrixUtil.m158a(bitArray, errorCorrectionLevel, version3, i11, byteMatrix);
            int iM137j = m137j(byteMatrix);
            if (iM137j < i9) {
                i10 = i11;
                i9 = iM137j;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: l */
    public static Mode2 m139l(String str, Charset charset) {
        if (StringUtils2.f20113b.equals(charset) && m146s(str)) {
            return Mode2.KANJI;
        }
        boolean z9 = false;
        boolean z10 = false;
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z10 = true;
            } else {
                if (m143p(cCharAt) == -1) {
                    return Mode2.BYTE;
                }
                z9 = true;
            }
        }
        if (z9) {
            return Mode2.ALPHANUMERIC;
        }
        return z10 ? Mode2.NUMERIC : Mode2.BYTE;
    }

    /* JADX INFO: renamed from: m */
    public static Version3 m140m(int i9, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i10 = 1; i10 <= 40; i10++) {
            Version3 version3M26372e = Version3.m26372e(i10);
            if (m149v(i9, version3M26372e, errorCorrectionLevel)) {
                return version3M26372e;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x013d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX INFO: renamed from: n */
    public static QRCode m141n(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EncodeHintType, ?> map) throws WriterException {
        boolean z9;
        boolean z10;
        Version3 version3M147t;
        Version3 version3M203e;
        BitArray bitArray;
        Mode2 mode2;
        CharacterSetECI characterSetECI;
        int iM138k;
        boolean z11 = false;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.GS1_FORMAT;
            if (map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString())) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        if (map != null) {
            EncodeHintType encodeHintType2 = EncodeHintType.QR_COMPACT;
            if (map.containsKey(encodeHintType2) && Boolean.parseBoolean(map.get(encodeHintType2).toString())) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        Object obj = f105b;
        if (map != null && map.containsKey(EncodeHintType.CHARACTER_SET)) {
            z11 = true;
        }
        Charset charsetForName = z11 ? Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString()) : obj;
        if (z10) {
            mode2 = Mode2.BYTE;
            if (charsetForName.equals(obj)) {
                charsetForName = null;
            }
            MinimalEncoder.c cVarM181h = MinimalEncoder.m181h(str, null, charsetForName, z9, errorCorrectionLevel);
            bitArray = new BitArray();
            cVarM181h.m200b(bitArray);
            version3M203e = cVarM181h.m203e();
        } else {
            Mode2 mode2M139l = m139l(str, charsetForName);
            BitArray bitArray2 = new BitArray();
            Mode2 mode3 = Mode2.BYTE;
            if (mode2M139l == mode3 && z11 && (characterSetECI = CharacterSetECI.getCharacterSetECI(charsetForName)) != null) {
                m131d(characterSetECI, bitArray2);
            }
            if (z9) {
                m134g(Mode2.FNC1_FIRST_POSITION, bitArray2);
            }
            m134g(mode2M139l, bitArray2);
            BitArray bitArray3 = new BitArray();
            m130c(str, mode2M139l, bitArray3, charsetForName);
            if (map != null) {
                EncodeHintType encodeHintType3 = EncodeHintType.QR_VERSION;
                if (map.containsKey(encodeHintType3)) {
                    version3M147t = Version3.m26372e(Integer.parseInt(map.get(encodeHintType3).toString()));
                    if (!m149v(m136i(mode2M139l, bitArray2, bitArray3, version3M147t), version3M147t, errorCorrectionLevel)) {
                        throw new WriterException("Data too big for requested version");
                    }
                } else {
                    version3M147t = m147t(errorCorrectionLevel, mode2M139l, bitArray2, bitArray3);
                }
            } else {
                version3M147t = m147t(errorCorrectionLevel, mode2M139l, bitArray2, bitArray3);
            }
            BitArray bitArray4 = new BitArray();
            bitArray4.m23735b(bitArray2);
            m133f(mode2M139l == mode3 ? bitArray3.m23741h() : str.length(), version3M147t, mode2M139l, bitArray4);
            bitArray4.m23735b(bitArray3);
            version3M203e = version3M147t;
            bitArray = bitArray4;
            mode2 = mode2M139l;
        }
        Version3.b bVarM26374c = version3M203e.m26374c(errorCorrectionLevel);
        int iM26375d = version3M203e.m26375d() - bVarM26374c.m26382d();
        m148u(iM26375d, bitArray);
        BitArray bitArrayM145r = m145r(bitArray, version3M203e.m26375d(), iM26375d, bVarM26374c.m26381c());
        QRCode qRCode = new QRCode();
        qRCode.m213c(errorCorrectionLevel);
        qRCode.m216f(mode2);
        qRCode.m217g(version3M203e);
        int iM26373b = version3M203e.m26373b();
        ByteMatrix byteMatrix = new ByteMatrix(iM26373b, iM26373b);
        if (map != null) {
            EncodeHintType encodeHintType4 = EncodeHintType.QR_MASK_PATTERN;
            if (map.containsKey(encodeHintType4)) {
                iM138k = Integer.parseInt(map.get(encodeHintType4).toString());
                if (!QRCode.m211b(iM138k)) {
                    iM138k = -1;
                }
            } else {
                iM138k = -1;
            }
        } else {
            iM138k = -1;
        }
        if (iM138k == -1) {
            iM138k = m138k(bitArrayM145r, errorCorrectionLevel, version3M203e, byteMatrix);
        }
        qRCode.m214d(iM138k);
        MatrixUtil.m158a(bitArrayM145r, errorCorrectionLevel, version3M203e, iM138k, byteMatrix);
        qRCode.m215e(byteMatrix);
        return qRCode;
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m142o(byte[] bArr, int i9) {
        int length = bArr.length;
        int[] iArr = new int[length + i9];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = bArr[i10] & 255;
        }
        new ReedSolomonEncoder(GenericGF.f20223l).m23908b(iArr, i9);
        byte[] bArr2 = new byte[i9];
        for (int i11 = 0; i11 < i9; i11++) {
            bArr2[i11] = (byte) iArr[length + i11];
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: p */
    public static int m143p(int i9) {
        int[] iArr = f104a;
        if (i9 < iArr.length) {
            return iArr[i9];
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public static void m144q(int i9, int i10, int i11, int i12, int[] iArr, int[] iArr2) throws WriterException {
        if (i12 >= i11) {
            throw new WriterException("Block ID too large");
        }
        int i13 = i9 % i11;
        int i14 = i11 - i13;
        int i15 = i9 / i11;
        int i16 = i15 + 1;
        int i17 = i10 / i11;
        int i18 = i17 + 1;
        int i19 = i15 - i17;
        int i20 = i16 - i18;
        if (i19 != i20) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i11 != i14 + i13) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i9 != ((i17 + i19) * i14) + ((i18 + i20) * i13)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i12 < i14) {
            iArr[0] = i17;
            iArr2[0] = i19;
        } else {
            iArr[0] = i18;
            iArr2[0] = i20;
        }
    }

    /* JADX INFO: renamed from: r */
    public static BitArray m145r(BitArray bitArray, int i9, int i10, int i11) throws WriterException {
        if (bitArray.m23741h() != i10) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            m144q(i9, i10, i11, i13, iArr, iArr2);
            int i14 = iArr[0];
            byte[] bArr = new byte[i14];
            bitArray.m23742j(i12 * 8, bArr, 0, i14);
            byte[] bArrM142o = m142o(bArr, iArr2[0]);
            arrayList.add(new BlockPair(bArr, bArrM142o));
            iMax = Math.max(iMax, i14);
            iMax2 = Math.max(iMax2, bArrM142o.length);
            i12 += iArr[0];
        }
        if (i10 != i12) {
            throw new WriterException("Data bytes does not match offset");
        }
        BitArray bitArray2 = new BitArray();
        for (int i15 = 0; i15 < iMax; i15++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrM119a = ((BlockPair) it.next()).m119a();
                if (i15 < bArrM119a.length) {
                    bitArray2.m23736c(bArrM119a[i15], 8);
                }
            }
        }
        for (int i16 = 0; i16 < iMax2; i16++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrM120b = ((BlockPair) it2.next()).m120b();
                if (i16 < bArrM120b.length) {
                    bitArray2.m23736c(bArrM120b[i16], 8);
                }
            }
        }
        if (i9 == bitArray2.m23741h()) {
            return bitArray2;
        }
        throw new WriterException("Interleaving error: " + i9 + " and " + bitArray2.m23741h() + " differ.");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m146s(String str) {
        byte[] bytes = str.getBytes(StringUtils2.f20113b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9 += 2) {
            int i10 = bytes[i9] & 255;
            if ((i10 < 129 || i10 > 159) && (i10 < 224 || i10 > 235)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static Version3 m147t(ErrorCorrectionLevel errorCorrectionLevel, Mode2 mode2, BitArray bitArray, BitArray bitArray2) {
        return m140m(m136i(mode2, bitArray, bitArray2, m140m(m136i(mode2, bitArray, bitArray2, Version3.m26372e(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    /* JADX INFO: renamed from: u */
    public static void m148u(int i9, BitArray bitArray) throws WriterException {
        int i10 = i9 * 8;
        if (bitArray.m23740g() > i10) {
            throw new WriterException("data bits cannot fit in the QR Code" + bitArray.m23740g() + " > " + i10);
        }
        for (int i11 = 0; i11 < 4 && bitArray.m23740g() < i10; i11++) {
            bitArray.m23734a(false);
        }
        int iM23740g = bitArray.m23740g() & 7;
        if (iM23740g > 0) {
            while (iM23740g < 8) {
                bitArray.m23734a(false);
                iM23740g++;
            }
        }
        int iM23741h = i9 - bitArray.m23741h();
        for (int i12 = 0; i12 < iM23741h; i12++) {
            bitArray.m23736c((i12 & 1) == 0 ? 236 : 17, 8);
        }
        if (bitArray.m23740g() != i10) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    /* JADX INFO: renamed from: v */
    public static boolean m149v(int i9, Version3 version3, ErrorCorrectionLevel errorCorrectionLevel) {
        return version3.m26375d() - version3.m26374c(errorCorrectionLevel).m26382d() >= (i9 + 7) / 8;
    }
}
