package j0;

/** CollectRequisiteImportResult.kt */
public final class b$b extends j0.b {
    public final j0.e b;

    public b$b(j0.e requisite) {
        super("The requisite for import is collected", (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) requisite, "requisite");
        this.b = requisite;
    }

    public final j0.e b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof j0.b$b;
            if (flag) {
                j0.b$b item = (j0.b$b) object;
                j0.e item2 = this.b;
                j0.e item3 = item.b;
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
        j0.e item = this.b;
        return item.hashCode();
    }

    public String toString() {
        j0.e item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequisiteIsCollected(requisite=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
