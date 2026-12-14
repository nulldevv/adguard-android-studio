package m8;

/** OverridingUtilTypeSystemContext.kt */
public final class m$a extends A8.g0 {
    public final m8.m k;

    public m$a(boolean flag, boolean flag2, m8.m item, B8.f item2, B8.g item3) {
        super(flag, flag2, true, (E8.o) item, (A8.h) item2, (A8.i) item3);
        this.k = item;
    }

    public boolean f(E8.i subType, E8.i superType) {
        kotlin.jvm.internal.p.g((Object) subType, "subType");
        kotlin.jvm.internal.p.g((Object) superType, "superType");
        boolean flag = subType instanceof A8.G;
        if (!flag) {
            String text = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        boolean flag2 = superType instanceof A8.G;
        if (!flag2) {
            String text2 = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        m8.m item = this.k;
        kotlin.jvm.functions.Function2 function2 = m8.m.G0(item);
        Object object = function2.invoke((Object) subType, (Object) superType);
        Boolean item2 = (Boolean) object;
        return item2.booleanValue();
    }
}
