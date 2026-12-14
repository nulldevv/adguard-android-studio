package C3;

/** LoggerManager.kt */
public final class r$a {
    public final C3.i a;
    public final String b;
    public final String c;
    public final String d;

    public r$a(C3.i logLevel, String threadName, String label, String message) {
        kotlin.jvm.internal.p.g((Object) logLevel, "logLevel");
        kotlin.jvm.internal.p.g((Object) threadName, "threadName");
        kotlin.jvm.internal.p.g((Object) label, "label");
        kotlin.jvm.internal.p.g((Object) message, "message");
        this.a = logLevel;
        this.b = threadName;
        this.c = label;
        this.d = message;
    }

    public final String a() {
        return this.c;
    }

    public final C3.i b() {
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
            boolean flag = object instanceof C3.r$a;
            if (flag) {
                C3.r$a item = (C3.r$a) object;
                C3.i item2 = this.a;
                C3.i item3 = item.a;
                if (item2 == item3) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag3) {
                            String text5 = this.d;
                            String text6 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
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
        C3.i item = this.a;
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
        C3.i item = this.a;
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
