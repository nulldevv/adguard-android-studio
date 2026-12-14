package D7;

/** ReflectProperties.java */
public abstract class H$b {
    public static final Object e;

    static {
        D7.H$b$a item = new D7.H$b$a();
        e = item;
    }

    public H$b() {}

    public Object a(Object object) {
        if (object != null) {
            return object;
        }
        return D7.H$b.e;
    }

    public final Object b(Object object, Object object2) {
        return this.invoke();
    }

    public Object c(Object object) {
        Object object2 = D7.H$b.e;
        if (object != object2) {
            return object;
        }
        return null;
    }

    public abstract Object invoke();
}
