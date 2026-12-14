package V7;

/** resolvers.kt */
public final class h implements V7.k {
    public final V7.g a;
    public final J7.m b;
    public final int c;
    public final java.util.Map d;
    public final z8.h e;

    public h(V7.g c, J7.m containingDeclaration, Z7.z typeParameterOwner, int value) {
        kotlin.jvm.internal.p.g((Object) c, "c");
        kotlin.jvm.internal.p.g((Object) containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.p.g((Object) typeParameterOwner, "typeParameterOwner");
        this.a = c;
        this.b = containingDeclaration;
        this.c = value;
        java.util.List list = typeParameterOwner.getTypeParameters();
        java.util.Map map = K8.a.d((Iterable) list);
        this.d = map;
        z8.n item = c.e();
        V7.h$a item2 = new V7.h$a(this);
        z8.h item3 = item.i((kotlin.jvm.functions.Function1) item2);
        this.e = item3;
    }

    public static final V7.g b(V7.h item) {
        return item.a;
    }

    public static final J7.m c(V7.h item) {
        return item.b;
    }

    public static final java.util.Map d(V7.h item) {
        return item.d;
    }

    public static final int e(V7.h item) {
        return item.c;
    }

    public J7.g0 a(Z7.y javaTypeParameter) {
        kotlin.jvm.internal.p.g((Object) javaTypeParameter, "javaTypeParameter");
        z8.h item = this.e;
        Object object = ((kotlin.jvm.functions.Function1) item).invoke((Object) javaTypeParameter);
        W7.n item2 = (W7.n) object;
        if (item2 == null) {
            V7.g item3 = this.a;
            V7.k item4 = item3.f();
            return item4.a(javaTypeParameter);
        }
        return item2;
    }
}
