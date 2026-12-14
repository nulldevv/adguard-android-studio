package v2;

/** FilteringState.kt */
public final class k$e implements v2.k {
    public static final v2.k$e a;

    static {
        v2.k$e item = new v2.k$e();
        a = item;
    }

    public k$e() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.k$e;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -1682104135;
    }

    public String toString() {
        return "FilteringEnabledCanNotBeDisabled";
    }
}
