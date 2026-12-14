package H;

/** CustomFirewallRuleBundle.kt */
public final class u extends z1.l {
    public static final H.u$a o;
    public final int n;

    static {
        H.u$a item = new H.u$a((kotlin.jvm.internal.h) null);
        o = item;
    }

    public u(int value) {
        super((java.util.List) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, 63, (kotlin.jvm.internal.h) null);
        this.n = value;
    }

    public u(int value, java.util.List packageNames, Boolean item, Boolean item2, Boolean item3, Boolean item4, Boolean item5) {
        this(value);
        kotlin.jvm.internal.p.g((Object) packageNames, "packageNames");
        this.n(packageNames);
        this.i(item);
        this.j(item2);
        this.k(item3);
        this.l(item4);
        this.m(item5);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H.u;
            if (flag) {
                boolean flag2 = super.equals(object);
                if (flag2) {
                    int value = this.n;
                    H.u item = (H.u) object;
                    int value2 = item.n;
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
        int value3 = this.n;
        return (value2 + value3);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        super.serialize(view);
        int value = this.n;
        Integer integer = Integer.valueOf(value);
        view.j("uid", integer);
    }
}
