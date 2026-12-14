package f5;

/** PrimitiveConstructor.java */
public abstract class l {
    public final Class a;
    public final Class b;

    public l(Class type, Class type2) {
        this.a = type;
        this.b = type2;
    }

    public l(Class type, Class type2, f5.l$a item) {
        this(type, type2);
    }

    public static f5.l b(f5.l$b item, Class type, Class type2) {
        f5.l$a item2 = new f5.l$a(type, type2, item);
        return item2;
    }

    public abstract Object a(X4.g item);

    public Class c() {
        return this.a;
    }

    public Class d() {
        return this.b;
    }
}
