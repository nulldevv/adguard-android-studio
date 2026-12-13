package p475w5;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import p395o5.BarcodeFormat;
import p395o5.EncodeHintType;
import p395o5.Writer2;
import p395o5.WriterException;
import p425r5.BitMatrix;
import p485x5.Compaction;
import p485x5.Dimensions;
import p485x5.PDF417;

/* JADX INFO: renamed from: w5.a, reason: use source file name */
/* JADX INFO: compiled from: PDF417Writer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PDF417Writer implements Writer2 {
    /* JADX INFO: renamed from: b */
    public static BitMatrix m25642b(byte[][] bArr, int i9) {
        int i10 = i9 * 2;
        BitMatrix bitMatrix = new BitMatrix(bArr[0].length + i10, bArr.length + i10);
        bitMatrix.m23745b();
        int iM23748e = (bitMatrix.m23748e() - i9) - 1;
        int i11 = 0;
        while (i11 < bArr.length) {
            byte[] bArr2 = bArr[i11];
            for (int i12 = 0; i12 < bArr[0].length; i12++) {
                if (bArr2[i12] == 1) {
                    bitMatrix.m23750g(i12 + i9, iM23748e);
                }
            }
            i11++;
            iM23748e--;
        }
        return bitMatrix;
    }

    /* JADX INFO: renamed from: c */
    public static BitMatrix m25643c(PDF417 pdf417, String str, int i9, int i10, int i11, int i12, boolean z9) throws WriterException {
        boolean z10;
        pdf417.m25760e(str, i9, z9);
        byte[][] bArrM25746b = pdf417.m25761f().m25746b(1, 4);
        if ((i11 > i10) != (bArrM25746b[0].length < bArrM25746b.length)) {
            bArrM25746b = m25644d(bArrM25746b);
            z10 = true;
        } else {
            z10 = false;
        }
        int iMin = Math.min(i10 / bArrM25746b[0].length, i11 / bArrM25746b.length);
        if (iMin <= 1) {
            return m25642b(bArrM25746b, i12);
        }
        byte[][] bArrM25746b2 = pdf417.m25761f().m25746b(iMin, iMin * 4);
        if (z10) {
            bArrM25746b2 = m25644d(bArrM25746b2);
        }
        return m25642b(bArrM25746b2, i12);
    }

    /* JADX INFO: renamed from: d */
    public static byte[][] m25644d(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i9 = 0; i9 < bArr.length; i9++) {
            int length = (bArr.length - i9) - 1;
            for (int i10 = 0; i10 < bArr[0].length; i10++) {
                bArr2[i10][length] = bArr[i9][i10];
            }
        }
        return bArr2;
    }

    @Override // p395o5.Writer2
    /* JADX INFO: renamed from: a */
    public BitMatrix mo22642a(String str, BarcodeFormat barcodeFormat, int i9, int i10, Map<EncodeHintType, ?> map) {
        if (barcodeFormat != BarcodeFormat.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got " + barcodeFormat);
        }
        PDF417 pdf417 = new PDF417();
        boolean z9 = false;
        int i11 = 30;
        int i12 = 2;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.PDF417_COMPACT;
            if (map.containsKey(encodeHintType)) {
                pdf417.m25762h(Boolean.parseBoolean(map.get(encodeHintType).toString()));
            }
            EncodeHintType encodeHintType2 = EncodeHintType.PDF417_COMPACTION;
            if (map.containsKey(encodeHintType2)) {
                pdf417.m25763i(Compaction.valueOf(map.get(encodeHintType2).toString()));
            }
            EncodeHintType encodeHintType3 = EncodeHintType.PDF417_DIMENSIONS;
            if (map.containsKey(encodeHintType3)) {
                Dimensions dimensions = (Dimensions) map.get(encodeHintType3);
                pdf417.m25764j(dimensions.m25751a(), dimensions.m25753c(), dimensions.m25752b(), dimensions.m25754d());
            }
            EncodeHintType encodeHintType4 = EncodeHintType.MARGIN;
            i11 = map.containsKey(encodeHintType4) ? Integer.parseInt(map.get(encodeHintType4).toString()) : 30;
            EncodeHintType encodeHintType5 = EncodeHintType.ERROR_CORRECTION;
            i12 = map.containsKey(encodeHintType5) ? Integer.parseInt(map.get(encodeHintType5).toString()) : 2;
            EncodeHintType encodeHintType6 = EncodeHintType.CHARACTER_SET;
            if (map.containsKey(encodeHintType6)) {
                pdf417.m25765k(Charset.forName(map.get(encodeHintType6).toString()));
            }
            EncodeHintType encodeHintType7 = EncodeHintType.PDF417_AUTO_ECI;
            if (map.containsKey(encodeHintType7) && Boolean.parseBoolean(map.get(encodeHintType7).toString())) {
                z9 = true;
            }
        }
        return m25643c(pdf417, str, i12, i9, i10, i11, z9);
    }
}
