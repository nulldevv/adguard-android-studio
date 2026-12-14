package v2;

/** BaiduSuggestionResponse.kt */
public final class a$b implements X3.b {
    public static final v2.a$b$a i;
    public final String e;

    static {
        v2.a$b$a item = new v2.a$b$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a$b(String text) {
        this.e = text;
    }

    public final String a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.a$b;
            if (flag) {
                v2.a$b item = (v2.a$b) object;
                String text = this.e;
                String text2 = item.e;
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
        String text = this.e;
        if (text != null) {
            return text.hashCode();
        }
        return 0;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("q", text);
    }

    public String toString() {
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Suggestion(suggestion=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
