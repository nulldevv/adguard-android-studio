package androidx.fragment.app;

/** DefaultSpecialEffectsController.kt */
public final class DefaultSpecialEffectsController$startAnimations$3 implements android.view.animation.Animation.AnimationListener {
    final androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo $animationInfo;
    final androidx.fragment.app.SpecialEffectsController$Operation $operation;
    final android.view.View $viewToAnimate;
    final androidx.fragment.app.DefaultSpecialEffectsController this$0;

    public DefaultSpecialEffectsController$startAnimations$3(androidx.fragment.app.SpecialEffectsController$Operation operation, androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController, android.view.View view, androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo animationInfo) {
        this.$operation = operation;
        this.this$0 = defaultSpecialEffectsController;
        this.$viewToAnimate = view;
        this.$animationInfo = animationInfo;
    }

    public static void a(androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController, android.view.View view, androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo animationInfo) {
        androidx.fragment.app.DefaultSpecialEffectsController$startAnimations$3.onAnimationEnd$lambda$0(defaultSpecialEffectsController, view, animationInfo);
    }

    private static final void onAnimationEnd$lambda$0(androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController, android.view.View view, androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo animationInfo) {
        kotlin.jvm.internal.p.f((Object) defaultSpecialEffectsController, "this$0");
        kotlin.jvm.internal.p.f((Object) animationInfo, "$animationInfo");
        android.view.ViewGroup viewGroup = ((androidx.fragment.app.SpecialEffectsController) defaultSpecialEffectsController).getContainer();
        viewGroup.endViewTransition(view);
        ((androidx.fragment.app.DefaultSpecialEffectsController$SpecialEffectsInfo) animationInfo).completeSpecialEffect();
    }

    public void onAnimationEnd(android.view.animation.Animation animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
        androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController = this.this$0;
        android.view.ViewGroup viewGroup = ((androidx.fragment.app.SpecialEffectsController) defaultSpecialEffectsController).getContainer();
        androidx.fragment.app.DefaultSpecialEffectsController defaultSpecialEffectsController2 = this.this$0;
        android.view.View view = this.$viewToAnimate;
        androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo animationInfo = this.$animationInfo;
        androidx.fragment.app.h item = new androidx.fragment.app.h(defaultSpecialEffectsController2, view, animationInfo);
        ((android.view.View) viewGroup).post((Runnable) item);
        boolean flag = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
        if (!flag) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Animation from operation ");
        androidx.fragment.app.SpecialEffectsController$Operation operation = this.$operation;
        stringBuilder.append((Object) operation);
        stringBuilder.append(" has ended.");
        String text = stringBuilder.toString();
        android.util.Log.v("FragmentManager", text);
    }

    public void onAnimationRepeat(android.view.animation.Animation animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
    }

    public void onAnimationStart(android.view.animation.Animation animation) {
        kotlin.jvm.internal.p.f((Object) animation, "animation");
        boolean flag = androidx.fragment.app.FragmentManager.isLoggingEnabled(2);
        if (!flag) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Animation from operation ");
        androidx.fragment.app.SpecialEffectsController$Operation operation = this.$operation;
        stringBuilder.append((Object) operation);
        stringBuilder.append(" has reached onAnimationStart.");
        String text = stringBuilder.toString();
        android.util.Log.v("FragmentManager", text);
    }
}
