package f2;

/** BrowserHomeFragment.kt */
public final class f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.f e;
    public final android.widget.ImageView i;
    public final androidx.recyclerview.widget.RecyclerView j;

    public f$c(f2.f item, android.widget.ImageView imageView, androidx.recyclerview.widget.RecyclerView recyclerView) {
        super(1);
        this.e = item;
        this.i = imageView;
        this.j = recyclerView;
    }

    public final void a(C5.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = it.a();
        K2.a item = (K2.a) object;
        if (item != null) {
            boolean flag = item instanceof K2.a$a;
            if (!flag) {
                boolean flag2 = item instanceof K2.a$b;
                if (!flag2) {
                    return;
                }
                f2.f item2 = this.e;
                androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
                K2.a$b item3 = (K2.a$b) item;
                boolean flag3 = item3.e();
                boolean flag4 = item3.d();
                f2.f.b0(item2, recyclerView, flag3, flag4, it);
                return;
            }
            f2.f item4 = this.e;
            K2.a$a item5 = (K2.a$a) item;
            android.widget.ImageView imageView = this.i;
            f2.f.a0(item4, item5, imageView);
            return;
        }
    }

    public Object invoke(Object object) {
        C5.b item = (C5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
