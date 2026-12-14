package io.sentry;

/** TransactionOptions.java */
public final class a3 extends io.sentry.O2 {
    public io.sentry.h d;
    public boolean e;
    public io.sentry.z1 f;
    public boolean g;
    public boolean h;
    public Long i;
    public Long j;
    public io.sentry.Z2 k;

    public a3() {
        super();
        this.d = null;
        this.e = false;
        this.f = null;
        this.g = false;
        this.h = false;
        this.i = null;
        this.j = null;
        this.k = null;
    }

    public io.sentry.h e() {
        return this.d;
    }

    public Long f() {
        return this.j;
    }

    public Long g() {
        return this.i;
    }

    public io.sentry.z1 h() {
        return this.f;
    }

    public io.sentry.Z2 i() {
        return this.k;
    }

    public boolean j() {
        return this.g;
    }

    public boolean k() {
        return this.e;
    }

    public boolean l() {
        return this.h;
    }

    public void m(boolean flag) {
        this.g = flag;
    }

    public void n(Long item) {
        this.j = item;
    }

    public void o(Long item) {
        this.i = item;
    }

    public void p(io.sentry.z1 item) {
        this.f = item;
    }

    public void q(io.sentry.Z2 item) {
        this.k = item;
    }

    public void r(boolean flag) {
        this.h = flag;
    }
}
