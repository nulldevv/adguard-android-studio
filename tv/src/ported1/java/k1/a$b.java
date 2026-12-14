package k1;

/** CompaniesDescriptionsJson.kt */
public final class a$b implements a3.b {
    public static final k1.a$b$a i;
    public String e;

    static {
        k1.a$b$a item = new k1.a$b$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a$b(String description) {
        kotlin.jvm.internal.p.f((Object) description, "description");
        this.e = description;
    }

    public final String a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof k1.a$b;
            if (flag) {
                k1.a$b item = (k1.a$b) object;
                String text = this.e;
                String text2 = item.e;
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
        String text = this.e;
        return text.hashCode();
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("description", text);
    }

    public String toString() {
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CompanyDescriptionJson(description=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
