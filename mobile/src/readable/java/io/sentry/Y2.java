package io.sentry;

import io.sentry.L2;
import io.sentry.N2;
import io.sentry.X0;
import io.sentry.X2;
import io.sentry.d;
import io.sentry.e0;
import io.sentry.protocol.A;
import io.sentry.protocol.r;
import io.sentry.util.p;

/** TransactionContext.java */
public final class Y2 extends L2 {
    public static final A x = A.CUSTOM;
    public String r;
    public A s;
    public X2 t;
    public d u;
    public e0 v = e0.SENTRY;
    public boolean w = false;

    public Y2(r r3, N2 n22, N2 n23, X2 x22, d d4) {
        super(r3, n22, "default", n23, null);
        this.r = "<unlabeled transaction>";
        this.t = x22;
        this.s = x;
        this.u = d4;
    }

    public Y2(String string2, A a4, String string3) {
        this(string2, a4, string3, null);
    }

    public Y2(String string2, A a4, String string3, X2 x22) {
        super(string3);
        this.r = (String)io.sentry.util.p.c((Object)string2, (String)"name is required");
        this.s = a4;
        this.n(x22);
    }

    public Y2(String string2, String string3) {
        this(string2, string3, null);
    }

    public Y2(String string2, String string3, X2 x22) {
        this(string2, A.CUSTOM, string3, x22);
    }

    public static Y2 q(X0 x02) {
        Boolean bl = x02.f();
        Object object = bl == null ? null : new X2(bl);
        d d4 = x02.b();
        if (d4 != null) {
            d4.a();
            object = d4.i();
            boolean bl2 = bl != null ? bl : false;
            bl = bl2;
            object = object != null ? new X2(bl, (Double)object) : new X2(bl);
        }
        return new Y2(x02.e(), x02.d(), x02.c(), (X2)object, d4);
    }

    public d r() {
        return this.u;
    }

    public e0 s() {
        return this.v;
    }

    public String t() {
        return this.r;
    }

    public X2 u() {
        return this.t;
    }

    public A v() {
        return this.s;
    }

    public void w(boolean bl) {
        this.w = bl;
    }
}
