package j6;

import b6.g;
import b6.y;

/** KeyParser.java */
public abstract class b {
    public final r6.a a;
    public final Class b;

    public b(r6.a value, Class type) {
        this.a = value;
        this.b = type;
    }

    public b(r6.a value, Class type, b$a value2) {
        this(value, type);
    }

    public static b a(b$b value, r6.a value2, Class type) {
        return new b$a(value2, type, value);
    }

    public final r6.a b() {
        return this.a;
    }

    public final Class c() {
        return this.b;
    }

    public abstract g d(q value, y value2);
}
