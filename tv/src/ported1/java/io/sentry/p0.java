package io.sentry;

/** JsonObjectWriter.java */
public final class p0 implements io.sentry.N0 {
    public final io.sentry.vendor.gson.stream.c a;
    public final io.sentry.o0 b;

    public p0(java.io.Writer writer, int value) {
        io.sentry.vendor.gson.stream.c item = new io.sentry.vendor.gson.stream.c(writer);
        this.a = item;
        io.sentry.o0 item2 = new io.sentry.o0(value);
        this.b = item2;
    }

    public io.sentry.p0 A(Number number) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.N0(number);
        return this;
    }

    public io.sentry.p0 B(String text) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.O0(text);
        return this;
    }

    public io.sentry.p0 C(boolean flag) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.P0(flag);
        return this;
    }

    public io.sentry.N0 a(long value) {
        io.sentry.p0 item = this.x(value);
        return item;
    }

    public io.sentry.N0 b(double value) {
        io.sentry.p0 item = this.w(value);
        return item;
    }

    public io.sentry.N0 c(String text) {
        io.sentry.p0 item = this.B(text);
        return item;
    }

    public io.sentry.N0 d(boolean flag) {
        io.sentry.p0 item = this.C(flag);
        return item;
    }

    public io.sentry.N0 e(String text) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.N(text);
        return this;
    }

    public io.sentry.N0 f(Number number) {
        io.sentry.p0 item = this.A(number);
        return item;
    }

    public io.sentry.N0 g(io.sentry.ILogger iLogger, Object object) {
        io.sentry.p0 item = this.y(iLogger, object);
        return item;
    }

    public void h(boolean flag) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.h(flag);
    }

    public io.sentry.N0 i(Boolean item) {
        io.sentry.p0 item2 = this.z(item);
        return item2;
    }

    public io.sentry.N0 j() {
        io.sentry.p0 item = this.s();
        return item;
    }

    public io.sentry.N0 k() {
        io.sentry.p0 item = this.u();
        return item;
    }

    public io.sentry.N0 l() {
        io.sentry.p0 item = this.q();
        return item;
    }

    public io.sentry.N0 m() {
        io.sentry.p0 item = this.r();
        return item;
    }

    public io.sentry.N0 n(String text) {
        io.sentry.p0 item = this.t(text);
        return item;
    }

    public io.sentry.N0 o() {
        io.sentry.p0 item = this.p();
        return item;
    }

    public io.sentry.p0 p() {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.m();
        return this;
    }

    public io.sentry.p0 q() {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.o();
        return this;
    }

    public io.sentry.p0 r() {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.B();
        return this;
    }

    public io.sentry.p0 s() {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.J();
        return this;
    }

    public io.sentry.p0 t(String text) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.S(text);
        return this;
    }

    public io.sentry.p0 u() {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.W();
        return this;
    }

    public void v(String text) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.A0(text);
    }

    public io.sentry.p0 w(double value) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.H0(value);
        return this;
    }

    public io.sentry.p0 x(long value) {
        io.sentry.vendor.gson.stream.c item = this.a;
        item.L0(value);
        return this;
    }

    public io.sentry.p0 y(io.sentry.ILogger iLogger, Object object) {
        io.sentry.o0 item = this.b;
        item.a((io.sentry.N0) this, iLogger, object);
        return this;
    }

    public io.sentry.p0 z(Boolean item) {
        io.sentry.vendor.gson.stream.c item2 = this.a;
        item2.M0(item);
        return this;
    }
}
