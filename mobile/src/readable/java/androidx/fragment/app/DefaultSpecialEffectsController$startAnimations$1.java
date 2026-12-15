package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.DefaultSpecialEffectsController$AnimationInfo;
import androidx.fragment.app.SpecialEffectsController$Operation;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import kotlin.jvm.internal.p;

/** DefaultSpecialEffectsController.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"},
    d2 = {"androidx/fragment/app/DefaultSpecialEffectsController$startAnimations$1", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "anim", "Le7/E;", "onAnimationEnd", "(Landroid/animation/Animator;)V", "fragment_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class DefaultSpecialEffectsController$startAnimations$1 extends AnimatorListenerAdapter {
    final DefaultSpecialEffectsController$AnimationInfo $animationInfo;
    final boolean $isHideOperation;
    final SpecialEffectsController$Operation $operation;
    final View $viewToAnimate;
    final DefaultSpecialEffectsController this$0;

    public DefaultSpecialEffectsController$startAnimations$1(DefaultSpecialEffectsController this$0, View view, boolean flag, SpecialEffectsController$Operation operation, DefaultSpecialEffectsController$AnimationInfo animationInfo) {
        this.this$0 = this$0;
        this.$viewToAnimate = view;
        this.$isHideOperation = flag;
        this.$operation = operation;
        this.$animationInfo = animationInfo;
    }

    public void onAnimationEnd(Animator anim) {
        p.g(anim, "anim");
        this.this$0.getContainer().endViewTransition(this.$viewToAnimate);
        if (this.$isHideOperation) {
            SpecialEffectsController$Operation$State finalState = this.$operation.getFinalState();
            View viewToAnimate = this.$viewToAnimate;
            p.f(viewToAnimate, "viewToAnimate");
            finalState.applyState(viewToAnimate);
        }

        this.$animationInfo.completeSpecialEffect();
        if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder builder = new StringBuilder();
            builder.append("Animator from operation ");
            builder.append(this.$operation);
            builder.append(" has ended.");
            Log.v("FragmentManager", builder.toString());
        }
    }
}
