package p495y5;

import java.util.Map;
import p006A5.ByteMatrix;
import p006A5.Encoder2;
import p006A5.QRCode;
import p395o5.BarcodeFormat;
import p395o5.EncodeHintType;
import p395o5.Writer2;
import p425r5.BitMatrix;
import p505z5.ErrorCorrectionLevel;

/* JADX INFO: renamed from: y5.a, reason: use source file name */
/* JADX INFO: compiled from: QRCodeWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class QRCodeWriter implements Writer2 {
    /* JADX INFO: renamed from: b */
    public static BitMatrix m26203b(QRCode qRCode, int i9, int i10, int i11) {
        ByteMatrix byteMatrixM212a = qRCode.m212a();
        if (byteMatrixM212a == null) {
            throw new IllegalStateException();
        }
        int iM125e = byteMatrixM212a.m125e();
        int iM124d = byteMatrixM212a.m124d();
        int i12 = i11 * 2;
        int i13 = iM125e + i12;
        int i14 = i12 + iM124d;
        int iMax = Math.max(i9, i13);
        int iMax2 = Math.max(i10, i14);
        int iMin = Math.min(iMax / i13, iMax2 / i14);
        int i15 = (iMax - (iM125e * iMin)) / 2;
        int i16 = (iMax2 - (iM124d * iMin)) / 2;
        BitMatrix bitMatrix = new BitMatrix(iMax, iMax2);
        int i17 = 0;
        while (i17 < iM124d) {
            int i18 = 0;
            int i19 = i15;
            while (i18 < iM125e) {
                if (byteMatrixM212a.m122b(i18, i17) == 1) {
                    bitMatrix.m23751h(i19, i16, iMin, iMin);
                }
                i18++;
                i19 += iMin;
            }
            i17++;
            i16 += iMin;
        }
        return bitMatrix;
    }

    @Override // p395o5.Writer2
    /* JADX INFO: renamed from: a */
    public BitMatrix mo22642a(String str, BarcodeFormat barcodeFormat, int i9, int i10, Map<EncodeHintType, ?> map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + barcodeFormat);
        }
        if (i9 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i9 + 'x' + i10);
        }
        ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
        int i11 = 4;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
            if (map.containsKey(encodeHintType)) {
                errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
            }
            EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
            if (map.containsKey(encodeHintType2)) {
                i11 = Integer.parseInt(map.get(encodeHintType2).toString());
            }
        }
        return m26203b(Encoder2.m141n(str, errorCorrectionLevelValueOf, map), i9, i10, i11);
    }
}
