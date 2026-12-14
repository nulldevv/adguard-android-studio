package P2;

/** LowLevelPreferencesFallbackUpstreamsViewModel.kt */
public final class c$c {
    public final String a;
    public final boolean b;

    public c$c(String rawUpstreams, boolean flag) {
        kotlin.jvm.internal.p.g((Object) rawUpstreams, "rawUpstreams");
        this.a = rawUpstreams;
        this.b = flag;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof P2.c$c;
            if (flag) {
                P2.c$c item = (P2.c$c) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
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
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        String text = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ValidationResult(rawUpstreams=");
        stringBuilder.append(text);
        stringBuilder.append(", valid=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
