package r2;

/** FlowOperationStatus.kt */
public final class i {
    public final B6.a a;

    public i(B6.a isCancelled) {
        kotlin.jvm.internal.p.f((Object) isCancelled, "isCancelled");
        this.a = isCancelled;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof r2.i;
            if (flag) {
                r2.i item = (r2.i) object;
                B6.a item2 = this.a;
                B6.a item3 = item.a;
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
        B6.a item = this.a;
        return item.hashCode();
    }

    public String toString() {
        B6.a item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FlowOperationStatus(isCancelled=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
