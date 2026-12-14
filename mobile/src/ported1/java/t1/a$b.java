package t1;

/** CompaniesDescriptionsJson.kt */
public final class a$b implements X3.b {
    public static final t1.a$b$a i;
    public String e;

    static {
        t1.a$b$a item = new t1.a$b$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a$b(String description) {
        kotlin.jvm.internal.p.g((Object) description, "description");
        this.e = description;
    }

    public final String a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof t1.a$b;
            if (flag) {
                t1.a$b item = (t1.a$b) object;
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
        return text.hashCode();
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("description", text);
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
