package W0;

/** StatisticsData.kt */
public final class a {
    public final String a;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType b;
    public final long c;
    public final String d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;

    public a(String packageName, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, long value, String text) {
        kotlin.jvm.internal.p.f((Object) packageName, "packageName");
        kotlin.jvm.internal.p.f((Object) networkType, "networkType");
        this.a = packageName;
        this.b = networkType;
        this.c = value;
        this.d = text;
    }

    public a(String text, com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, long value, String text2, long value2, long value3, long value4, long value5, long value6, long value7, long value8) {
        this(text, networkType, value, text2);
        kotlin.jvm.internal.p.f((Object) text, "packageName");
        kotlin.jvm.internal.p.f((Object) networkType, "networkType");
        this.e = value2;
        this.f = value3;
        this.g = value4;
        this.h = value5;
        this.i = value6;
        this.j = value7;
        this.k = value8;
    }

    public final W0.a a() {
        String text = this.a;
        com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType = this.b;
        long value = this.c;
        String text2 = this.d;
        long value2 = this.e;
        long value3 = this.f;
        long value4 = this.g;
        long value5 = this.h;
        long value6 = this.i;
        long value7 = this.j;
        long value8 = this.k;
        W0.a item = new W0.a(text, networkType, value, text2, value2, value3, value4, value5, value6, value7, value8);
        return item;
    }

    public final long b() {
        return this.h;
    }

    public final long c() {
        return this.i;
    }

    public final long d() {
        return this.j;
    }

    public final long e() {
        return this.f;
    }

    public final long f() {
        return this.g;
    }

    public final long g() {
        return this.e;
    }

    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType h() {
        return this.b;
    }

    public final String i() {
        return this.a;
    }

    public final String j() {
        return this.d;
    }

    public final long k() {
        return this.c;
    }

    public final long l() {
        return this.k;
    }

    public final void m() {
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
    }

    public final void n(long value) {
        this.h = value;
    }

    public final void o(long value) {
        this.i = value;
    }

    public final void p(long value) {
        this.j = value;
    }

    public final void q(long value) {
        this.f = value;
    }

    public final void r(long value) {
        this.g = value;
    }

    public final void s(long value) {
        this.e = value;
    }

    public final void t(long value) {
        this.k = value;
    }
}
