package x6;

/** JDK8PlatformImplementations.kt */
public class a extends w6.a {
    public a() {
        super();
    }

    public F6.c b() {
        boolean flag = this.c(34);
        if (!flag) {
            return super.b();
        }
        G6.a item = new G6.a();
        return item;
    }

    public final boolean c(int value) {
        Integer integer = x6.a$a.b;
        if (integer == null) {
            return true;
        }
        int value2 = integer.intValue();
        if (value2 < value) {
            return false;
        }
        return true;
    }
}
