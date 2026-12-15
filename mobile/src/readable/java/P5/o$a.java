package P5;

import Z5.b;
import Z5.c;

/** TextKeyframeAnimation.java */
public class o$a extends c {
    public final b d;
    public final c e;
    public final R5.b f;
    public final o g;

    public o$a(o value, b value2, c value3, R5.b value4) {
        this.g = value;
        this.d = value2;
        this.e = value3;
        this.f = value4;
    }

    public Object a(b value) {
        return this.d(value);
    }

    public R5.b d(b value) {
        this.d.h(value.f(), value.a(), ((R5.b)value.g()).a, ((R5.b)value.b()).a, value.d(), value.c(), value.e());
        String text = (String)this.e.a(this.d);
        Object value2;
        if (value.c() == 1.0F) {
            value2 = value.b();
        } else {
            value2 = value.g();
        }

        value2 = (R5.b)value2;
        this.f
            .a(
                text,
                ((R5.b)value2).b,
                ((R5.b)value2).c,
                ((R5.b)value2).d,
                ((R5.b)value2).e,
                ((R5.b)value2).f,
                ((R5.b)value2).g,
                ((R5.b)value2).h,
                ((R5.b)value2).i,
                ((R5.b)value2).j,
                ((R5.b)value2).k
            );
        return this.f;
    }
}
