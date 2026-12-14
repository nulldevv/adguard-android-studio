package j0;

/** CollectRequisiteExportResult.kt */
public final class a$a extends j0.a {
    public final j0.d b;

    public a$a(j0.d requisite) {
        super("The requisite for export is collected", (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) requisite, "requisite");
        this.b = requisite;
    }

    public final j0.d b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof j0.a$a;
            if (flag) {
                j0.a$a item = (j0.a$a) object;
                j0.d item2 = this.b;
                j0.d item3 = item.b;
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
        j0.d item = this.b;
        return item.hashCode();
    }

    public String toString() {
        j0.d item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequisiteIsCollected(requisite=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
