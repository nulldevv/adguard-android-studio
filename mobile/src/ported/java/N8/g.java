package N8;

/** Regex.kt */
public final class g {
    public final String a;
    public final z7.h b;

    public g(String value, z7.h range) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        kotlin.jvm.internal.p.g((Object) range, "range");
        this.a = value;
        this.b = range;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N8.g;
            if (flag) {
                N8.g item = (N8.g) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    z7.h item2 = this.b;
                    z7.h item3 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        z7.h item = this.b;
        int value3 = item.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MatchGroup(value=");
        String text = this.a;
        stringBuilder.append(text);
        stringBuilder.append(", range=");
        z7.h item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
