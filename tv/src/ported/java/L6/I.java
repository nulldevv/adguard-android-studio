package L6;

/** ReflectionFactoryImpl.java */
public class I extends kotlin.jvm.internal.H {
    public I() {
        super();
    }

    public static L6.n j(kotlin.jvm.internal.d item) {
        I6.e item2 = item.getOwner();
        boolean flag = item2 instanceof L6.n;
        if (!flag) {
            L6.f item3 = L6.f.k;
            return item3;
        }
        L6.n item4 = (L6.n) item2;
        return item4;
    }

    public I6.f a(kotlin.jvm.internal.m item) {
        L6.n item2 = L6.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        L6.o item3 = new L6.o(item2, text, text2, object);
        return item3;
    }

    public kotlin.reflect.KClass b(Class type) {
        L6.k item = L6.c.a(type);
        return item;
    }

    public I6.e c(Class type, String text) {
        return L6.c.b(type);
    }

    public I6.h d(kotlin.jvm.internal.s item) {
        L6.n item2 = L6.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        L6.p item3 = new L6.p(item2, text, text2, object);
        return item3;
    }

    public I6.i e(kotlin.jvm.internal.u item) {
        L6.n item2 = L6.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        L6.q item3 = new L6.q(item2, text, text2, object);
        return item3;
    }

    public I6.l f(kotlin.jvm.internal.y item) {
        L6.n item2 = L6.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        L6.v item3 = new L6.v(item2, text, text2, object);
        return item3;
    }

    public I6.m g(kotlin.jvm.internal.A item) {
        L6.n item2 = L6.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        L6.w item3 = new L6.w(item2, text, text2, object);
        return item3;
    }

    public String h(kotlin.jvm.internal.l item) {
        I6.f item2 = K6.d.a((kotlin.Function) item);
        if (item2 == null) {
            return super.h(item);
        }
        L6.o item3 = L6.N.c((Object) item2);
        if (item3 == null) {
            return super.h(item);
        }
        L6.J item4 = L6.J.a;
        R6.y item5 = item3.T();
        return item4.e(item5);
    }

    public String i(kotlin.jvm.internal.r item) {
        return this.h((kotlin.jvm.internal.l) item);
    }
}
