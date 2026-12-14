package C3;

/** DefaultLogger.kt */
public final class b implements C3.u {
    public final String a;

    public b(String label) {
        kotlin.jvm.internal.p.g((Object) label, "label");
        this.a = label;
    }

    public void a(String text) {
        C3.u$a.f((C3.u) this, text);
    }

    public void b(String text, Throwable throwable) {
        C3.u$a.g((C3.u) this, text, throwable);
    }

    public boolean c() {
        return C3.u$a.n((C3.u) this);
    }

    public void d(t7.a item) {
        C3.u$a.c((C3.u) this, item);
    }

    public void debug(String text) {
        C3.u$a.a((C3.u) this, text);
    }

    public void debug(String text, Throwable throwable) {
        C3.u$a.b((C3.u) this, text, throwable);
    }

    public void e(t7.a item) {
        C3.u$a.h((C3.u) this, item);
    }

    public void error(String text) {
        C3.u$a.d((C3.u) this, text);
    }

    public void error(String text, Throwable throwable) {
        C3.u$a.e((C3.u) this, text, throwable);
    }

    public String f() {
        return this.a;
    }

    public void g(Throwable throwable, t7.a item) {
        C3.u$a.l((C3.u) this, throwable, item);
    }

    public void h(String message, String text) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.r item = C3.r.a;
        String text2 = this.f();
        item.p(text2, message, text);
    }

    public void i(String message, String text) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.r item = C3.r.a;
        String text2 = this.f();
        item.e(text2, message, text);
    }

    public void info(String text) {
        C3.u$a.i((C3.u) this, text);
    }

    public void info(String text, Throwable throwable) {
        C3.u$a.j((C3.u) this, text, throwable);
    }

    public void j(String text) {
        C3.u$a.k((C3.u) this, text);
    }

    public void k(t7.a item) {
        C3.u$a.y((C3.u) this, item);
    }

    public void l(String message, String text) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.r item = C3.r.a;
        String text2 = this.f();
        item.o(text2, message, text);
    }

    public void m(String text, Throwable throwable) {
        C3.u$a.x((C3.u) this, text, throwable);
    }

    public void n(String text) {
        C3.u$a.w((C3.u) this, text);
    }

    public void o(t7.a item) {
        C3.u$a.m((C3.u) this, item);
    }

    public void p(String message, String text) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.r item = C3.r.a;
        String text2 = this.f();
        item.g(text2, message, text);
    }

    public void q(String message, String text) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        C3.r item = C3.r.a;
        String text2 = this.f();
        item.f(text2, message, text);
    }

    public void trace(String text) {
        C3.u$a.t((C3.u) this, text);
    }

    public void warn(String text) {
        C3.u$a.u((C3.u) this, text);
    }

    public void warn(String text, Throwable throwable) {
        C3.u$a.v((C3.u) this, text, throwable);
    }
}
