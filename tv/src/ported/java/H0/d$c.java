package H0;

/** LicenseActivationState.kt */
public final class d$c implements H0.d {
    public final String a;

    public d$c(String text) {
        this.a = text;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.d$c;
            if (flag) {
                H0.d$c item = (H0.d$c) object;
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
        stringBuilder.append("LicenseMaxedOut(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
