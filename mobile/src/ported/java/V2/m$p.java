package V2;

/** StatisticsViewModel.kt */
public final class m$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.m$a e;

    public m$p(V2.m$a item) {
        super(1);
        this.e = item;
    }

    public final void a(h1.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        long value = it.h();
        long value2 = it.i();
        long value3 = (value + value2);
        V2.m$a item = this.e;
        V2.m$d item2 = item.f();
        long value4 = item2.a();
        long value5 = (value4 + value3);
        item2.c(value5);
        V2.m$a item3 = this.e;
        V2.m$d item4 = item3.f();
        long value6 = item4.b();
        long value7 = it.m();
        long value8 = (value6 + value7);
        item4.d(value8);
        V2.m$a item5 = this.e;
        java.util.HashMap hashMap = item5.l();
        long value9 = it.o();
        W2.d.a(hashMap, value9, value3);
        V2.m$a item6 = this.e;
        java.util.HashMap hashMap2 = item6.m();
        long value10 = it.o();
        long value11 = it.m();
        W2.d.a(hashMap2, value10, value11);
    }

    public Object invoke(Object object) {
        h1.a item = (h1.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
