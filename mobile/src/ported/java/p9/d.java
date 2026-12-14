package p9;

/** SubstituteLoggingEvent.java */
public class d implements p9.c {
    public p9.b a;
    public o9.f b;
    public String c;
    public q9.j d;
    public String e;
    public String f;
    public Object[] g;
    public long h;
    public Throwable i;

    public d() {}

    public q9.j a() {
        return this.d;
    }

    public void b(Object[] array) {
        this.g = array;
    }

    public void c(p9.b item) {
        this.a = item;
    }

    public void d(q9.j item) {
        this.d = item;
    }

    public void e(String text) {
        this.c = text;
    }

    public void f(o9.f item) {
        this.b = item;
    }

    public void g(String text) {
        this.f = text;
    }

    public Object[] getArgumentArray() {
        return this.g;
    }

    public p9.b getLevel() {
        return this.a;
    }

    public o9.f getMarker() {
        return this.b;
    }

    public String getMessage() {
        return this.f;
    }

    public Throwable getThrowable() {
        return this.i;
    }

    public void h(String text) {
        this.e = text;
    }

    public void i(Throwable throwable) {
        this.i = throwable;
    }

    public void j(long value) {
        this.h = value;
    }
}
