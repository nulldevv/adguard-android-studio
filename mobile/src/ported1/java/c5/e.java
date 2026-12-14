package c5;

/** R8$$SyntheticClass */
public final class e implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final long a;
    public final com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public e(long value, com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer, float value2, float value3, float value4, float value5) {
        this.a = value;
        this.b = storiesPagerContainer;
        this.c = value2;
        this.d = value3;
        this.e = value4;
        this.f = value5;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        long value = this.a;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer storiesPagerContainer = this.b;
        float value2 = this.c;
        float value3 = this.d;
        float value4 = this.e;
        float value5 = this.f;
        com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.d(value, storiesPagerContainer, value2, value3, value4, value5, valueAnimator);
    }
}
