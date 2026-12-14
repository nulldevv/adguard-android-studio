package x6;

/** VideoIdParser.kt */
public final class g$b$c implements x6.g$b {
    public final String a;
    public final float b;

    public g$b$c(String id, float value) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        this.a = id;
        this.b = value;
    }

    public final String a() {
        return this.a;
    }

    public final float b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof x6.g$b$c;
            if (flag) {
                x6.g$b$c item = (x6.g$b$c) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    float value = this.b;
                    float value2 = item.b;
                    int value3 = Float.compare(value, value2);
                    if (value3 == 0) {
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
        float value3 = this.b;
        int value4 = Float.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        String text = this.a;
        float value = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Success(id=");
        stringBuilder.append(text);
        stringBuilder.append(", timeCode=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
