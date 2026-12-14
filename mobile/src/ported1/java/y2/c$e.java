package y2;

/** DeepLinkAction.kt */
public final class c$e implements y2.c {
    public final String a;

    public c$e(String uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        this.a = uri;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof y2.c$e;
            if (flag) {
                y2.c$e item = (y2.c$e) object;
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
        stringBuilder.append("AddExtension(uri=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
