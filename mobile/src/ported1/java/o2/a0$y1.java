package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$y1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final o2.K0 e;
    public final o2.A0$d i;
    public final t7.o j;
    public final t7.a k;
    public final o2.a0 l;
    public final o2.O$b m;
    public final int n;

    public a0$y1(o2.K0 item, o2.A0$d item2, t7.o item3, t7.a item4, o2.a0 item5, o2.O$b item6, int value) {
        super(2);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = item5;
        this.m = item6;
        this.n = value;
    }

    public final void a(o2.z0 host, android.view.View sourceView) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) sourceView, "sourceView");
        o2.N item = o2.N.a;
        o2.K0 item2 = this.e;
        int value = item.c(item2);
        o2.A0$d item3 = this.i;
        o2.a0$y1$b item4 = new o2.a0$y1$b(host, item3);
        o2.o item5 = o2.o.a;
        m3.L item6 = item5.b();
        t7.o item7 = this.j;
        t7.a item8 = this.k;
        o2.a0 item9 = this.l;
        o2.O$b item10 = this.m;
        int value2 = this.n;
        o2.a0$y1$a item11 = new o2.a0$y1$a(item7, host, sourceView, (t7.a) item4, item8, item9, item10, value, value2);
        ((m3.P) item6).d((t7.a) item11);
    }

    public Object invoke(Object object, Object object2) {
        o2.z0 item = (o2.z0) object;
        android.view.View view = (android.view.View) object2;
        this.a(item, view);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
