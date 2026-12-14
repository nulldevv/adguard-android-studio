package f5;

/** ParametersParser.java */
public abstract class j {
    public final n5.a a;
    public final Class b;

    public j(n5.a item, Class type) {
        this.a = item;
        this.b = type;
    }

    public j(n5.a item, Class type, f5.j$a item2) {
        this(item, type);
    }

    public static f5.j a(f5.j$b item, n5.a item2, Class type) {
        f5.j$a item3 = new f5.j$a(item2, type, item);
        return item3;
    }

    public final n5.a b() {
        return this.a;
    }

    public final Class c() {
        return this.b;
    }
}
