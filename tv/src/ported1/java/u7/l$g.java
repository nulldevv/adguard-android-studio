package u7;

/** OverridingUtil.java */
public final class l$g implements kotlin.jvm.functions.Function1 {
    public final u7.k e;
    public final R6.b i;

    public l$g(u7.k item, R6.b item2) {
        this.e = item;
        this.i = item2;
    }

    public m6.E a(R6.b item) {
        u7.k item2 = this.e;
        R6.b item3 = this.i;
        item2.b(item3, item);
        return m6.E.a;
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        m6.E item2 = this.a(item);
        return item2;
    }
}
