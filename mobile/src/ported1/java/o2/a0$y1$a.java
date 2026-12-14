package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$y1$a extends kotlin.jvm.internal.r implements t7.a {
    public final t7.o e;
    public final o2.z0 i;
    public final android.view.View j;
    public final t7.a k;
    public final t7.a l;
    public final o2.a0 m;
    public final o2.O$b n;
    public final int o;
    public final int p;

    public a0$y1$a(t7.o item, o2.z0 item2, android.view.View view, t7.a item3, t7.a item4, o2.a0 item5, o2.O$b item6, int value, int value2) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = view;
        this.k = item3;
        this.l = item4;
        this.m = item5;
        this.n = item6;
        this.o = value;
        this.p = value2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        t7.o item = this.e;
        o2.z0 item2 = this.i;
        android.view.View view = this.j;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        t7.a item3 = this.k;
        Object object = item.invoke((Object) item2, (Object) context, (Object) item3);
        o2.O$a item4 = (o2.O$a) object;
        t7.a item5 = this.l;
        Object object2 = item5.invoke();
        o2.a0 item6 = this.m;
        m3.N item7 = o2.a0.o(item6);
        m3.L item8 = item7.a();
        o2.z0 item9 = this.i;
        o2.O$b item10 = this.n;
        int value = this.o;
        int value2 = this.p;
        android.view.View view2 = this.j;
        t7.a item11 = this.k;
        o2.a0$y1$a$a item12 = new o2.a0$y1$a$a(item9, item10, value, value2, item4, object2, view2, item11);
        m3.M.a(item8, (t7.a) item12);
    }
}
