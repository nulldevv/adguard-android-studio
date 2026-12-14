package y2;

/** DeepLinkAction.kt */
public final class c$b implements y2.c {
    public final String a;

    public c$b(String url) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        this.a = url;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof y2.c$b;
            if (flag) {
                y2.c$b item = (y2.c$b) object;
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
        stringBuilder.append("AddCustomFilter(url=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
