package p465v5;

import java.util.Map;
import p395o5.BarcodeFormat;
import p395o5.EncodeHintType;
import p395o5.Writer2;
import p425r5.BitMatrix;

/* JADX INFO: renamed from: v5.p, reason: use source file name */
/* JADX INFO: compiled from: UPCAWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class UPCAWriter implements Writer2 {

    /* JADX INFO: renamed from: a */
    public final EAN13Writer f21134a = new EAN13Writer();

    @Override // p395o5.Writer2
    /* JADX INFO: renamed from: a */
    public BitMatrix mo22642a(String str, BarcodeFormat barcodeFormat, int i9, int i10, Map<EncodeHintType, ?> map) {
        if (barcodeFormat != BarcodeFormat.UPC_A) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got " + barcodeFormat);
        }
        return this.f21134a.mo22642a('0' + str, BarcodeFormat.EAN_13, i9, i10, map);
    }
}
