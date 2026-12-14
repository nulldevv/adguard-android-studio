package z8;

/** LockBasedStorageManager.java */
public class f$o {
    public final Object a;
    public final boolean b;

    static {

    }

    public f$o(Object object, boolean flag) {
        this.a = object;
        this.b = flag;
    }

    public static z8.f$o a() {
        return new z8.f$o((Object) null, true);
    }

    public static z8.f$o d(Object object) {
        return new z8.f$o(object, false);
    }

    public Object b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    public String toString() {
        boolean flag = this.c();
        if (!flag) {
            Object object = this.a;
            return String.valueOf(object);
        }
        return "FALL_THROUGH";
    }
}
