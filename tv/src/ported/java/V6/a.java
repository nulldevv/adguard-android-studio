package V6;

/** JavaVisibilities.kt */
public final class a extends R6.o0 {
    public static final V6.a c;

    static {
        V6.a item = new V6.a();
        c = item;
    }

    public a() {
        super("package", false);
    }

    public Integer a(R6.o0 visibility) {
        kotlin.jvm.internal.p.f((Object) visibility, "visibility");
        if (this != visibility) {
            R6.n0 item = R6.n0.a;
            boolean flag = item.b(visibility);
            if (!flag) {
                return Integer.valueOf(-1);
            }
            return Integer.valueOf(1);
        }
        return Integer.valueOf(0);
    }

    public String b() {
        return "public/*package*/";
    }

    public R6.o0 d() {
        R6.n0$g item = R6.n0$g.c;
        return item;
    }
}
