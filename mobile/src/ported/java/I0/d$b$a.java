package I0;

/** OutboundProxyManager.kt */
public final class d$b$a {
    public final I0.c a;

    public d$b$a(I0.c selectedOutboundProxy) {
        kotlin.jvm.internal.p.g((Object) selectedOutboundProxy, "selectedOutboundProxy");
        this.a = selectedOutboundProxy;
    }

    public final I0.c a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I0.d$b$a;
            if (flag) {
                I0.d$b$a item = (I0.d$b$a) object;
                I0.c item2 = this.a;
                I0.c item3 = item.a;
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
        I0.c item = this.a;
        return item.hashCode();
    }

    public String toString() {
        I0.c item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OutboundProxyParams(selectedOutboundProxy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
