package f5;

import X4.g;
import X4.y;

/** KeyParser.java */
public abstract class b {
    public final n5.a a;
    public final Class b;

    public b(n5.a value, Class type) {
        this.a = value;
        this.b = type;
    }

    public b(n5.a value, Class type, b$a value2) {
        this(value, type);
    }

    public static b a(b$b value, n5.a value2, Class type) {
        return new b$a(value2, type, value);
    }

    public final n5.a b() {
        return this.a;
    }

    public final Class c() {
        return this.b;
    }

    public abstract g d(q value, y value2);
}
