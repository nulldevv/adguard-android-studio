package f2;

/** TabFragment.kt */
public final class L$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.fragment.app.FragmentActivity e;
    public final f2.L i;
    public final android.graphics.drawable.Drawable j;
    public final String k;
    public final kotlin.jvm.internal.G l;
    public final s1.d m;

    public L$x(androidx.fragment.app.FragmentActivity fragmentActivity, f2.L item, android.graphics.drawable.Drawable drawable, String text, kotlin.jvm.internal.G item2, s1.d item3) {
        super(1);
        this.e = fragmentActivity;
        this.i = item;
        this.j = drawable;
        this.k = text;
        this.l = item2;
        this.m = item3;
    }

    public static void a(f2.L item, kotlin.jvm.internal.G item2, y4.p item3) {
        f2.L$x.c(item, item2, item3);
    }

    public static final void c(f2.L item, kotlin.jvm.internal.G item2, y4.p it) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) item2, "$shortcutNameInput");
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = item2.e;
        android.view.View view = (android.view.View) object;
        f2.L.D0(item, view);
    }

    public final void b(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        k3.b$a item2 = k3.b.Companion;
        boolean flag = item2.c();
        if (!flag) {
            android.graphics.drawable.Drawable drawable = this.j;
            String text = this.k;
            kotlin.jvm.internal.G item3 = this.l;
            androidx.fragment.app.FragmentActivity fragmentActivity = this.e;
            f2.L item4 = this.i;
            s1.d item5 = this.m;
            f2.L$x$c item6 = new f2.L$x$c(drawable, text, item3, fragmentActivity, item4, item5);
            item.a(value2, "Xiaomi", (kotlin.jvm.functions.Function1) item6);
            f2.L item7 = this.i;
            kotlin.jvm.internal.G item8 = this.l;
            f2.a0 item9 = new f2.a0(item7, item8);
            item.i((y4.d$f) item9);
            return;
        }
        f2.L item10 = this.i;
        f2.L$x$a item11 = new f2.L$x$a(item10, value, value2);
        item.j((kotlin.jvm.functions.Function1) item11);
        androidx.fragment.app.FragmentActivity fragmentActivity2 = this.e;
        f2.L item12 = this.i;
        f2.L$x$b item13 = new f2.L$x$b(item12);
        kotlin.jvm.functions.Function1 function1 = v2.q.b((android.app.Activity) fragmentActivity2, value2, (t7.a) item13);
        item.a(value, "Xiaomi", function1);
        android.graphics.drawable.Drawable drawable2 = this.j;
        String text2 = this.k;
        kotlin.jvm.internal.G item14 = this.l;
        androidx.fragment.app.FragmentActivity fragmentActivity3 = this.e;
        f2.L item15 = this.i;
        s1.d item16 = this.m;
        f2.L$x$c item17 = new f2.L$x$c(drawable2, text2, item14, fragmentActivity3, item15, item16);
        item.a(value2, "Xiaomi", (kotlin.jvm.functions.Function1) item17);
        f2.L item18 = this.i;
        kotlin.jvm.internal.G item19 = this.l;
        f2.a0 item20 = new f2.a0(item18, item19);
        item.i((y4.d$f) item20);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
