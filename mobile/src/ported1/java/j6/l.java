package j6;

/** PrimitiveConstructor.java */
public abstract class l {
    public final Class a;
    public final Class b;

    public l(Class type, Class type2) {
        this.a = type;
        this.b = type2;
    }

    public l(Class type, Class type2, j6.l$a item) {
        this(type, type2);
    }

    public static j6.l b(j6.l$b item, Class type, Class type2) {
        j6.l$a item2 = new j6.l$a(type, type2, item);
        return item2;
    }

    public abstract Object a(b6.g item);

    public Class c() {
        return this.a;
    }

    public Class d() {
        return this.b;
    }
}
