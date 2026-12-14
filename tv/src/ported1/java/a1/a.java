package a1;

/** CurrentProtectionSessionStrategy.kt */
public final class a extends a1.b {
    public final p2.e a;
    public final p2.N b;
    public long c;
    public long d;
    public long e;
    public long f;

    public a(p2.e bus, p2.M threading) {
        super();
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        kotlin.jvm.internal.p.f((Object) threading, "threading");
        this.a = bus;
        p2.O item = threading.getBackground();
        p2.N item2 = new p2.N(item, 60000L, 60000L);
        this.b = item2;
    }

    public static final p2.e e(a1.a item) {
        return item.a;
    }

    public void a() {
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.j();
    }

    public void b(W0.a data) {
        kotlin.jvm.internal.p.f((Object) data, "data");
        long value = this.c;
        long value2 = data.b();
        long value3 = (value + value2);
        this.c = value3;
        long value4 = this.d;
        long value5 = data.d();
        long value6 = (value4 + value5);
        this.d = value6;
        long value7 = this.e;
        long value8 = data.f();
        long value9 = (value7 + value8);
        this.e = value9;
        long value10 = this.f;
        long value11 = data.c();
        long value12 = (value10 + value11);
        this.f = value12;
        this.j();
    }

    public void c() {

    }

    public void d(W0.a data, long value, long value2, long value3, long value4, long value5, long value6, long value7) {
        kotlin.jvm.internal.p.f((Object) data, "data");
        long value8 = this.c;
        long value9 = (value8 + value);
        this.c = value9;
        long value10 = this.d;
        long value11 = (value10 + value2);
        this.d = value11;
        long value12 = this.e;
        long value13 = (value12 + value7);
        this.e = value13;
        this.j();
    }

    public final long f() {
        return this.c;
    }

    public final long g() {
        return this.f;
    }

    public final long h() {
        return this.d;
    }

    public final long i() {
        return this.e;
    }

    public final void j() {
        p2.N item = this.b;
        a1.a$b item2 = new a1.a$b(this);
        item.s((B6.a) item2);
    }
}
