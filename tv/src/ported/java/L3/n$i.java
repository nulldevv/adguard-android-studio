package L3;

/** RecyclerAdapter.kt */
public final class n$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final L3.n$i e;

    static {
        L3.n$i item = new L3.n$i();
        e = item;
    }

    public n$i() {
        super(1);
    }

    public final Boolean a(L3.v it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        int value = ((androidx.recyclerview.widget.RecyclerView$ViewHolder) it).getAdapterPosition();
        if (value != -1) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        L3.v item = (L3.v) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
