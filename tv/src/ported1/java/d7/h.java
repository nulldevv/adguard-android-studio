package d7;

/** resolvers.kt */
public final class h implements d7.k {
    public final d7.g a;
    public final R6.m b;
    public final int c;
    public final java.util.Map d;
    public final H7.h e;

    public h(d7.g c, R6.m containingDeclaration, h7.z typeParameterOwner, int value) {
        kotlin.jvm.internal.p.f((Object) c, "c");
        kotlin.jvm.internal.p.f((Object) containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.p.f((Object) typeParameterOwner, "typeParameterOwner");
        this.a = c;
        this.b = containingDeclaration;
        this.c = value;
        java.util.List list = typeParameterOwner.getTypeParameters();
        java.util.Map map = S7.a.d((Iterable) list);
        this.d = map;
        H7.n item = c.e();
        d7.h$a item2 = new d7.h$a(this);
        H7.h item3 = item.i((kotlin.jvm.functions.Function1) item2);
        this.e = item3;
    }

    public static final d7.g b(d7.h item) {
        return item.a;
    }

    public static final R6.m c(d7.h item) {
        return item.b;
    }

    public static final java.util.Map d(d7.h item) {
        return item.d;
    }

    public static final int e(d7.h item) {
        return item.c;
    }

    public R6.g0 a(h7.y javaTypeParameter) {
        kotlin.jvm.internal.p.f((Object) javaTypeParameter, "javaTypeParameter");
        H7.h item = this.e;
        Object object = ((kotlin.jvm.functions.Function1) item).invoke((Object) javaTypeParameter);
        e7.n item2 = (e7.n) object;
        if (item2 == null) {
            d7.g item3 = this.a;
            d7.k item4 = item3.f();
            return item4.a(javaTypeParameter);
        }
        return item2;
    }
}
