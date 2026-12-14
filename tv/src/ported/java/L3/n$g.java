package L3;

/** RecyclerAdapter.kt */
public final class n$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L3.n$g e;

    static {
        L3.n$g item = new L3.n$g();
        e = item;
    }

    public n$g() {
        super(1);
    }

    public final L3.v a(androidx.recyclerview.widget.RecyclerView$ViewHolder it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it instanceof L3.v;
        if (!flag) {
            return null;
        }
        L3.v item = (L3.v) it;
        return item;
    }

    public Object invoke(Object object) {
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = (androidx.recyclerview.widget.RecyclerView$ViewHolder) object;
        L3.v item = this.a(viewHolder);
        return item;
    }
}
