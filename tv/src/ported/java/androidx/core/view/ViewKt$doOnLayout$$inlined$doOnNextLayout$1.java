package androidx.core.view;

/** View.kt */
public final class ViewKt$doOnLayout$$inlined$doOnNextLayout$1 implements android.view.View.OnLayoutChangeListener {
    final kotlin.jvm.functions.Function1 $action$inlined;

    public ViewKt$doOnLayout$$inlined$doOnNextLayout$1(kotlin.jvm.functions.Function1 function1) {
        this.$action$inlined = function1;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
        kotlin.jvm.functions.Function1 function1 = this.$action$inlined;
        function1.invoke((Object) view);
    }
}
