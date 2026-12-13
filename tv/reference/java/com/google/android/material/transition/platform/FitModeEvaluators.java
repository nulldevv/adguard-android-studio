package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(21)
class FitModeEvaluators {
    private static final FitModeEvaluator WIDTH = new FitModeEvaluator() { // from class: com.google.android.material.transition.platform.FitModeEvaluators.1
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public void applyMask(RectF rectF, float f9, FitModeResult fitModeResult) {
            rectF.bottom -= Math.abs(fitModeResult.currentEndHeight - fitModeResult.currentStartHeight) * f9;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public FitModeResult evaluate(float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
            float fLerp = TransitionUtils.lerp(f12, f14, f10, f11, f9, true);
            float f16 = fLerp / f12;
            float f17 = fLerp / f14;
            return new FitModeResult(f16, f17, fLerp, f13 * f16, fLerp, f15 * f17);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public boolean shouldMaskStartBounds(FitModeResult fitModeResult) {
            return fitModeResult.currentStartHeight > fitModeResult.currentEndHeight;
        }
    };
    private static final FitModeEvaluator HEIGHT = new FitModeEvaluator() { // from class: com.google.android.material.transition.platform.FitModeEvaluators.2
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public void applyMask(RectF rectF, float f9, FitModeResult fitModeResult) {
            float fAbs = (Math.abs(fitModeResult.currentEndWidth - fitModeResult.currentStartWidth) / 2.0f) * f9;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public FitModeResult evaluate(float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
            float fLerp = TransitionUtils.lerp(f13, f15, f10, f11, f9, true);
            float f16 = fLerp / f13;
            float f17 = fLerp / f15;
            return new FitModeResult(f16, f17, f12 * f16, fLerp, f14 * f17, fLerp);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public boolean shouldMaskStartBounds(FitModeResult fitModeResult) {
            return fitModeResult.currentStartWidth > fitModeResult.currentEndWidth;
        }
    };

    private FitModeEvaluators() {
    }

    public static FitModeEvaluator get(int i9, boolean z9, RectF rectF, RectF rectF2) {
        if (i9 == 0) {
            return shouldAutoFitToWidth(z9, rectF, rectF2) ? WIDTH : HEIGHT;
        }
        if (i9 == 1) {
            return WIDTH;
        }
        if (i9 == 2) {
            return HEIGHT;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i9);
    }

    private static boolean shouldAutoFitToWidth(boolean z9, RectF rectF, RectF rectF2) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fWidth2 = rectF2.width();
        float fHeight2 = rectF2.height();
        float f9 = (fHeight2 * fWidth) / fWidth2;
        float f10 = (fWidth2 * fHeight) / fWidth;
        if (z9) {
            if (f9 < fHeight) {
                return false;
            }
        } else if (f10 < fHeight2) {
            return false;
        }
        return true;
    }
}
