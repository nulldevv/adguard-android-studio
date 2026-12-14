package b2;

/** TvAdGuardVpnViewModel.kt */
public final class c$e$b implements b2.c$e {
    public final String a;
    public final String b;

    public c$e$b(String packageName, String downloadUrl) {
        kotlin.jvm.internal.p.f((Object) packageName, "packageName");
        kotlin.jvm.internal.p.f((Object) downloadUrl, "downloadUrl");
        this.a = packageName;
        this.b = downloadUrl;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.c$e$b;
            if (flag) {
                b2.c$e$b item = (b2.c$e$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                    if (flag3) {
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
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RedirectToMarket(packageName=");
        stringBuilder.append(text);
        stringBuilder.append(", downloadUrl=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
