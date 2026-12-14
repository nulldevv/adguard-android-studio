package j6;

/** ParametersParser.java */
public abstract class j {
    public final r6.a a;
    public final Class b;

    public j(r6.a item, Class type) {
        this.a = item;
        this.b = type;
    }

    public j(r6.a item, Class type, j6.j$a item2) {
        this(item, type);
    }

    public static j6.j a(j6.j$b item, r6.a item2, Class type) {
        j6.j$a item3 = new j6.j$a(item2, type, item);
        return item3;
    }

    public final r6.a b() {
        return this.a;
    }

    public final Class c() {
        return this.b;
    }
}
