package Q3;

/** SymbioticActivity.kt */
public final class d$f extends kotlin.jvm.internal.r implements B6.a {
    public final Q3.d e;

    public d$f(Q3.d item) {
        super(0);
        this.e = item;
    }

    public final c4.i a() {
        Q3.d item = this.e;
        android.view.View view = ((androidx.appcompat.app.AppCompatActivity) item).findViewById(0x1020002);
        kotlin.jvm.internal.p.e((Object) view, "findViewById(...)");
        Q3.d item2 = this.e;
        p2.b item3 = Q3.d.r(item2);
        return new c4.i(view, item3);
    }

    public Object invoke() {
        c4.i item = this.a();
        return item;
    }
}
