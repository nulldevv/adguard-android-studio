package V7;

/** Regex.kt */
public final class g {
    public final String a;
    public final H6.h b;

    public g(String value, H6.h range) {
        kotlin.jvm.internal.p.f((Object) value, "value");
        kotlin.jvm.internal.p.f((Object) range, "range");
        this.a = value;
        this.b = range;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V7.g;
            if (flag) {
                V7.g item = (V7.g) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    H6.h item2 = this.b;
                    H6.h item3 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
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
        H6.h item = this.b;
        int value3 = item.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MatchGroup(value=");
        String text = this.a;
        stringBuilder.append(text);
        stringBuilder.append(", range=");
        H6.h item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
