package L3;

/** AbstractRecyclerPackager.kt */
public final class a$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L3.a e;

    public a$g$a(L3.a item) {
        super(1);
        this.e = item;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder a(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        L3.a item = this.e;
        androidx.recyclerview.widget.RecyclerView recyclerView = L3.a.d(item);
        return recyclerView.getChildViewHolder(it);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.a(view);
        return viewHolder;
    }
}
