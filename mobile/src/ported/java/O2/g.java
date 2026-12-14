package O2;

/** ExportUiState.kt */
public final class g implements O2.f {
    public static final O2.g a;

    static {
        O2.g item = new O2.g();
        a = item;
    }

    public g() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.g;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x36f18f0d;
    }

    public String toString() {
        return "UnableToExport";
    }
}
