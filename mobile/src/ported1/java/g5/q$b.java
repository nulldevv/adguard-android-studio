package g5;

/** SoftInputModeAssistant.kt */
public final class q$b extends kotlin.jvm.internal.r implements t7.a {
    public final g5.q e;
    public final android.view.View i;

    public q$b(g5.q item, android.view.View view) {
        super(0);
        this.e = item;
        this.i = view;
    }

    public final Integer a() {
        g5.q item = this.e;
        android.view.View view = this.i;
        int value = g5.q.g(item, view);
        return Integer.valueOf(value);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
