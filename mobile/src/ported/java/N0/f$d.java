package N0;

/** LicenseActivationState.kt */
public final class f$d implements N0.f {
    public static final N0.f$d a;

    static {
        N0.f$d item = new N0.f$d();
        a = item;
    }

    public f$d() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.f$d;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -587402426;
    }

    public String toString() {
        return "NoAvailableLicenses";
    }
}
