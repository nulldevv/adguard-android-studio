package f2;

/** TabFragment.kt */
public final class L$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.L e;
    public final String i;
    public final android.view.View j;
    public final androidx.fragment.app.FragmentActivity k;

    public L$c$a(f2.L item, String text, android.view.View view, androidx.fragment.app.FragmentActivity fragmentActivity) {
        super(1);
        this.e = item;
        this.i = text;
        this.j = view;
        this.k = fragmentActivity;
    }

    public final void a(M4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popupRecycler");
        f2.L item2 = this.e;
        String text = this.i;
        android.view.View view = this.j;
        f2.L$c$a$a item3 = new f2.L$c$a$a(item2, text, view, item);
        item.c((kotlin.jvm.functions.Function1) item3);
        android.view.View view2 = this.j;
        f2.L item4 = this.e;
        String text2 = this.i;
        f2.L$c$a$b item5 = new f2.L$c$a$b(view2, item, item4, text2);
        item.c((kotlin.jvm.functions.Function1) item5);
        android.view.View view3 = this.j;
        f2.L item6 = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.k;
        String text3 = this.i;
        f2.L$c$a$c item7 = new f2.L$c$a$c(view3, item, item6, fragmentActivity, text3);
        item.c((kotlin.jvm.functions.Function1) item7);
        android.view.View view4 = this.j;
        androidx.fragment.app.FragmentActivity fragmentActivity2 = this.k;
        String text4 = this.i;
        f2.L$c$a$d item8 = new f2.L$c$a$d(view4, item, fragmentActivity2, text4);
        item.c((kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object) {
        M4.e item = (M4.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
