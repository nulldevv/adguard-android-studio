package b2;

/** TvLogInViewModel.kt */
public final class y$d {
    public final String a;
    public final String b;
    public final String c;

    public y$d(String activateTrialUrl, String buyLicenseUrl, String activateLicenseUrl) {
        kotlin.jvm.internal.p.f((Object) activateTrialUrl, "activateTrialUrl");
        kotlin.jvm.internal.p.f((Object) buyLicenseUrl, "buyLicenseUrl");
        kotlin.jvm.internal.p.f((Object) activateLicenseUrl, "activateLicenseUrl");
        this.a = activateTrialUrl;
        this.b = buyLicenseUrl;
        this.c = activateLicenseUrl;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.y$d;
            if (flag) {
                b2.y$d item = (b2.y$d) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.c;
                        String text6 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
                        if (flag4) {
                            return true;
                        }
                        return false;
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
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text3 = this.c;
        int value6 = text3.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Links(activateTrialUrl=");
        stringBuilder.append(text);
        stringBuilder.append(", buyLicenseUrl=");
        stringBuilder.append(text2);
        stringBuilder.append(", activateLicenseUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
