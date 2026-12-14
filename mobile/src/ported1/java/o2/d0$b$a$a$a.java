package o2;

/** PreferencesCatalog.kt */
public final class d0$b$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;
    public final o2.d0 i;
    public final android.view.View j;

    public d0$b$a$a$a(boolean flag, o2.d0 item, android.view.View view) {
        super(1);
        this.e = flag;
        this.i = item;
        this.j = view;
    }

    public final void a(Boolean item) {
        o2.o item2 = o2.o.a;
        m3.L item3 = item2.b();
        boolean flag = this.e;
        o2.d0 item4 = this.i;
        android.view.View view = this.j;
        o2.d0$b$a$a$a$a item5 = new o2.d0$b$a$a$a$a(flag, item4, item, view);
        ((m3.P) item3).d((t7.a) item5);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
