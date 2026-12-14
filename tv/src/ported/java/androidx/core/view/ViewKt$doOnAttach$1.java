package androidx.core.view;

/** View.kt */
public final class ViewKt$doOnAttach$1 implements android.view.View.OnAttachStateChangeListener {
    final kotlin.jvm.functions.Function1 $action;
    final android.view.View $this_doOnAttach;

    public ViewKt$doOnAttach$1(android.view.View view, kotlin.jvm.functions.Function1 function1) {
        this.$this_doOnAttach = view;
        this.$action = function1;
    }

    public void onViewAttachedToWindow(android.view.View view) {
        android.view.View view2 = this.$this_doOnAttach;
        view2.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
        kotlin.jvm.functions.Function1 function1 = this.$action;
        function1.invoke((Object) view);
    }

    public void onViewDetachedFromWindow(android.view.View view) {

    }
}
