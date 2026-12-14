package androidx.core.transition;

/** Transition.kt */
public final class TransitionKt$addListener$listener$1 implements android.transition.Transition.TransitionListener {
    final kotlin.jvm.functions.Function1 $onCancel;
    final kotlin.jvm.functions.Function1 $onEnd;
    final kotlin.jvm.functions.Function1 $onPause;
    final kotlin.jvm.functions.Function1 $onResume;
    final kotlin.jvm.functions.Function1 $onStart;

    public TransitionKt$addListener$listener$1(kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function1 function13, kotlin.jvm.functions.Function1 function14, kotlin.jvm.functions.Function1 function15) {
        this.$onEnd = function1;
        this.$onResume = function12;
        this.$onPause = function13;
        this.$onCancel = function14;
        this.$onStart = function15;
    }

    public void onTransitionCancel(android.transition.Transition transition) {
        kotlin.jvm.functions.Function1 function1 = this.$onCancel;
        function1.invoke((Object) transition);
    }

    public void onTransitionEnd(android.transition.Transition transition) {
        kotlin.jvm.functions.Function1 function1 = this.$onEnd;
        function1.invoke((Object) transition);
    }

    public void onTransitionPause(android.transition.Transition transition) {
        kotlin.jvm.functions.Function1 function1 = this.$onPause;
        function1.invoke((Object) transition);
    }

    public void onTransitionResume(android.transition.Transition transition) {
        kotlin.jvm.functions.Function1 function1 = this.$onResume;
        function1.invoke((Object) transition);
    }

    public void onTransitionStart(android.transition.Transition transition) {
        kotlin.jvm.functions.Function1 function1 = this.$onStart;
        function1.invoke((Object) transition);
    }
}
