package R6;

/** PackageFragmentProviderImpl.kt */
public final class N$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final q7.c e;

    public N$b(q7.c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(q7.c it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        boolean flag = it.d();
        if (flag) {
            return Boolean.valueOf(false);
        }
        q7.c item = it.e();
        q7.c item2 = this.e;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item, (Object) item2);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        q7.c item = (q7.c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
