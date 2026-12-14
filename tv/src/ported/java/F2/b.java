package F2;

/** DefaultLogger.kt */
public final class b implements F2.u {
    public final String a;

    public b(String label) {
        kotlin.jvm.internal.p.f((Object) label, "label");
        this.a = label;
    }

    public void a(String text) {
        F2.u$a.g((F2.u) this, text);
    }

    public void b(B6.a item) {
        F2.u$a.f((F2.u) this, item);
    }

    public void c(String text, Throwable throwable) {
        F2.u$a.h((F2.u) this, text, throwable);
    }

    public boolean d() {
        return F2.u$a.m((F2.u) this);
    }

    public void debug(String text) {
        F2.u$a.b((F2.u) this, text);
    }

    public void debug(String text, Throwable throwable) {
        F2.u$a.c((F2.u) this, text, throwable);
    }

    public void e(B6.a item) {
        F2.u$a.a((F2.u) this, item);
    }

    public void error(String text) {
        F2.u$a.d((F2.u) this, text);
    }

    public void error(String text, Throwable throwable) {
        F2.u$a.e((F2.u) this, text, throwable);
    }

    public String f() {
        return this.a;
    }

    public void g(String message, String text) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.r item = F2.r.a;
        String text2 = this.f();
        item.p(text2, message, text);
    }

    public void h(String message, String text) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.r item = F2.r.a;
        String text2 = this.f();
        item.e(text2, message, text);
    }

    public void i(String text) {
        F2.u$a.k((F2.u) this, text);
    }

    public void info(String text) {
        F2.u$a.i((F2.u) this, text);
    }

    public void info(String text, Throwable throwable) {
        F2.u$a.j((F2.u) this, text, throwable);
    }

    public void j(String message, String text) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.r item = F2.r.a;
        String text2 = this.f();
        item.o(text2, message, text);
    }

    public void k(B6.a item) {
        F2.u$a.v((F2.u) this, item);
    }

    public void l(String text) {
        F2.u$a.w((F2.u) this, text);
    }

    public void m(String message, String text) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.r item = F2.r.a;
        String text2 = this.f();
        item.g(text2, message, text);
    }

    public void n(Throwable throwable, B6.a item) {
        F2.u$a.l((F2.u) this, throwable, item);
    }

    public void o(String message, String text) {
        kotlin.jvm.internal.p.f((Object) message, "message");
        F2.r item = F2.r.a;
        String text2 = this.f();
        item.f(text2, message, text);
    }

    public void trace(String text) {
        F2.u$a.s((F2.u) this, text);
    }

    public void warn(String text) {
        F2.u$a.t((F2.u) this, text);
    }

    public void warn(String text, Throwable throwable) {
        F2.u$a.u((F2.u) this, text, throwable);
    }
}
