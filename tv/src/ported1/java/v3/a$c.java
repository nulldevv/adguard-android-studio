package v3;

/** RoutingActivity.kt */
public final class a$c extends kotlin.jvm.internal.r implements B6.a {
    public final v3.a e;

    public a$c(v3.a item) {
        super(0);
        this.e = item;
    }

    public final c4.i a() {
        v3.a item = this.e;
        android.view.View view = ((androidx.appcompat.app.AppCompatActivity) item).findViewById(0x1020002);
        kotlin.jvm.internal.p.e((Object) view, "findViewById(...)");
        v3.a item2 = this.e;
        p2.b item3 = v3.a.A(item2);
        return new c4.i(view, item3);
    }

    public Object invoke() {
        c4.i item = this.a();
        return item;
    }
}
