package F;

/** FilteringPermissionsBundle.kt */
public final class a extends z1.m {
    public static final F.a$a n;
    public int m;

    static {
        F.a$a item = new F.a$a((kotlin.jvm.internal.h) null);
        n = item;
    }

    public a() {
        this(0, 1, (kotlin.jvm.internal.h) null);
    }

    public a(int value) {
        super((java.util.List) null, (Boolean) null, (Boolean) null, (Boolean) null, 15, (kotlin.jvm.internal.h) null);
        this.m = value;
    }

    public a(int value, int value2, kotlin.jvm.internal.h item) {
        this(((value2 & 1) != 0 ? -1 : value));
    }

    public a(int value, java.util.List packageNames, Boolean item, Boolean item2, Boolean item3) {
        this(value);
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        this.h(packageNames);
        this.g(item);
        this.e(item2);
        this.f(item3);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof F.a;
            if (flag) {
                boolean flag2 = super.equals(object);
                if (flag2) {
                    int value = this.m;
                    F.a item = (F.a) object;
                    int value2 = item.m;
                    if (value == value2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = super.hashCode();
        int value2 = (value * 31);
        int value3 = this.m;
        return (value2 + value3);
    }

    public final boolean i() {
        Boolean item = this.a();
        if (item == null) {
            return true;
        }
        boolean flag = item.booleanValue();
        return flag;
    }

    public final boolean j() {
        Boolean item = this.c();
        if (item == null) {
            return true;
        }
        boolean flag = item.booleanValue();
        return flag;
    }

    public final int k() {
        return this.m;
    }

    public String toString() {
        int value = this.m;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilteringPermissionsBundle(uid=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
