package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class CorePalette {

    /* JADX INFO: renamed from: a1 */
    public TonalPalette f25998a1;

    /* JADX INFO: renamed from: a2 */
    public TonalPalette f25999a2;

    /* JADX INFO: renamed from: a3 */
    public TonalPalette f26000a3;
    public TonalPalette error;

    /* JADX INFO: renamed from: n1 */
    public TonalPalette f26001n1;

    /* JADX INFO: renamed from: n2 */
    public TonalPalette f26002n2;

    private CorePalette(int i10, boolean z9) {
        Hct hctFromInt = Hct.fromInt(i10);
        double hue = hctFromInt.getHue();
        double chroma = hctFromInt.getChroma();
        if (z9) {
            this.f25998a1 = TonalPalette.fromHueAndChroma(hue, chroma);
            this.f25999a2 = TonalPalette.fromHueAndChroma(hue, chroma / 3.0d);
            this.f26000a3 = TonalPalette.fromHueAndChroma(60.0d + hue, chroma / 2.0d);
            this.f26001n1 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 12.0d, 4.0d));
            this.f26002n2 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 6.0d, 8.0d));
        } else {
            this.f25998a1 = TonalPalette.fromHueAndChroma(hue, Math.max(48.0d, chroma));
            this.f25999a2 = TonalPalette.fromHueAndChroma(hue, 16.0d);
            this.f26000a3 = TonalPalette.fromHueAndChroma(60.0d + hue, 24.0d);
            this.f26001n1 = TonalPalette.fromHueAndChroma(hue, 4.0d);
            this.f26002n2 = TonalPalette.fromHueAndChroma(hue, 8.0d);
        }
        this.error = TonalPalette.fromHueAndChroma(25.0d, 84.0d);
    }

    public static CorePalette contentOf(int i10) {
        return new CorePalette(i10, true);
    }

    /* JADX INFO: renamed from: of */
    public static CorePalette m24723of(int i10) {
        return new CorePalette(i10, false);
    }
}
