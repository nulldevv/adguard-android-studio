package J7;

/** PackageFragmentProviderImpl.kt */
public final class N$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i8.c e;

    public N$b(i8.c item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(i8.c it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it.d();
        if (flag) {
            return Boolean.valueOf(false);
        }
        i8.c item = it.e();
        i8.c item2 = this.e;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item2);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        i8.c item = (i8.c) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
