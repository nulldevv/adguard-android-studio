package l9;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import l9.f$a$a;
import l9.i$b;
import l9.i$c;

/** Document.java */
public class f$a implements Cloneable {
    public i$c e = i$c.base;
    public Charset i;
    public ThreadLocal j = new ThreadLocal();
    public i$b k;
    public boolean l = true;
    public boolean m = false;
    public int n = 1;
    public f$a$a o = f$a$a.html;

    public f$a() {
        this.c(Charset.forName("UTF8"));
    }

    public Charset a() {
        return this.i;
    }

    public f$a b(String string2) {
        this.c(Charset.forName(string2));
        return this;
    }

    public f$a c(Charset charset) {
        this.i = charset;
        return this;
    }

    public Object clone() {
        return this.d();
    }

    public f$a d() {
        f$a f$a;
        try {
            f$a = (f$a)super.clone();
            f$a.b(this.i.name());
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new RuntimeException(cloneNotSupportedException);
        }
        f$a.e = i$c.valueOf(this.e.name());
        return f$a;
    }

    public CharsetEncoder e() {
        CharsetEncoder charsetEncoder = (CharsetEncoder)this.j.get();
        if (charsetEncoder == null) {
            charsetEncoder = this.i();
        }
        return charsetEncoder;
    }

    public i$c f() {
        return this.e;
    }

    public int g() {
        return this.n;
    }

    public boolean h() {
        return this.m;
    }

    public CharsetEncoder i() {
        CharsetEncoder charsetEncoder = this.i.newEncoder();
        this.j.set(charsetEncoder);
        this.k = i$b.byName(charsetEncoder.charset().name());
        return charsetEncoder;
    }

    public boolean j() {
        return this.l;
    }

    public f$a$a k() {
        return this.o;
    }

    public f$a l(f$a$a f$a$a) {
        this.o = f$a$a;
        return this;
    }
}
