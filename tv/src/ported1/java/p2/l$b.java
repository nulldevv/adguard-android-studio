package p2;

/** DefaultThreading.android.kt */
public final class l$b extends kotlin.jvm.internal.r implements B6.a {
    public final p2.l e;

    public l$b(p2.l item) {
        super(0);
        this.e = item;
    }

    public final p2.C a() {
        p2.l item = this.e;
        long value = p2.l.d(item);
        p2.l item2 = this.e;
        kotlin.jvm.functions.Function2 function2 = p2.l.e(item2);
        p2.l item3 = this.e;
        m6.g item4 = p2.l.f(item3);
        p2.l$b$a item5 = new p2.l$b$a((Object) item4);
        p2.C item6 = new p2.C("background", 10, value, function2, (B6.a) item5);
        return item6;
    }

    public Object invoke() {
        p2.C item = this.a();
        return item;
    }
}
