package p7;

/** JDK8PlatformImplementations.kt */
public class a extends o7.a {
    public a() {
        super();
    }

    public x7.c b() {
        boolean flag = this.c(34);
        if (!flag) {
            return super.b();
        }
        y7.a item = new y7.a();
        return item;
    }

    public final boolean c(int value) {
        Integer integer = p7.a$a.b;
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
