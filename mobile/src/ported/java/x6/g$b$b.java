package x6;

/** VideoIdParser.kt */
public final class g$b$b implements x6.g$b {
    public final String a;
    public final x6.g$a b;

    public g$b$b(String url, x6.g$a linkType) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        kotlin.jvm.internal.p.g((Object) linkType, "linkType");
        this.a = url;
        this.b = linkType;
    }

    public final x6.g$a a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof x6.g$b$b;
            if (flag) {
                x6.g$b$b item = (x6.g$b$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    x6.g$a item2 = this.b;
                    x6.g$a item3 = item.b;
                    if (item2 == item3) {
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
        x6.g$a item = this.b;
        int value3 = item.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        String text = this.a;
        x6.g$a item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Redirect(url=");
        stringBuilder.append(text);
        stringBuilder.append(", linkType=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
