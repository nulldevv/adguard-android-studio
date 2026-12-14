package N4;

/** RecyclerAdapter.kt */
public final class P$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N4.P$h e;

    static {
        N4.P$h item = new N4.P$h();
        e = item;
    }

    public P$h() {
        super(1);
    }

    public final N4.e0 a(androidx.recyclerview.widget.RecyclerView$ViewHolder it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof N4.e0;
        if (!flag) {
            return null;
        }
        N4.e0 item = (N4.e0) it;
        return item;
    }

    public Object invoke(Object object) {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = (androidx.recyclerview.widget.RecyclerView$ViewHolder) object;
        N4.e0 item = this.a(viewHolder);
        return item;
    }
}
