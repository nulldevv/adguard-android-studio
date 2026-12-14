package L6;

/** ReflectProperties.java */
public abstract class H$b {
    public static final Object e;

    static {
        L6.H$b$a item = new L6.H$b$a();
        e = item;
    }

    public H$b() {}

    public Object a(Object object) {
        if (object != null) {
            return object;
        }
        return L6.H$b.e;
    }

    public final Object b(Object object, Object object2) {
        return this.invoke();
    }

    public Object c(Object object) {
        Object object2 = L6.H$b.e;
        if (object != object2) {
            return object;
        }
        return null;
    }

    public abstract Object invoke();
}
