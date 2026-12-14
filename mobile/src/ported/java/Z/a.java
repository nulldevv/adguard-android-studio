package Z;

/** IntegrationSettingsImpExData.kt */
public final class a implements X3.b {
    public static final Z.a$a i;
    public final Boolean e;

    static {
        Z.a$a item = new Z.a$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a(Boolean item) {
        this.e = item;
    }

    public final Z.a a(Boolean item) {
        return new Z.a(item);
    }

    public final Boolean b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Z.a;
            if (flag) {
                Z.a item = (Z.a) object;
                Boolean item2 = this.e;
                Boolean item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.IntegrationEnabled;
        String text = item.getIdentifier();
        Boolean item2 = this.e;
        view.o(text, item2);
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
