package g5;

/** R8$$SyntheticClass */
public final class m implements androidx.core.view.OnApplyWindowInsetsListener {
    public final kotlin.jvm.functions.Function1 a;
    public final g5.q b;

    public m(kotlin.jvm.functions.Function1 function1, g5.q item) {
        this.a = function1;
        this.b = item;
    }

    public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        kotlin.jvm.functions.Function1 function1 = this.a;
        g5.q item = this.b;
        return g5.q.a(function1, item, view, windowInsetsCompat);
    }
}
