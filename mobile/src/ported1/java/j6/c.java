package j6;

/** KeySerializer.java */
public abstract class c {
    public final Class a;
    public final Class b;

    public c(Class type, Class type2) {
        this.a = type;
        this.b = type2;
    }

    public c(Class type, Class type2, j6.c$a item) {
        this(type, type2);
    }

    public static j6.c a(j6.c$b item, Class type, Class type2) {
        j6.c$a item2 = new j6.c$a(type, type2, item);
        return item2;
    }

    public Class b() {
        return this.a;
    }

    public Class c() {
        return this.b;
    }
}
