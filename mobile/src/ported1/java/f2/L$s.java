package f2;

/** TabFragment.kt */
public final class L$s extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.List e;
    public final android.view.View i;
    public final f2.L j;
    public final androidx.fragment.app.FragmentActivity k;
    public final s1.d l;

    public L$s(java.util.List list, android.view.View view, f2.L item, androidx.fragment.app.FragmentActivity fragmentActivity, s1.d item2) {
        super(1);
        this.e = list;
        this.i = view;
        this.j = item;
        this.k = fragmentActivity;
        this.l = item2;
    }

    public final void a(M4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$popupRecycler");
        java.util.List list = this.e;
        boolean flag = ((java.util.Collection) list).isEmpty();
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            android.view.View view = this.i;
            f2.L item2 = this.j;
            androidx.fragment.app.FragmentActivity fragmentActivity = this.k;
            f2.L$s$b item3 = new f2.L$s$b(view, item, item2, fragmentActivity);
            item.c((kotlin.jvm.functions.Function1) item3);
            android.view.View view2 = this.i;
            f2.L item4 = this.j;
            s1.d item5 = this.l;
            f2.L$s$c item6 = new f2.L$s$c(view2, item, item4, item5);
            item.c((kotlin.jvm.functions.Function1) item6);
            android.view.View view3 = this.i;
            f2.L item7 = this.j;
            f2.L$s$d item8 = new f2.L$s$d(view3, item, item7);
            item.c((kotlin.jvm.functions.Function1) item8);
            return;
        }
        android.view.View view4 = this.i;
        f2.L item9 = this.j;
        java.util.List list2 = this.e;
        f2.L$s$a item10 = new f2.L$s$a(view4, item, item9, list2);
        item.c((kotlin.jvm.functions.Function1) item10);
        android.view.View view5 = this.i;
        f2.L item11 = this.j;
        androidx.fragment.app.FragmentActivity fragmentActivity2 = this.k;
        f2.L$s$b item12 = new f2.L$s$b(view5, item, item11, fragmentActivity2);
        item.c((kotlin.jvm.functions.Function1) item12);
        android.view.View view6 = this.i;
        f2.L item13 = this.j;
        s1.d item14 = this.l;
        f2.L$s$c item15 = new f2.L$s$c(view6, item, item13, item14);
        item.c((kotlin.jvm.functions.Function1) item15);
        android.view.View view7 = this.i;
        f2.L item16 = this.j;
        f2.L$s$d item17 = new f2.L$s$d(view7, item, item16);
        item.c((kotlin.jvm.functions.Function1) item17);
    }

    public Object invoke(Object object) {
        M4.e item = (M4.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
