package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat;
import androidx.core.view.WindowInsetsAnimationCompat$Callback;
import androidx.core.view.WindowInsetsCompat$Type;
import com.google.android.material.animation.AnimationUtils;
import java.util.List;

class InsetsAnimationCallback extends WindowInsetsAnimationCompat$Callback {
    private int startTranslationY;
    private int startY;
    private final int[] tmpLocation = new int[2];
    private final View view;

    public InsetsAnimationCallback(View view) {
        super(0);
        this.view = view;
    }

    public void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.view.setTranslationY(0.0F);
    }

    public void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.view.getLocationOnScreen(this.tmpLocation);
        this.startY = this.tmpLocation[1];
    }

    public WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List list) {
        for (Object elementOfvar5 : list) {
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) elementOfvar5;
            if ((windowInsetsAnimationCompat.getTypeMask() & WindowInsetsCompat$Type.ime()) != 0) {
                float amount = AnimationUtils.lerp(this.startTranslationY, 0, windowInsetsAnimationCompat.getInterpolatedFraction());
                this.view.setTranslationY(amount);
                break;
            }
        }

        return windowInsetsCompat;
    }

    public WindowInsetsAnimationCompat$BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat$BoundsCompat boundsCompat) {
        this.view.getLocationOnScreen(this.tmpLocation);
        int number = this.tmpLocation[1];
        number = this.startY - number;
        this.startTranslationY = number;
        this.view.setTranslationY(number);
        return boundsCompat;
    }
}
