package f0;

/** CollectRequisiteExportResult.kt */
public final class a$a extends f0.a {
    public final f0.c b;

    public a$a(f0.c requisite) {
        super("The requisite for export is collected", (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) requisite, "requisite");
        this.b = requisite;
    }

    public final f0.c b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof f0.a$a;
            if (flag) {
                f0.a$a item = (f0.a$a) object;
                f0.c item2 = this.b;
                f0.c item3 = item.b;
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
        f0.c item = this.b;
        return item.hashCode();
    }

    public String toString() {
        f0.c item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequisiteIsCollected(requisite=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
