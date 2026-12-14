package b2;

/** TvResetLicenseViewModel.kt */
public final class D$a {
    public final boolean a;

    public D$a(boolean flag) {
        this.a = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.D$a;
            if (flag) {
                b2.D$a item = (b2.D$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        return Boolean.hashCode(flag);
    }

    public String toString() {
        boolean flag = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(failedResetLicense=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
