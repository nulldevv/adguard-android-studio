package I0;

/** OutboundProxyPermissionBundle.kt */
public final class g extends z1.n {
    public static final I0.g$a k;
    public int j;

    static {
        I0.g$a item = new I0.g$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public g() {
        this(0, 1, (kotlin.jvm.internal.h) null);
    }

    public g(int value) {
        super((java.util.List) null, (Boolean) null, 3, (kotlin.jvm.internal.h) null);
        this.j = value;
    }

    public g(int value, int value2, kotlin.jvm.internal.h item) {
        this(((value2 & 1) != 0 ? -1 : value));
    }

    public g(int value, java.util.List packageNames, Boolean item) {
        this(value);
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        this.e(packageNames);
        this.f(item);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I0.g;
            if (flag) {
                boolean flag2 = super.equals(object);
                if (flag2) {
                    int value = this.j;
                    I0.g item = (I0.g) object;
                    int value2 = item.j;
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

    public final boolean g() {
        Boolean item = this.d();
        if (item == null) {
            return true;
        }
        boolean flag = item.booleanValue();
        return flag;
    }

    public int hashCode() {
        int value = super.hashCode();
        int value2 = (value * 31);
        int value3 = this.j;
        return (value2 + value3);
    }

    public String toString() {
        int value = this.j;
        java.util.List list = this.c();
        Boolean item = this.d();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OutboundProxyPermissionBundle(uid=");
        stringBuilder.append(value);
        stringBuilder.append(", packageNames=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", processThroughOutboundProxy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
