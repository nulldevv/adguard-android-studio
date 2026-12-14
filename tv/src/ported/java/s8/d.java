package s8;

/** SubstituteLoggingEvent.java */
public class d implements s8.c {
    public s8.b a;
    public r8.f b;
    public String c;
    public t8.j d;
    public String e;
    public String f;
    public Object[] g;
    public long h;
    public Throwable i;

    public d() {}

    public t8.j a() {
        return this.d;
    }

    public void b(Object[] array) {
        this.g = array;
    }

    public void c(s8.b item) {
        this.a = item;
    }

    public void d(t8.j item) {
        this.d = item;
    }

    public void e(String text) {
        this.c = text;
    }

    public void f(r8.f item) {
        this.b = item;
    }

    public void g(String text) {
        this.f = text;
    }

    public Object[] getArgumentArray() {
        return this.g;
    }

    public s8.b getLevel() {
        return this.a;
    }

    public r8.f getMarker() {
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
