package V2;

/** StatisticsViewModel.kt */
public final class m$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.m$a e;

    public m$n(V2.m$a item) {
        super(1);
        this.e = item;
    }

    public final void a(h1.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        V2.m$a item = this.e;
        V2.m$b item2 = item.e();
        long value = item2.b();
        long value2 = it.f();
        long value3 = (value + value2);
        item2.e(value3);
        V2.m$a item3 = this.e;
        V2.m$b item4 = item3.e();
        long value4 = item4.c();
        long value5 = it.g();
        long value6 = (value4 + value5);
        item4.f(value6);
        V2.m$a item5 = this.e;
        V2.m$b item6 = item5.e();
        long value7 = item6.a();
        long value8 = it.e();
        long value9 = (value7 + value8);
        item6.d(value9);
        V2.m$a item7 = this.e;
        java.util.HashMap hashMap = item7.j();
        long value10 = it.o();
        long value11 = it.f();
        W2.d.a(hashMap, value10, value11);
        V2.m$a item8 = this.e;
        java.util.HashMap hashMap2 = item8.k();
        long value12 = it.o();
        long value13 = it.g();
        W2.d.a(hashMap2, value12, value13);
        V2.m$a item9 = this.e;
        java.util.HashMap hashMap3 = item9.i();
        long value14 = it.o();
        long value15 = it.e();
        W2.d.a(hashMap3, value14, value15);
    }

    public Object invoke(Object object) {
        h1.a item = (h1.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
