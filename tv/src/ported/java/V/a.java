package V;

/** IntegrationSettingsImpExData.kt */
public final class a implements a3.b {
    public static final V.a$a i;
    public final Boolean e;

    static {
        V.a$a item = new V.a$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a(Boolean item) {
        this.e = item;
    }

    public final V.a a(Boolean item) {
        return new V.a(item);
    }

    public final Boolean b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V.a;
            if (flag) {
                V.a item = (V.a) object;
                Boolean item2 = this.e;
                Boolean item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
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
        Boolean item = this.e;
        if (item != null) {
            return item.hashCode();
        }
        return 0;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.IntegrationEnabled;
        String text = item.getIdentifier();
        Boolean item2 = this.e;
        view.l(text, item2);
    }

    public String toString() {
        Boolean item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IntegrationSettingsImpExData(integrationEnabled=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
