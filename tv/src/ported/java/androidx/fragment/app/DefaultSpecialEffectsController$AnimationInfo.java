package androidx.fragment.app;

/** DefaultSpecialEffectsController.kt */
final class DefaultSpecialEffectsController$AnimationInfo extends androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo {
    private androidx.fragment.app.FragmentAnim$AnimationOrAnimator animation;
    private boolean isAnimLoaded;
    private final boolean isPop;

    public DefaultSpecialEffectsController$AnimationInfo(androidx.fragment.app.SpecialEffectsController$Operation operation, androidx.core.os.CancellationSignal signal, boolean flag) {
        super(operation, signal);
        kotlin.jvm.internal.p.f((Object) operation, "operation");
        kotlin.jvm.internal.p.f((Object) signal, "signal");
        this.isPop = flag;
    }

    public final androidx.fragment.app.FragmentAnim$AnimationOrAnimator getAnimation(android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        boolean flag = this.isAnimLoaded;
        if (!flag) {
            androidx.fragment.app.SpecialEffectsController$Operation operation = this.getOperation();
            androidx.fragment.app.Fragment fragment = operation.getFragment();
            androidx.fragment.app.SpecialEffectsController$Operation operation2 = this.getOperation();
            androidx.fragment.app.SpecialEffectsController$Operation$State state = operation2.getFinalState();
            androidx.fragment.app.SpecialEffectsController$Operation$State state2 = androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
            if (state != state2) {
                boolean flag2 = this.isPop;
                androidx.fragment.app.FragmentAnim$AnimationOrAnimator animationOrAnimator = androidx.fragment.app.FragmentAnim.loadAnimation(context, fragment, false, flag2);
                this.animation = animationOrAnimator;
                this.isAnimLoaded = true;
                return animationOrAnimator;
            }
            boolean flag3 = this.isPop;
            androidx.fragment.app.FragmentAnim$AnimationOrAnimator animationOrAnimator2 = androidx.fragment.app.FragmentAnim.loadAnimation(context, fragment, true, flag3);
            this.animation = animationOrAnimator2;
            this.isAnimLoaded = true;
            return animationOrAnimator2;
        }
        androidx.fragment.app.FragmentAnim$AnimationOrAnimator animationOrAnimator3 = this.animation;
        return animationOrAnimator3;
    }
}
