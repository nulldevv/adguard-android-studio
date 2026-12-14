package F2;

/** LoggerManager.kt */
public final class r$a {
    public final F2.i a;
    public final String b;
    public final String c;
    public final String d;

    public r$a(F2.i logLevel, String threadName, String label, String message) {
        kotlin.jvm.internal.p.f((Object) logLevel, "logLevel");
        kotlin.jvm.internal.p.f((Object) threadName, "threadName");
        kotlin.jvm.internal.p.f((Object) label, "label");
        kotlin.jvm.internal.p.f((Object) message, "message");
        this.a = logLevel;
        this.b = threadName;
        this.c = label;
        this.d = message;
    }

    public final String a() {
        return this.c;
    }

    public final F2.i b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof F2.r$a;
            if (flag) {
                F2.r$a item = (F2.r$a) object;
                F2.i item2 = this.a;
                F2.i item3 = item.a;
                if (item2 == item3) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                    if (flag2) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                        if (flag3) {
                            String text5 = this.d;
                            String text6 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
                            if (flag4) {
                                return true;
                            }
                            return false;
                        }
                        return false;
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
        F2.i item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        String text = this.b;
        int value3 = text.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text2 = this.c;
        int value6 = text2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        String text3 = this.d;
        int value9 = text3.hashCode();
        return (value8 + value9);
    }

    public String toString() {
        F2.i item = this.a;
        String text = this.b;
        String text2 = this.c;
        String text3 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UnprocessedMessage(logLevel=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", threadName=");
        stringBuilder.append(text);
        stringBuilder.append(", label=");
        stringBuilder.append(text2);
        stringBuilder.append(", message=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
