package Q3;

/** HttpRequestBody.kt */
public final class g$c implements Q3.g {
    public final String a;

    public g$c(String json) {
        kotlin.jvm.internal.p.g((Object) json, "json");
        this.a = json;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q3.g$c;
            if (flag) {
                Q3.g$c item = (Q3.g$c) object;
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

    public String getContentType() {
        return "application/json";
    }

    public int hashCode() {
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Json(json=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
