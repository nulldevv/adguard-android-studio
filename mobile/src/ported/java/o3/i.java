package o3;

/** FlowOperationStatus.kt */
public final class i {
    public final t7.a a;

    public i(t7.a isCancelled) {
        kotlin.jvm.internal.p.g((Object) isCancelled, "isCancelled");
        this.a = isCancelled;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o3.i;
            if (flag) {
                o3.i item = (o3.i) object;
                t7.a item2 = this.a;
                t7.a item3 = item.a;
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
        t7.a item = this.a;
        return item.hashCode();
    }

    public String toString() {
        t7.a item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FlowOperationStatus(isCancelled=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
