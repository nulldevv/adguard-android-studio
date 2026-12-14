package x7;

/** DeprecationInfo.kt */
public abstract class a implements Comparable {
    public a() {}

    public int compareTo(Object object) {
        x7.a item = (x7.a) object;
        return this.d(item);
    }

    public int d(x7.a other) {
        kotlin.jvm.internal.p.f((Object) other, "other");
        x7.b item = this.e();
        x7.b item2 = other.e();
        int value = ((Enum) item).compareTo((Enum) item2);
        if (value != 0) {
            return value;
        }
        boolean flag = this.f();
        if (flag) {
            return value;
        }
        boolean flag2 = other.f();
        if (!flag2) {
            return value;
        }
        return 1;
    }

    public abstract x7.b e();

    public abstract boolean f();
}
