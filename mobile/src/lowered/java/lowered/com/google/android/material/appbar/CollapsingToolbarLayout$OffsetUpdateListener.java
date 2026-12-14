package lowered.com.google.android.material.appbar;

/** com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener */
public final class CollapsingToolbarLayout$OffsetUpdateListener {
    /** Lcom/google/android/material/appbar/CollapsingToolbarLayout; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/appbar/CollapsingToolbarLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onOffsetChanged(Lcom/google/android/material/appbar/AppBarLayout;I)V */
    public static void onOffsetChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) arg1).currentOffset = arg2;
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) arg1).lastInsets;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetTop();
                    block = 3; continue;
                case 2:
                    iA1 = i0;
                case 3:
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    i1 = ((api.android.view.ViewGroup) o1).getChildCount();
                    i2 = i0;
                case 4:
                    if (i2 >= i1) { block = 11; continue; }
                case 5:
                    o3 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    o3 = ((api.android.view.ViewGroup) o3).getChildAt(i2);
                    o4 = ((api.android.view.View) o3).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams.class);
                    o5 = api.com.google.android.material.appbar.CollapsingToolbarLayout.getViewOffsetHelper(o3);
                    i6 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams) o4).collapseMode;
                    i7 = 1;
                    if (i6 == i7) { block = 9; continue; }
                case 6:
                    i3 = 2;
                    if (i6 == i3) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i3 = -arg2;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.appbar.CollapsingToolbarLayout$LayoutParams) o4).parallaxMult);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    ((api.com.google.android.material.appbar.ViewOffsetHelper) o5).setTopAndBottomOffset(i3);
                    block = 10; continue;
                case 9:
                    i4 = -arg2;
                    o6 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    i3 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) o6).getMaxOffsetForPinChild(o3);
                    i3 = api.androidx.core.math.MathUtils.clamp(i4, i0, i3);
                    ((api.com.google.android.material.appbar.ViewOffsetHelper) o5).setTopAndBottomOffset(i3);
                case 10:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 11:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    ((api.com.google.android.material.appbar.CollapsingToolbarLayout) o0).updateScrimVisibility();
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) o0).statusBarScrim;
                    if (o1 == null) { block = 14; continue; }
                case 12:
                    if (iA1 <= 0) { block = 14; continue; }
                case 13:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(o0);
                case 14:
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    i0 = ((api.android.view.View) o0).getHeight();
                    o1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    i1 = api.androidx.core.view.ViewCompat.getMinimumHeight(o1);
                    i1 = i0 - i1;
                    i1 = i1 - iA1;
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    iA1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) arg1).getScrimVisibleHeightTrigger();
                    i0 = i0 - iA1;
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) arg1).collapsingTextHelper;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    i3 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0)));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) arg1).setFadeModeStartFraction(Float.intBitsToFloat(i0));
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    o0 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) arg1).collapsingTextHelper;
                    iA1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) arg1).currentOffset;
                    iA1 = iA1 + i1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) o0).setCurrentOffsetY(iA1);
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout$OffsetUpdateListener) self).this$0;
                    arg1 = ((api.com.google.android.material.appbar.CollapsingToolbarLayout) arg1).collapsingTextHelper;
                    arg2 = api.java.lang.Math.abs(arg2);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(i2));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) arg1).setExpansionFraction(Float.intBitsToFloat(arg2));
                    return;
            }
        }
    }
}
