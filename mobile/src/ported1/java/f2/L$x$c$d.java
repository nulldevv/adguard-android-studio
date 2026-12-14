package f2;

/** TabFragment.kt */
public final class L$x$c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final f2.L e;
    public final kotlin.jvm.internal.G i;
    public final String j;
    public final kotlin.jvm.internal.G k;
    public final android.graphics.drawable.Drawable l;
    public final s1.d m;

    public L$x$c$d(f2.L item, kotlin.jvm.internal.G item2, String text, kotlin.jvm.internal.G item3, android.graphics.drawable.Drawable drawable, s1.d item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = text;
        this.k = item3;
        this.l = drawable;
        this.m = item4;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        f2.L item2 = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        String text = this.j;
        kotlin.jvm.internal.G item4 = this.k;
        android.graphics.drawable.Drawable drawable = this.l;
        s1.d item5 = this.m;
        f2.L$x$c$d$a item6 = new f2.L$x$c$d$a(item2, item3, text, item4, drawable, item5);
        item.q((kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
