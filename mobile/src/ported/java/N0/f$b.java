package N0;

/** LicenseActivationState.kt */
public final class f$b implements N0.f {
    public final String a;

    public f$b(String text) {
        this.a = text;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.f$b;
            if (flag) {
                N0.f$b item = (N0.f$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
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
