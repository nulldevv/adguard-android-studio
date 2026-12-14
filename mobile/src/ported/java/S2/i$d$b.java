package S2;

/** SecurityCertificateViewModel.kt */
public abstract class i$d$b extends S2.i$d {
    public final boolean e;
    public final boolean f;
    public final J.p g;
    public final I5.b$b h;
    public final I5.b$b$a i;

    public i$d$b(boolean flag, boolean flag2, J.p item, boolean flag3, boolean flag4, boolean flag5, I5.b$b item2) {
        super(true, flag3, flag4, flag5, (kotlin.jvm.internal.h) null);
        this.e = flag;
        this.f = flag2;
        this.g = item;
        this.h = item2;
        boolean flag6 = item2 instanceof I5.b$b$a;
        if (!flag6) {
            this.i = null;
            return;
        }
        I5.b$b$a item3 = (I5.b$b$a) item2;
        this.i = item3;
    }

    public i$d$b(boolean flag, boolean flag2, J.p item, boolean flag3, boolean flag4, boolean flag5, I5.b$b item2, kotlin.jvm.internal.h item3) {
        this(flag, flag2, item, flag3, flag4, flag5, item2);
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean f() {
        return this.f;
    }

    public final I5.b$b$a g() {
        return this.i;
    }

    public final J.p h() {
        return this.g;
    }
}
