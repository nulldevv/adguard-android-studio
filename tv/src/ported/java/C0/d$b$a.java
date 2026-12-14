package C0;

/** OutboundProxyManager.kt */
public final class d$b$a {
    public final C0.c a;

    public d$b$a(C0.c selectedOutboundProxy) {
        kotlin.jvm.internal.p.f((Object) selectedOutboundProxy, "selectedOutboundProxy");
        this.a = selectedOutboundProxy;
    }

    public final C0.c a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof C0.d$b$a;
            if (flag) {
                C0.d$b$a item = (C0.d$b$a) object;
                C0.c item2 = this.a;
                C0.c item3 = item.a;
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
        C0.c item = this.a;
        return item.hashCode();
    }

    public String toString() {
        C0.c item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OutboundProxyParams(selectedOutboundProxy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
