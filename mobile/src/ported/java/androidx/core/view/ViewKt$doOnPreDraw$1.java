package androidx.core.view;

/** View.kt */
public final class ViewKt$doOnPreDraw$1 implements Runnable {
    final kotlin.jvm.functions.Function1 $action;
    final android.view.View $this_doOnPreDraw;

    public ViewKt$doOnPreDraw$1(kotlin.jvm.functions.Function1 function1, android.view.View view) {
        this.$action = function1;
        this.$this_doOnPreDraw = view;
    }

    public final void run() {
        kotlin.jvm.functions.Function1 function1 = this.$action;
        android.view.View view = this.$this_doOnPreDraw;
        function1.invoke((Object) view);
    }
}
