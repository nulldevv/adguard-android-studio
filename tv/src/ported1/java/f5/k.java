package f5;

/** ParametersSerializer.java */
public abstract class k {
    public final Class a;
    public final Class b;

    public k(Class type, Class type2) {
        this.a = type;
        this.b = type2;
    }

    public k(Class type, Class type2, f5.k$a item) {
        this(type, type2);
    }

    public static f5.k a(f5.k$b item, Class type, Class type2) {
        f5.k$a item2 = new f5.k$a(type, type2, item);
        return item2;
    }

    public Class b() {
        return this.a;
    }

    public Class c() {
        return this.b;
    }
}
