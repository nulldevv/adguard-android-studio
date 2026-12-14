package p8;

/** DeprecationInfo.kt */
public abstract class a implements Comparable {
    public a() {}

    public int c(p8.a other) {
        kotlin.jvm.internal.p.g((Object) other, "other");
        p8.b item = this.d();
        p8.b item2 = other.d();
        int value = ((Enum) item).compareTo((Enum) item2);
        if (value != 0) {
            return value;
        }
        boolean flag = this.e();
        if (flag) {
            return value;
        }
        boolean flag2 = other.e();
        if (!flag2) {
            return value;
        }
        return 1;
    }

    public int compareTo(Object object) {
        p8.a item = (p8.a) object;
        return this.c(item);
    }

    public abstract p8.b d();

    public abstract boolean e();
}
