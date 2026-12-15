package b8;

import b8.r$a$b;
import kotlin.jvm.internal.h;

/** KotlinClassFinder.kt */
public abstract class r$a {
    public r$a() {
    }

    public r$a(h value) {
        this();
    }

    public final t a() {
        boolean flag = this instanceof r$a$b;
        t value = null;
        r$a$b value2;
        if (flag) {
            value2 = (r$a$b)this;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            value = value2.b();
        }

        return value;
    }
}
