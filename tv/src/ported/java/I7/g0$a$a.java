package I7;

/** AbstractTypeChecker.kt */
public final class g0$a$a implements I7.g0$a {
    public boolean a;

    public g0$a$a() {}

    public void a(B6.a block) {
        kotlin.jvm.internal.p.f((Object) block, "block");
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
