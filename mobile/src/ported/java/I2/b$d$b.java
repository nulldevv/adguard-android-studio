package I2;

/** AboutLicenseViewModel.kt */
public final class b$d$b implements I2.b$d {
    public static final I2.b$d$b a;

    static {
        I2.b$d$b item = new I2.b$d$b();
        a = item;
    }

    public b$d$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.b$d$b;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x63be5791;
    }

    public String toString() {
        return "FailedResetLicense";
    }
}
