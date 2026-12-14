package z2;

/** PrivateDnsConflict.kt */
public final class c$c implements z2.c {
    public final String a;

    public c$c(String reason) {
        kotlin.jvm.internal.p.f((Object) reason, "reason");
        this.a = reason;
    }

    public boolean a(z2.c item) {
        return z2.c$a.a((z2.c) this, item);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof z2.c$c;
            if (flag) {
                z2.c$c item = (z2.c$c) object;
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

    public String getMessage() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("No conflict: ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public int hashCode() {
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("None(reason=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
