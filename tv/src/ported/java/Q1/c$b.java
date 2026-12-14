package Q1;

/** DeepLinkAction.kt */
public final class c$b implements Q1.c {
    public final String a;

    public c$b(String url) {
        kotlin.jvm.internal.p.f((Object) url, "url");
        this.a = url;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q1.c$b;
            if (flag) {
                Q1.c$b item = (Q1.c$b) object;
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
