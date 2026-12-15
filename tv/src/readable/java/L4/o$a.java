package L4;

import V4.b;
import V4.c;

/** TextKeyframeAnimation.java */
public class o$a extends c {
    public final b d;
    public final c e;
    public final N4.b f;
    public final o g;

    public o$a(o value, b value2, c value3, N4.b value4) {
        this.g = value;
        this.d = value2;
        this.e = value3;
        this.f = value4;
    }

    public Object a(b value) {
        return this.d(value);
    }

    public N4.b d(b value) {
        this.d.h(value.f(), value.a(), ((N4.b)value.g()).a, ((N4.b)value.b()).a, value.d(), value.c(), value.e());
        String text = (String)this.e.a(this.d);
        Object value2;
        if (value.c() == 1.0F) {
            value2 = value.b();
        } else {
            value2 = value.g();
        }

        value2 = (N4.b)value2;
        this.f
            .a(
                text,
                ((N4.b)value2).b,
                ((N4.b)value2).c,
                ((N4.b)value2).d,
                ((N4.b)value2).e,
                ((N4.b)value2).f,
                ((N4.b)value2).g,
                ((N4.b)value2).h,
                ((N4.b)value2).i,
                ((N4.b)value2).j,
                ((N4.b)value2).k
            );
        return this.f;
    }
}
