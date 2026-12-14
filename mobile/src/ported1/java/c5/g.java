package c5;

/** R8$$SyntheticClass */
public final class g implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final long a;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer b;
    public final float c;
    public final float d;
    public final android.widget.FrameLayout e;
    public final android.widget.FrameLayout f;
    public final int g;

    public g(long value, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer, float value2, float value3, android.widget.FrameLayout frameLayout, android.widget.FrameLayout frameLayout2, int value4) {
        this.a = value;
        this.b = storiesPagerContainer;
        this.c = value2;
        this.d = value3;
        this.e = frameLayout;
        this.f = frameLayout2;
        this.g = value4;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        long value = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = this.b;
        float value2 = this.c;
        float value3 = this.d;
        android.widget.FrameLayout frameLayout = this.e;
        android.widget.FrameLayout frameLayout2 = this.f;
        int value4 = this.g;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.b(value, storiesPagerContainer, value2, value3, frameLayout, frameLayout2, value4, valueAnimator);
    }
}
