package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class n implements androidx.fragment.app.FragmentResultListener {
    public final kotlin.jvm.functions.Function2 a;

    public n(kotlin.jvm.functions.Function2 function2) {
        this.a = function2;
    }

    public final void onFragmentResult(String text, android.os.Bundle bundle) {
        kotlin.jvm.functions.Function2 function2 = this.a;
        androidx.fragment.app.FragmentKt.a(function2, text, bundle);
    }
}
