package o2;

/** CatalogRow.kt */
public final class k {
    public final o2.y0 a;
    public final o2.s0 b;

    public k(o2.y0 descriptor, o2.s0 snapshot) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) snapshot, "snapshot");
        this.a = descriptor;
        this.b = snapshot;
    }

    public final o2.y0 a() {
        return this.a;
    }

    public final o2.s0 b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.k;
            if (flag) {
                o2.k item = (o2.k) object;
                o2.y0 item2 = this.a;
                o2.y0 item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    o2.s0 item4 = this.b;
                    o2.s0 item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        o2.y0 item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        o2.s0 item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        o2.y0 item = this.a;
        o2.s0 item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CatalogRow(descriptor=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", snapshot=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
