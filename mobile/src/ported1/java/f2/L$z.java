package f2;

/** TabFragment.kt */
public final class L$z extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.L e;
    public final s1.d i;
    public final kotlin.jvm.internal.G j;

    public L$z(f2.L item, s1.d item2, kotlin.jvm.internal.G item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public static void a(f2.L item, kotlin.jvm.internal.G item2, y4.p item3) {
        f2.L$z.c(item, item2, item3);
    }

    private static final void c(f2.L item, kotlin.jvm.internal.G item2, y4.p it) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) item2, "$connectionView");
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = item2.e;
        android.view.View view = (android.view.View) object;
        f2.L.D0(item, view);
    }

    public final void b(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        f2.L item2 = this.e;
        s1.d item3 = this.i;
        kotlin.jvm.internal.G item4 = this.j;
        f2.L$z$a item5 = new f2.L$z$a(item2, item3, item4, value2);
        item.a(value, "Website security", (kotlin.jvm.functions.Function1) item5);
        s1.d item6 = this.i;
        f2.L$z$b item7 = new f2.L$z$b(item6);
        item.a(value2, "HTTPS CA", (kotlin.jvm.functions.Function1) item7);
        f2.L item8 = this.e;
        kotlin.jvm.internal.G item9 = this.j;
        f2.h0 item10 = new f2.h0(item8, item9);
        item.i((y4.d$f) item10);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
