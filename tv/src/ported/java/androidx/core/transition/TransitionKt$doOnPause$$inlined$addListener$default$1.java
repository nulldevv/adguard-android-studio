package androidx.core.transition;

/** Transition.kt */
public final class TransitionKt$doOnPause$$inlined$addListener$default$1 implements android.transition.Transition.TransitionListener {
    final kotlin.jvm.functions.Function1 $onPause;

    public TransitionKt$doOnPause$$inlined$addListener$default$1(kotlin.jvm.functions.Function1 function1) {
        this.$onPause = function1;
    }

    public void onTransitionCancel(android.transition.Transition transition) {

    }

    public void onTransitionEnd(android.transition.Transition transition) {

    }

    public void onTransitionPause(android.transition.Transition transition) {
        kotlin.jvm.functions.Function1 function1 = this.$onPause;
        function1.invoke((Object) transition);
    }

    public void onTransitionResume(android.transition.Transition transition) {

    }

    public void onTransitionStart(android.transition.Transition transition) {

    }
}
