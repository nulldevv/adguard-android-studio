package N4;

/** RVFastScroller.kt */
public final class N$d implements android.animation.ValueAnimator.AnimatorUpdateListener {
    public final N4.N a;

    public N$d(N4.N item) {
        this.a = item;
    }

    public void onAnimationUpdate(android.animation.ValueAnimator a) {
        kotlin.jvm.internal.p.g((Object) a, "a");
        N4.N item = this.a;
        Object object = a.getAnimatedValue();
        kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type kotlin.Float");
        Float item2 = (Float) object;
        float value = item2.floatValue();
        N4.N.f(item, value);
        N4.N item3 = this.a;
        N4.N.e(item3);
    }
}
