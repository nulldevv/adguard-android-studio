package b9;

/** BlockStartImpl.java */
public class d extends g9.f {
    public final g9.d[] a;
    public int b;
    public int c;
    public boolean d;

    public d(g9.d[] array) {
        super();
        this.b = -1;
        this.c = -1;
        this.d = false;
        this.a = array;
    }

    public g9.f a(int value) {
        this.c = value;
        return this;
    }

    public g9.f b(int value) {
        this.b = value;
        return this;
    }

    public g9.f e() {
        this.d = true;
        return this;
    }

    public g9.d[] f() {
        return this.a;
    }

    public int g() {
        return this.c;
    }

    public int h() {
        return this.b;
    }

    public boolean i() {
        return this.d;
    }
}
