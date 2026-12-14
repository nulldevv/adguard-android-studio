package v2;

/** FilteringState.kt */
public final class k$c implements v2.k {
    public static final v2.k$c a;

    static {
        v2.k$c item = new v2.k$c();
        a = item;
    }

    public k$c() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.k$c;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -1375758347;
    }

    public String toString() {
        return "FilteringDisabledCanNotBeEnabled";
    }
}
