package g5;

/** SoftInputModeAssistant.kt */
public final class q$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.recyclerview.widget.RecyclerView e;
    public final int i;

    public q$e(androidx.recyclerview.widget.RecyclerView recyclerView, int value) {
        super(1);
        this.e = recyclerView;
        this.i = value;
    }

    public final void a(int value) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.e;
        int value2 = this.i;
        int value3 = (value2 + value);
        int value4 = ((android.view.View) recyclerView).getPaddingLeft();
        int value5 = ((android.view.View) recyclerView).getPaddingTop();
        int value6 = ((android.view.View) recyclerView).getPaddingRight();
        ((android.view.View) recyclerView).setPadding(value4, value5, value6, value3);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        e7.E item = e7.E.a;
        return item;
    }
}
