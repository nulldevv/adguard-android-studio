package s4;

/** RoutingActivity.kt */
public final class a$c extends kotlin.jvm.internal.r implements t7.a {
    public final s4.a e;

    public a$c(s4.a item) {
        super(0);
        this.e = item;
    }

    public final g5.s a() {
        s4.a item = this.e;
        android.view.View view = ((androidx.appcompat.app.AppCompatActivity) item).findViewById(0x1020002);
        kotlin.jvm.internal.p.f((Object) view, "findViewById(...)");
        s4.a item2 = this.e;
        m3.b item3 = s4.a.I(item2);
        return new g5.s(view, item3);
    }

    public Object invoke() {
        g5.s item = this.a();
        return item;
    }
}
