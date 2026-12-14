package N4;

/** AbstractRecyclerPackager.kt */
public final class a$i$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.a e;

    public a$i$a(N4.a item) {
        super(1);
        this.e = item;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        N4.a item = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = N4.a.d(item);
        return recyclerView.getChildViewHolder(it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.a(view);
        return viewHolder;
    }
}
