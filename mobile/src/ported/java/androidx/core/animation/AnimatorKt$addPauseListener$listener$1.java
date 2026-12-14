package androidx.core.animation;

/** Animator.kt */
public final class AnimatorKt$addPauseListener$listener$1 implements android.animation.Animator.AnimatorPauseListener {
    final kotlin.jvm.functions.Function1 $onPause;
    final kotlin.jvm.functions.Function1 $onResume;

    public AnimatorKt$addPauseListener$listener$1(kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12) {
        this.$onPause = function1;
        this.$onResume = function12;
    }

    public void onAnimationPause(android.animation.Animator animator) {
        kotlin.jvm.functions.Function1 function1 = this.$onPause;
        function1.invoke((Object) animator);
    }

    public void onAnimationResume(android.animation.Animator animator) {
        kotlin.jvm.functions.Function1 function1 = this.$onResume;
        function1.invoke((Object) animator);
    }
}
