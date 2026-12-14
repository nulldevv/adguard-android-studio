package u7;

/** OverridingUtilTypeSystemContext.kt */
public final class m$a extends I7.g0 {
    public final u7.m k;

    public m$a(boolean flag, boolean flag2, u7.m item, J7.f item2, J7.g item3) {
        super(flag, flag2, true, (M7.o) item, (I7.h) item2, (I7.i) item3);
        this.k = item;
    }

    public boolean f(M7.i subType, M7.i superType) {
        kotlin.jvm.internal.p.f((Object) subType, "subType");
        kotlin.jvm.internal.p.f((Object) superType, "superType");
        boolean flag = subType instanceof I7.G;
        if (!flag) {
            String text = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        boolean flag2 = superType instanceof I7.G;
        if (!flag2) {
            String text2 = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        u7.m item = this.k;
        kotlin.jvm.functions.Function2 function2 = u7.m.G0(item);
        Object object = function2.invoke((Object) subType, (Object) superType);
        Boolean item2 = (Boolean) object;
        return item2.booleanValue();
    }
}
