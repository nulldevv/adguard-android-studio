package N7;

/** JavaVisibilities.kt */
public final class a extends J7.o0 {
    public static final N7.a c;

    static {
        N7.a item = new N7.a();
        c = item;
    }

    public a() {
        super("package", false);
    }

    public Integer a(J7.o0 visibility) {
        kotlin.jvm.internal.p.g((Object) visibility, "visibility");
        if (this != visibility) {
            J7.n0 item = J7.n0.a;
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

    public J7.o0 d() {
        J7.n0$g item = J7.n0$g.c;
        return item;
    }
}
