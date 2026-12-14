package j8;

/** BlockStartImpl.java */
public class d extends o8.f {
    public final o8.d[] a;
    public int b;
    public int c;
    public boolean d;

    public d(o8.d[] array) {
        super();
        this.b = -1;
        this.c = -1;
        this.d = false;
        this.a = array;
    }

    public o8.f a(int value) {
        this.c = value;
        return this;
    }

    public o8.f b(int value) {
        this.b = value;
        return this;
    }

    public o8.f e() {
        this.d = true;
        return this;
    }

    public o8.d[] f() {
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
