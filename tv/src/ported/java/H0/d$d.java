package H0;

/** LicenseActivationState.kt */
public final class d$d implements H0.d {
    public static final H0.d$d a;

    static {
        H0.d$d item = new H0.d$d();
        a = item;
    }

    public d$d() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.d$d;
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
