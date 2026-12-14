package I7;

/** JvmBuiltInsCustomizer.kt */
public final class i$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I7.i e;

    public i$j(I7.i item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(J7.b item) {
        J7.b$a item2 = item.j();
        J7.b$a item3 = J7.b$a.DECLARATION;
        if (item2 != item3) {
            return Boolean.valueOf(false);
        }
        I7.i item4 = this.e;
        I7.d item5 = I7.i.f(item4);
        J7.m item6 = ((J7.n) item).b();
        kotlin.jvm.internal.p.e((Object) item6, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        J7.e item7 = (J7.e) item6;
        boolean flag = item5.c(item7);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        J7.b item = (J7.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
