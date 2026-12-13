package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class CorePalette {

    /* JADX INFO: renamed from: a1 */
    public TonalPalette f11611a1;

    /* JADX INFO: renamed from: a2 */
    public TonalPalette f11612a2;

    /* JADX INFO: renamed from: a3 */
    public TonalPalette f11613a3;
    public TonalPalette error;

    /* JADX INFO: renamed from: n1 */
    public TonalPalette f11614n1;

    /* JADX INFO: renamed from: n2 */
    public TonalPalette f11615n2;

    private CorePalette(int i9, boolean z9) {
        Hct hctFromInt = Hct.fromInt(i9);
        double hue = hctFromInt.getHue();
        double chroma = hctFromInt.getChroma();
        if (z9) {
            this.f11611a1 = TonalPalette.fromHueAndChroma(hue, chroma);
            this.f11612a2 = TonalPalette.fromHueAndChroma(hue, chroma / 3.0d);
            this.f11613a3 = TonalPalette.fromHueAndChroma(60.0d + hue, chroma / 2.0d);
            this.f11614n1 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 12.0d, 4.0d));
            this.f11615n2 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 6.0d, 8.0d));
        } else {
            this.f11611a1 = TonalPalette.fromHueAndChroma(hue, Math.max(48.0d, chroma));
            this.f11612a2 = TonalPalette.fromHueAndChroma(hue, 16.0d);
            this.f11613a3 = TonalPalette.fromHueAndChroma(60.0d + hue, 24.0d);
            this.f11614n1 = TonalPalette.fromHueAndChroma(hue, 4.0d);
            this.f11615n2 = TonalPalette.fromHueAndChroma(hue, 8.0d);
        }
        this.error = TonalPalette.fromHueAndChroma(25.0d, 84.0d);
    }

    public static CorePalette contentOf(int i9) {
        return new CorePalette(i9, true);
    }

    /* JADX INFO: renamed from: of */
    public static CorePalette m12744of(int i9) {
        return new CorePalette(i9, false);
    }
}
