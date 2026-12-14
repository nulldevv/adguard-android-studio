package D7;

/** ReflectionFactoryImpl.java */
public class I extends kotlin.jvm.internal.I {
    public I() {
        super();
    }

    public static D7.n j(kotlin.jvm.internal.d item) {
        A7.e item2 = item.getOwner();
        boolean flag = item2 instanceof D7.n;
        if (!flag) {
            D7.f item3 = D7.f.k;
            return item3;
        }
        D7.n item4 = (D7.n) item2;
        return item4;
    }

    public A7.f a(kotlin.jvm.internal.m item) {
        D7.n item2 = D7.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        D7.o item3 = new D7.o(item2, text, text2, object);
        return item3;
    }

    public kotlin.reflect.KClass b(Class type) {
        D7.k item = D7.c.a(type);
        return item;
    }

    public A7.e c(Class type, String text) {
        return D7.c.b(type);
    }

    public A7.h d(kotlin.jvm.internal.s item) {
        D7.n item2 = D7.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        D7.p item3 = new D7.p(item2, text, text2, object);
        return item3;
    }

    public A7.i e(kotlin.jvm.internal.u item) {
        D7.n item2 = D7.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        D7.q item3 = new D7.q(item2, text, text2, object);
        return item3;
    }

    public A7.l f(kotlin.jvm.internal.y item) {
        D7.n item2 = D7.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        D7.v item3 = new D7.v(item2, text, text2, object);
        return item3;
    }

    public A7.m g(kotlin.jvm.internal.A item) {
        D7.n item2 = D7.I.j((kotlin.jvm.internal.d) item);
        String text = ((kotlin.jvm.internal.d) item).getName();
        String text2 = ((kotlin.jvm.internal.d) item).getSignature();
        Object object = ((kotlin.jvm.internal.d) item).getBoundReceiver();
        D7.w item3 = new D7.w(item2, text, text2, object);
        return item3;
    }

    public String h(kotlin.jvm.internal.l item) {
        A7.f item2 = C7.d.a((kotlin.Function) item);
        if (item2 == null) {
            return super.h(item);
        }
        D7.o item3 = D7.N.c((Object) item2);
        if (item3 == null) {
            return super.h(item);
        }
        D7.J item4 = D7.J.a;
        J7.y item5 = item3.T();
        return item4.e(item5);
    }

    public String i(kotlin.jvm.internal.r item) {
        return this.h((kotlin.jvm.internal.l) item);
    }
}
