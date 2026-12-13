package p405p5;

import java.nio.charset.Charset;
import java.util.Map;
import p395o5.BarcodeFormat;
import p395o5.EncodeHintType;
import p395o5.Writer2;
import p415q5.AztecCode;
import p415q5.Encoder3;
import p425r5.BitMatrix;

/* JADX INFO: renamed from: p5.a, reason: use source file name */
/* JADX INFO: compiled from: AztecWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AztecWriter implements Writer2 {
    /* JADX INFO: renamed from: b */
    public static BitMatrix m23188b(String str, BarcodeFormat barcodeFormat, int i9, int i10, Charset charset, int i11, int i12) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return m23189c(Encoder3.m23508d(str, i11, i12, charset), i9, i10);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + barcodeFormat);
    }

    /* JADX INFO: renamed from: c */
    public static BitMatrix m23189c(AztecCode aztecCode, int i9, int i10) {
        BitMatrix bitMatrixM23498a = aztecCode.m23498a();
        if (bitMatrixM23498a == null) {
            throw new IllegalStateException();
        }
        int iM23749f = bitMatrixM23498a.m23749f();
        int iM23748e = bitMatrixM23498a.m23748e();
        int iMax = Math.max(i9, iM23749f);
        int iMax2 = Math.max(i10, iM23748e);
        int iMin = Math.min(iMax / iM23749f, iMax2 / iM23748e);
        int i11 = (iMax - (iM23749f * iMin)) / 2;
        int i12 = (iMax2 - (iM23748e * iMin)) / 2;
        BitMatrix bitMatrix = new BitMatrix(iMax, iMax2);
        int i13 = 0;
        while (i13 < iM23748e) {
            int i14 = 0;
            int i15 = i11;
            while (i14 < iM23749f) {
                if (bitMatrixM23498a.m23747d(i14, i13)) {
                    bitMatrix.m23751h(i15, i12, iMin, iMin);
                }
                i14++;
                i15 += iMin;
            }
            i13++;
            i12 += iMin;
        }
        return bitMatrix;
    }

    @Override // p395o5.Writer2
    /* JADX INFO: renamed from: a */
    public BitMatrix mo22642a(String str, BarcodeFormat barcodeFormat, int i9, int i10, Map<EncodeHintType, ?> map) {
        Charset charsetForName = null;
        int i11 = 33;
        int i12 = 0;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.CHARACTER_SET;
            charsetForName = map.containsKey(encodeHintType) ? Charset.forName(map.get(encodeHintType).toString()) : null;
            EncodeHintType encodeHintType2 = EncodeHintType.ERROR_CORRECTION;
            i11 = map.containsKey(encodeHintType2) ? Integer.parseInt(map.get(encodeHintType2).toString()) : 33;
            EncodeHintType encodeHintType3 = EncodeHintType.AZTEC_LAYERS;
            if (map.containsKey(encodeHintType3)) {
                i12 = Integer.parseInt(map.get(encodeHintType3).toString());
            }
        }
        return m23188b(str, barcodeFormat, i9, i10, charsetForName, i11, i12);
    }
}
