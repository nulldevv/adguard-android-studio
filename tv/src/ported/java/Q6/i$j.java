package Q6;

/** JvmBuiltInsCustomizer.kt */
public final class i$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final Q6.i e;

    public i$j(Q6.i item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(R6.b item) {
        R6.b$a item2 = item.j();
        R6.b$a item3 = R6.b$a.DECLARATION;
        if (item2 != item3) {
            return Boolean.valueOf(false);
        }
        Q6.i item4 = this.e;
        Q6.d item5 = Q6.i.f(item4);
        R6.m item6 = ((R6.n) item).b();
        kotlin.jvm.internal.p.d((Object) item6, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        R6.e item7 = (R6.e) item6;
        boolean flag = item5.c(item7);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
