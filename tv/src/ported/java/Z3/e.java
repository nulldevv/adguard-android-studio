package Z3;

/** R8$$SyntheticClass */
public final class e implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final long a;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer b;
    public final android.widget.FrameLayout c;
    public final float d;
    public final float e;
    public final float f;

    public e(long value, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer, android.widget.FrameLayout frameLayout, float value2, float value3, float value4) {
        this.a = value;
        this.b = storiesPagerContainer;
        this.c = frameLayout;
        this.d = value2;
        this.e = value3;
        this.f = value4;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        long value = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = this.b;
        android.widget.FrameLayout frameLayout = this.c;
        float value2 = this.d;
        float value3 = this.e;
        float value4 = this.f;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.a(value, storiesPagerContainer, frameLayout, value2, value3, value4, valueAnimator);
    }
}
