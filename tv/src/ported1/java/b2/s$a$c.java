package b2;

/** TvDialogRenewViewModel.kt */
public final class s$a$c implements b2.s$a {
    public final String a;

    public s$a$c(String renewUrl) {
        kotlin.jvm.internal.p.f((Object) renewUrl, "renewUrl");
        this.a = renewUrl;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.s$a$c;
            if (flag) {
                b2.s$a$c item = (b2.s$a$c) object;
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
        stringBuilder.append("Idle(renewUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
