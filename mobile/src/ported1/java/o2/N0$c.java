package o2;

/** ToggleOutcome.kt */
public final class N0$c extends o2.N0 {
    public final o2.w0 a;

    public N0$c(o2.w0 request) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) request, "request");
        this.a = request;
    }

    public final o2.w0 a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.N0$c;
            if (flag) {
                o2.N0$c item = (o2.N0$c) object;
                o2.w0 item2 = this.a;
                o2.w0 item3 = item.a;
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
        o2.w0 item = this.a;
        return item.hashCode();
    }

    public String toString() {
        o2.w0 item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConfirmationRequired(request=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
