package z8;

/** LockBasedStorageManager.java */
public class f$g {
    public final Object a;
    public final t7.a b;

    public f$g(Object object, t7.a item) {
        this.a = object;
        this.b = item;
    }

    public static t7.a a(z8.f$g item) {
        return item.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = this.getClass();
            Class type2 = object.getClass();
            if (type == type2) {
                z8.f$g item = (z8.f$g) object;
                Object object2 = this.a;
                Object object3 = item.a;
                boolean flag = object2.equals(object3);
                if (flag) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object object = this.a;
        return object.hashCode();
    }
}
