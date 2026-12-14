package G;

/** FilteringLogManager.kt */
public final class n$e implements X3.b {
    public final long e;
    public final G.h i;

    public n$e(long value, G.h event) {
        kotlin.jvm.internal.p.g((Object) event, "event");
        this.e = value;
        this.i = event;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof G.n$e;
            if (flag) {
                G.n$e item = (G.n$e) object;
                long value = this.e;
                long value2 = item.e;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    G.h item2 = this.i;
                    G.h item3 = item.i;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                    if (flag2) {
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
        long value = this.e;
        int value2 = Long.hashCode(value);
        int value3 = (value2 * 31);
        G.h item = this.i;
        int value4 = item.hashCode();
        return (value3 + value4);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        long value = this.e;
        Long item = Long.valueOf(value);
        view.f("id", item);
        G.h item2 = this.i;
        view.c("event", (X3.b) item2);
    }

    public String toString() {
        long value = this.e;
        G.h item = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExportItem(id=");
        stringBuilder.append(value);
        stringBuilder.append(", event=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
