package b2;

/** TvDialogQrLogInViewModel.kt */
public final class q$b {
    public final boolean a;
    public final String b;

    public q$b(boolean flag, String activateLicenseUrl) {
        kotlin.jvm.internal.p.f((Object) activateLicenseUrl, "activateLicenseUrl");
        this.a = flag;
        this.b = activateLicenseUrl;
    }

    public final String a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.q$b;
            if (flag) {
                b2.q$b item = (b2.q$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag4 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                    if (flag4) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        String text = this.b;
        int value3 = text.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        boolean flag = this.a;
        String text = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(processed=");
        stringBuilder.append(flag);
        stringBuilder.append(", activateLicenseUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
