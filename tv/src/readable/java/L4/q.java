package L4;

import L4.a;
import V4.c;
import java.util.Collections;

/** ValueCallbackKeyframeAnimation.java */
public class q extends a {
    public final Object i;

    public q(c c3) {
        this(c3, null);
    }

    public q(c c3, Object object) {
        super(Collections.emptyList());
        this.n(c3);
        this.i = object;
    }

    public float c() {
        return 1.0f;
    }

    public Object h() {
        c c3 = this.e;
        Object object = this.i;
        return c3.b(0.0f, 0.0f, object, object, this.f(), this.f(), this.f());
    }

    public Object i(V4.a a4, float f3) {
        return this.h();
    }

    public void k() {
        if (this.e != null) {
            super.k();
        }
    }

    public void m(float f3) {
        this.d = f3;
    }
}
