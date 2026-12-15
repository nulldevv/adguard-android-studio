package io.sentry;

import io.sentry.exception.a;
import io.sentry.protocol.B;
import io.sentry.protocol.c;
import io.sentry.protocol.d;
import io.sentry.protocol.p;
import io.sentry.protocol.r;
import io.sentry.util.b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** SentryBaseEvent.java */
public abstract class u1 {
    public r e;
    public final c i = new c();
    public p j;
    public io.sentry.protocol.m k;
    public Map l;
    public String m;
    public String n;
    public String o;
    public B p;
    public transient Throwable q;
    public String r;
    public String s;
    public List t;
    public d u;
    public Map v;

    public u1() {
        this(new r());
    }

    public u1(r value) {
        this.e = value;
    }

    public static String A(u1 value, String text) {
        value.r = text;
        return text;
    }

    public static r a(u1 value) {
        return value.e;
    }

    public static r b(u1 value, r value2) {
        value.e = value2;
        return value2;
    }

    public static c c(u1 value) {
        return value.i;
    }

    public static String d(u1 value) {
        return value.s;
    }

    public static String e(u1 value, String text) {
        value.s = text;
        return text;
    }

    public static List f(u1 value) {
        return value.t;
    }

    public static List g(u1 value, List list) {
        value.t = list;
        return list;
    }

    public static d h(u1 value) {
        return value.u;
    }

    public static d i(u1 value, d value2) {
        value.u = value2;
        return value2;
    }

    public static Map j(u1 value) {
        return value.v;
    }

    public static Map k(u1 value, Map map) {
        value.v = map;
        return map;
    }

    public static p l(u1 value) {
        return value.j;
    }

    public static p m(u1 value, p value2) {
        value.j = value2;
        return value2;
    }

    public static io.sentry.protocol.m n(u1 value) {
        return value.k;
    }

    public static io.sentry.protocol.m o(u1 value, io.sentry.protocol.m value2) {
        value.k = value2;
        return value2;
    }

    public static Map p(u1 value) {
        return value.l;
    }

    public static Map q(u1 value, Map map) {
        value.l = map;
        return map;
    }

    public static String r(u1 value) {
        return value.m;
    }

    public static String s(u1 value, String text) {
        value.m = text;
        return text;
    }

    public static String t(u1 value) {
        return value.n;
    }

    public static String u(u1 value, String text) {
        value.n = text;
        return text;
    }

    public static String v(u1 value) {
        return value.o;
    }

    public static String w(u1 value, String text) {
        value.o = text;
        return text;
    }

    public static B x(u1 value) {
        return value.p;
    }

    public static B y(u1 value, B value2) {
        value.p = value2;
        return value2;
    }

    public static String z(u1 value) {
        return value.r;
    }

    public List B() {
        return this.t;
    }

    public c C() {
        return this.i;
    }

    public d D() {
        return this.u;
    }

    public String E() {
        return this.s;
    }

    public String F() {
        return this.n;
    }

    public r G() {
        return this.e;
    }

    public Map H() {
        return this.v;
    }

    public String I() {
        return this.o;
    }

    public String J() {
        return this.m;
    }

    public io.sentry.protocol.m K() {
        return this.k;
    }

    public p L() {
        return this.j;
    }

    public String M() {
        return this.r;
    }

    public Map N() {
        return this.l;
    }

    public Throwable O() {
        Throwable error = this.q;
        Throwable error2 = error;
        if (error instanceof a) {
            error2 = ((a)error).c();
        }

        return error2;
    }

    public Throwable P() {
        return this.q;
    }

    public B Q() {
        return this.p;
    }

    public void R(List list) {
        this.t = b.c(list);
    }

    public void S(d value) {
        this.u = value;
    }

    public void T(String text) {
        this.s = text;
    }

    public void U(String text) {
        this.n = text;
    }

    public void V(r value) {
        this.e = value;
    }

    public void W(String text, Object value) {
        if (this.v == null) {
            this.v = new HashMap();
        }

        this.v.put(text, value);
    }

    public void X(Map map) {
        this.v = b.e(map);
    }

    public void Y(String text) {
        this.o = text;
    }

    public void Z(String text) {
        this.m = text;
    }

    public void a0(io.sentry.protocol.m value) {
        this.k = value;
    }

    public void b0(p value) {
        this.j = value;
    }

    public void c0(String text) {
        this.r = text;
    }

    public void d0(String text, String text2) {
        if (this.l == null) {
            this.l = new HashMap();
        }

        this.l.put(text, text2);
    }

    public void e0(Map map) {
        this.l = b.e(map);
    }

    public void f0(B value) {
        this.p = value;
    }
}
