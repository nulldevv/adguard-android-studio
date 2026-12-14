package p2;

/** DefaultThreading.android.kt */
public final class l$d extends kotlin.jvm.internal.r implements B6.a {
    public final p2.l e;

    public l$d(p2.l item) {
        super(0);
        this.e = item;
    }

    public final p2.y a() {
        p2.l item = this.e;
        kotlin.jvm.functions.Function2 function2 = p2.l.e(item);
        p2.l item2 = this.e;
        m6.g item3 = p2.l.f(item2);
        p2.l$d$a item4 = new p2.l$d$a((Object) item3);
        return new p2.y(function2, (B6.a) item4);
    }

    public Object invoke() {
        p2.y item = this.a();
        return item;
    }
}
