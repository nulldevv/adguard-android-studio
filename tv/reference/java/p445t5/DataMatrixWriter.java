package p445t5;

import java.nio.charset.Charset;
import java.util.Map;
import p006A5.ByteMatrix;
import p395o5.BarcodeFormat;
import p395o5.Dimension2;
import p395o5.EncodeHintType;
import p395o5.Writer2;
import p425r5.BitMatrix;
import p455u5.DefaultPlacement;
import p455u5.ErrorCorrection;
import p455u5.HighLevelEncoder2;
import p455u5.MinimalEncoder2;
import p455u5.SymbolInfo;
import p455u5.SymbolShapeHint;

/* JADX INFO: renamed from: t5.a, reason: use source file name */
/* JADX INFO: compiled from: DataMatrixWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DataMatrixWriter implements Writer2 {
    /* JADX INFO: renamed from: b */
    public static BitMatrix m24780b(ByteMatrix byteMatrix, int i9, int i10) {
        BitMatrix bitMatrix;
        int iM125e = byteMatrix.m125e();
        int iM124d = byteMatrix.m124d();
        int iMax = Math.max(i9, iM125e);
        int iMax2 = Math.max(i10, iM124d);
        int iMin = Math.min(iMax / iM125e, iMax2 / iM124d);
        int i11 = (iMax - (iM125e * iMin)) / 2;
        int i12 = (iMax2 - (iM124d * iMin)) / 2;
        if (i10 < iM124d || i9 < iM125e) {
            bitMatrix = new BitMatrix(iM125e, iM124d);
            i11 = 0;
            i12 = 0;
        } else {
            bitMatrix = new BitMatrix(i9, i10);
        }
        bitMatrix.m23745b();
        int i13 = 0;
        while (i13 < iM124d) {
            int i14 = i11;
            int i15 = 0;
            while (i15 < iM125e) {
                if (byteMatrix.m122b(i15, i13) == 1) {
                    bitMatrix.m23751h(i14, i12, iMin, iMin);
                }
                i15++;
                i14 += iMin;
            }
            i13++;
            i12 += iMin;
        }
        return bitMatrix;
    }

    /* JADX INFO: renamed from: c */
    public static BitMatrix m24781c(DefaultPlacement defaultPlacement, SymbolInfo symbolInfo, int i9, int i10) {
        int iM25248h = symbolInfo.m25248h();
        int iM25247g = symbolInfo.m25247g();
        ByteMatrix byteMatrix = new ByteMatrix(symbolInfo.m25250j(), symbolInfo.m25249i());
        int i11 = 0;
        for (int i12 = 0; i12 < iM25247g; i12++) {
            if (i12 % symbolInfo.f21004e == 0) {
                int i13 = 0;
                for (int i14 = 0; i14 < symbolInfo.m25250j(); i14++) {
                    byteMatrix.m127g(i13, i11, i14 % 2 == 0);
                    i13++;
                }
                i11++;
            }
            int i15 = 0;
            for (int i16 = 0; i16 < iM25248h; i16++) {
                if (i16 % symbolInfo.f21003d == 0) {
                    byteMatrix.m127g(i15, i11, true);
                    i15++;
                }
                byteMatrix.m127g(i15, i11, defaultPlacement.m25145e(i16, i12));
                int i17 = i15 + 1;
                int i18 = symbolInfo.f21003d;
                if (i16 % i18 == i18 - 1) {
                    byteMatrix.m127g(i17, i11, i12 % 2 == 0);
                    i15 += 2;
                } else {
                    i15 = i17;
                }
            }
            int i19 = i11 + 1;
            int i20 = symbolInfo.f21004e;
            if (i12 % i20 == i20 - 1) {
                int i21 = 0;
                for (int i22 = 0; i22 < symbolInfo.m25250j(); i22++) {
                    byteMatrix.m127g(i21, i19, true);
                    i21++;
                }
                i11 += 2;
            } else {
                i11 = i19;
            }
        }
        return m24780b(byteMatrix, i9, i10);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    @Override // p395o5.Writer2
    /* JADX INFO: renamed from: a */
    public BitMatrix mo22642a(String str, BarcodeFormat barcodeFormat, int i9, int i10, Map<EncodeHintType, ?> map) {
        Dimension2 dimension2;
        Dimension2 dimension3;
        String strM25177b;
        EncodeHintType encodeHintType;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (barcodeFormat != BarcodeFormat.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + barcodeFormat);
        }
        if (i9 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i9 + 'x' + i10);
        }
        SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
        if (map != null) {
            SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
            if (symbolShapeHint2 != null) {
                symbolShapeHint = symbolShapeHint2;
            }
            dimension2 = (Dimension2) map.get(EncodeHintType.MIN_SIZE);
            if (dimension2 == null) {
                dimension2 = null;
            }
            dimension3 = (Dimension2) map.get(EncodeHintType.MAX_SIZE);
            if (dimension3 == null) {
                dimension3 = null;
            }
        } else {
            dimension2 = null;
            dimension3 = null;
        }
        boolean z9 = false;
        if (map != null) {
            EncodeHintType encodeHintType2 = EncodeHintType.DATA_MATRIX_COMPACT;
            if (map.containsKey(encodeHintType2) && Boolean.parseBoolean(map.get(encodeHintType2).toString())) {
                EncodeHintType encodeHintType3 = EncodeHintType.GS1_FORMAT;
                if (map.containsKey(encodeHintType3) && Boolean.parseBoolean(map.get(encodeHintType3).toString())) {
                    z9 = true;
                }
                EncodeHintType encodeHintType4 = EncodeHintType.CHARACTER_SET;
                strM25177b = MinimalEncoder2.m25201h(str, map.containsKey(encodeHintType4) ? Charset.forName(map.get(encodeHintType4).toString()) : null, z9 ? 29 : -1, symbolShapeHint);
            } else {
                if (map != null) {
                    encodeHintType = EncodeHintType.FORCE_C40;
                    if (map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString())) {
                        z9 = true;
                    }
                }
                strM25177b = HighLevelEncoder2.m25177b(str, symbolShapeHint, dimension2, dimension3, z9);
            }
        } else {
            if (map != null) {
                encodeHintType = EncodeHintType.FORCE_C40;
                if (map.containsKey(encodeHintType)) {
                    z9 = true;
                }
            }
            strM25177b = HighLevelEncoder2.m25177b(str, symbolShapeHint, dimension2, dimension3, z9);
        }
        SymbolInfo symbolInfoM25242l = SymbolInfo.m25242l(strM25177b.length(), symbolShapeHint, dimension2, dimension3, true);
        DefaultPlacement defaultPlacement = new DefaultPlacement(ErrorCorrection.m25175b(strM25177b, symbolInfoM25242l), symbolInfoM25242l.m25248h(), symbolInfoM25242l.m25247g());
        defaultPlacement.m25148h();
        return m24781c(defaultPlacement, symbolInfoM25242l, i9, i10);
    }
}
