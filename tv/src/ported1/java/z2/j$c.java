package z2;

/** PrivateDnsState.kt */
public final class j$c implements z2.j {
    public final String a;

    public j$c(String serverName) {
        kotlin.jvm.internal.p.f((Object) serverName, "serverName");
        this.a = serverName;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof z2.j$c;
            if (flag) {
                z2.j$c item = (z2.j$c) object;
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
        stringBuilder.append("Strict(serverName=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
