package N4;

/** RecyclerAdapter.kt */
public final class P$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final N4.P$j e;

    static {
        N4.P$j item = new N4.P$j();
        e = item;
    }

    public P$j() {
        super(1);
    }

    public final Boolean a(N4.e0 it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = ((androidx.recyclerview.widget.RecyclerView$ViewHolder) it).getAdapterPosition();
        if (value != -1) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        N4.e0 item = (N4.e0) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
