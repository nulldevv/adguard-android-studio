package t7;

/** DescriptorRenderer.kt */
public final class c$l$a implements t7.c$l {
    public static final t7.c$l$a a;

    static {
        t7.c$l$a item = new t7.c$l$a();
        a = item;
    }

    public c$l$a() {}

    public void a(R6.k0 parameter, int value, int value2, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) parameter, "parameter");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        int value3 = (value2 + -1);
        if (value == value3) {
            return;
        }
        builder.append(", ");
    }

    public void b(R6.k0 parameter, int value, int value2, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) parameter, "parameter");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
    }

    public void c(int value, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        builder.append("(");
    }

    public void d(int value, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        builder.append(")");
    }
}
