package l8;

/** DescriptorRenderer.kt */
public final class c$l$a implements l8.c$l {
    public static final l8.c$l$a a;

    static {
        l8.c$l$a item = new l8.c$l$a();
        a = item;
    }

    public c$l$a() {}

    public void a(J7.k0 parameter, int value, int value2, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) parameter, "parameter");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
    }

    public void b(int value, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        builder.append("(");
    }

    public void c(J7.k0 parameter, int value, int value2, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) parameter, "parameter");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        int value3 = (value2 + -1);
        if (value == value3) {
            return;
        }
        builder.append(", ");
    }

    public void d(int value, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        builder.append(")");
    }
}
