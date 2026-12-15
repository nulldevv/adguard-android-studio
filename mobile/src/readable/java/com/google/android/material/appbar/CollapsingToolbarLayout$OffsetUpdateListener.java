package com.google.android.material.appbar;

import android.view.View;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener;
import com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams;
import com.google.android.material.internal.CollapsingTextHelper;

/** CollapsingToolbarLayout.java */
class CollapsingToolbarLayout$OffsetUpdateListener implements AppBarLayout$OnOffsetChangedListener {
    final CollapsingToolbarLayout this$0;

    public CollapsingToolbarLayout$OffsetUpdateListener(CollapsingToolbarLayout this$0) {
        this.this$0 = this$0;
    }

    public void onOffsetChanged(AppBarLayout appBarLayout, int number) {
        CollapsingToolbarLayout collapsingToolbarLayout = this.this$0;
        collapsingToolbarLayout.currentOffset = number;
        WindowInsetsCompat windowInsetsCompat = collapsingToolbarLayout.lastInsets;
        int systemWindowInsetTop;
        if (windowInsetsCompat != null) {
            systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
        } else {
            systemWindowInsetTop = 0;
        }

        int childCount = this.this$0.getChildCount();

        for (int index = 0; index < childCount; index++) {
            View childAt = this.this$0.getChildAt(index);
            CollapsingToolbarLayout$LayoutParams layoutParams = (CollapsingToolbarLayout$LayoutParams)childAt.getLayoutParams();
            ViewOffsetHelper viewOffsetHelper = CollapsingToolbarLayout.getViewOffsetHelper(childAt);
            int number2 = layoutParams.collapseMode;
            if (number2 != 1) {
                if (number2 == 2) {
                    viewOffsetHelper.setTopAndBottomOffset(Math.round(-number * layoutParams.parallaxMult));
                }
            } else {
                viewOffsetHelper.setTopAndBottomOffset(MathUtils.clamp(-number, 0, this.this$0.getMaxOffsetForPinChild(childAt)));
            }
        }

        this.this$0.updateScrimVisibility();
        CollapsingToolbarLayout collapsingToolbarLayout2 = this.this$0;
        if (collapsingToolbarLayout2.statusBarScrim != null && systemWindowInsetTop > 0) {
            ViewCompat.postInvalidateOnAnimation(collapsingToolbarLayout2);
        }

        int height = this.this$0.getHeight();
        systemWindowInsetTop = height - ViewCompat.getMinimumHeight(this.this$0) - systemWindowInsetTop;
        childCount = this.this$0.getScrimVisibleHeightTrigger();
        CollapsingTextHelper collapsingTextHelper = this.this$0.collapsingTextHelper;
        float amount = height - childCount;
        float amount2 = systemWindowInsetTop;
        collapsingTextHelper.setFadeModeStartFraction(Math.min(1.0F, amount / amount2));
        CollapsingToolbarLayout collapsingToolbarLayout3 = this.this$0;
        collapsingToolbarLayout3.collapsingTextHelper.setCurrentOffsetY(collapsingToolbarLayout3.currentOffset + systemWindowInsetTop);
        this.this$0.collapsingTextHelper.setExpansionFraction(Math.abs(number) / amount2);
    }
}
