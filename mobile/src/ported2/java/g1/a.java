package g1;

/** CurrentProtectionSessionStrategy.kt */
public final class a extends g1.b {
    public final m3.e a;
    public final m3.O b;
    public long c;
    public long d;
    public long e;
    public long f;

    public a(m3.e bus, m3.N threading) {
        super();
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        this.a = bus;
        m3.P item = threading.getBackground();
        m3.O item2 = new m3.O(item, 60000L, 60000L);
        this.b = item2;
    }

    public static final m3.e e(g1.a item) {
        return item.a;
    }

    public void a() {
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.j();
    }

    public void b(c1.k data) {
        kotlin.jvm.internal.p.g((Object) data, "data");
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

    public void d(c1.k data, long value, long value2, long value3, long value4, long value5, long value6, long value7) {
        kotlin.jvm.internal.p.g((Object) data, "data");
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
        m3.O item = this.b;
        g1.a$b item2 = new g1.a$b(this);
        item.t((t7.a) item2);
    }
}
