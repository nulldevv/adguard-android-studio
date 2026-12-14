package N8;

/** Indent.kt */
public final class q$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public q$c(String text) {
        super(1);
        this.e = text;
    }

    public final String a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = N8.o.y((CharSequence) it);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            String text = this.e;
            stringBuilder.append(text);
            stringBuilder.append(it);
            return stringBuilder.toString();
        }
        int value = it.length();
        String text2 = this.e;
        int value2 = text2.length();
        if (value >= value2) {
            return it;
        }
        String text3 = this.e;
        return text3;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
