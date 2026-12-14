package v2;

/** FilteringState.kt */
public final class k$d implements v2.k {
    public static final v2.k$d a;

    static {
        v2.k$d item = new v2.k$d();
        a = item;
    }

    public k$d() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.k$d;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x11c4e398;
    }

    public String toString() {
        return "FilteringEnabledCanBeDisabled";
    }
}
