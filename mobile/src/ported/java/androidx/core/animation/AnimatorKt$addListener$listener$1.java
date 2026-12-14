package androidx.core.animation;

/** Animator.kt */
public final class AnimatorKt$addListener$listener$1 implements android.animation.Animator.AnimatorListener {
    final kotlin.jvm.functions.Function1 $onCancel;
    final kotlin.jvm.functions.Function1 $onEnd;
    final kotlin.jvm.functions.Function1 $onRepeat;
    final kotlin.jvm.functions.Function1 $onStart;

    public AnimatorKt$addListener$listener$1(kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function1 function13, kotlin.jvm.functions.Function1 function14) {
        this.$onRepeat = function1;
        this.$onEnd = function12;
        this.$onCancel = function13;
        this.$onStart = function14;
    }

    public void onAnimationCancel(android.animation.Animator animator) {
        kotlin.jvm.functions.Function1 function1 = this.$onCancel;
        function1.invoke((Object) animator);
    }

    public void onAnimationEnd(android.animation.Animator animator) {
        kotlin.jvm.functions.Function1 function1 = this.$onEnd;
        function1.invoke((Object) animator);
    }

    public void onAnimationRepeat(android.animation.Animator animator) {
        kotlin.jvm.functions.Function1 function1 = this.$onRepeat;
        function1.invoke((Object) animator);
    }

    public void onAnimationStart(android.animation.Animator animator) {
        kotlin.jvm.functions.Function1 function1 = this.$onStart;
        function1.invoke((Object) animator);
    }
}
