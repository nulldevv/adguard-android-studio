package T4;

/** SymbioticActivity.kt */
public final class d$f extends kotlin.jvm.internal.r implements t7.a {
    public final T4.d e;

    public d$f(T4.d item) {
        super(0);
        this.e = item;
    }

    public final g5.s a() {
        T4.d item = this.e;
        android.view.View view = ((androidx.appcompat.app.AppCompatActivity) item).findViewById(0x1020002);
        kotlin.jvm.internal.p.f((Object) view, "findViewById(...)");
        T4.d item2 = this.e;
        m3.b item3 = T4.d.y(item2);
        return new g5.s(view, item3);
    }

    public Object invoke() {
        g5.s item = this.a();
        return item;
    }
}
