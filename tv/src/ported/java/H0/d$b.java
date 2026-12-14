package H0;

/** LicenseActivationState.kt */
public final class d$b implements H0.d {
    public final String a;

    public d$b(String text) {
        this.a = text;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.d$b;
            if (flag) {
                H0.d$b item = (H0.d$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.a;
        if (text != null) {
            return text.hashCode();
        }
        return 0;
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LicenseExpired(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
