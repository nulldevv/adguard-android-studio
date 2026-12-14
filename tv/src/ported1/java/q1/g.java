package q1;

/** PersistentFilteringLogData.kt */
public final class g {
    public final String a;
    public long b;

    public g(String event) {
        kotlin.jvm.internal.p.f((Object) event, "event");
        this.a = event;
    }

    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final void c(long value) {
        this.b = value;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof q1.g;
            if (flag) {
                q1.g item = (q1.g) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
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
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PersistentFilteringLogData(event=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
