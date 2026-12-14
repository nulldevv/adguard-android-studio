package androidx.lifecycle;

/** LiveData.kt */
public final class LiveDataKt$observe$wrappedObserver$1 implements androidx.lifecycle.Observer {
    final kotlin.jvm.functions.Function1 $onChanged;

    public LiveDataKt$observe$wrappedObserver$1(kotlin.jvm.functions.Function1 function1) {
        this.$onChanged = function1;
    }

    public final void onChanged(Object object) {
        kotlin.jvm.functions.Function1 function1 = this.$onChanged;
        function1.invoke(object);
    }
}
