package v2;

/** PrivateBrowserDialog.kt */
public final class p$h extends v2.p {
    public final String a;

    public p$h(String url) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) url, "url");
        this.a = url;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.p$h;
            if (flag) {
                v2.p$h item = (v2.p$h) object;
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
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShareYouTube(url=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
