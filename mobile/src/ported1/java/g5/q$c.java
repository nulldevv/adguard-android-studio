package g5;

/** SoftInputModeAssistant.kt */
public final class q$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.view.View e;
    public final int i;
    public final boolean j;
    public final android.view.View k;
    public final g5.q l;

    public q$c(android.view.View view, int value, boolean flag, android.view.View view2, g5.q item) {
        super(1);
        this.e = view;
        this.i = value;
        this.j = flag;
        this.k = view2;
        this.l = item;
    }

    public static void a(g5.q item, android.view.View view) {
        g5.q$c.c(item, view);
    }

    public static final void c(g5.q item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) view, "$targetView");
        androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view;
        g5.q.h(item, recyclerView);
    }

    public final void b(int value) {
        android.view.View view = this.e;
        if (value <= 0) {
            int value2 = this.i;
            int value3 = view.getPaddingLeft();
            int value4 = view.getPaddingTop();
            int value5 = view.getPaddingRight();
            view.setPadding(value3, value4, value5, value2);
            boolean flag = this.j;
            if (!flag) {
                return;
            }
            if (value <= 0) {
                return;
            }
            android.view.View view2 = this.k;
            g5.q item = this.l;
            g5.r item2 = new g5.r(item, view2);
            view2.post((Runnable) item2);
            return;
        }
        int value6 = view.getPaddingLeft();
        int value7 = view.getPaddingTop();
        int value8 = view.getPaddingRight();
        view.setPadding(value6, value7, value8, value);
        boolean flag2 = this.j;
        if (!flag2) {
            return;
        }
        if (value <= 0) {
            return;
        }
        android.view.View view3 = this.k;
        g5.q item3 = this.l;
        g5.r item4 = new g5.r(item3, view3);
        view3.post((Runnable) item4);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.b(value);
        e7.E item = e7.E.a;
        return item;
    }
}
