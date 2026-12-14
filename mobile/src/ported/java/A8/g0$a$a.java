package A8;

/** AbstractTypeChecker.kt */
public final class g0$a$a implements A8.g0$a {
    public boolean a;

    public g0$a$a() {}

    public void a(t7.a block) {
        kotlin.jvm.internal.p.g((Object) block, "block");
        boolean flag = this.a;
        if (!flag) {
            Object object = block.invoke();
            Boolean item = (Boolean) object;
            boolean flag2 = item.booleanValue();
            this.a = flag2;
            return;
        }
    }

    public final boolean b() {
        return this.a;
    }
}
