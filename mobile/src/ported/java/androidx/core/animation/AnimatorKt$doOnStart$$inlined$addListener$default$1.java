package androidx.core.animation;

/** Animator.kt */
public final class AnimatorKt$doOnStart$$inlined$addListener$default$1 implements android.animation.Animator.AnimatorListener {
    final kotlin.jvm.functions.Function1 $onStart;

    public AnimatorKt$doOnStart$$inlined$addListener$default$1(kotlin.jvm.functions.Function1 function1) {
        this.$onStart = function1;
    }

    public void onAnimationCancel(android.animation.Animator animator) {

    }

    public void onAnimationEnd(android.animation.Animator animator) {

    }

    public void onAnimationRepeat(android.animation.Animator animator) {

    }

    public void onAnimationStart(android.animation.Animator animator) {
        kotlin.jvm.functions.Function1 function1 = this.$onStart;
        function1.invoke((Object) animator);
    }
}
