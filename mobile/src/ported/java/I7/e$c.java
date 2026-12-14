package I7;

/** JvmBuiltInClassDescriptorFactory.kt */
public final class e$c extends kotlin.jvm.internal.r implements t7.a {
    public final I7.e e;
    public final z8.n i;

    public e$c(I7.e item, z8.n item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final M7.h a() {
        I7.e item = this.e;
        kotlin.jvm.functions.Function1 function1 = I7.e.f(item);
        I7.e item2 = this.e;
        J7.H item3 = I7.e.h(item2);
        Object object = function1.invoke((Object) item3);
        J7.m item4 = (J7.m) object;
        i8.f item5 = I7.e.e();
        J7.E item6 = J7.E.ABSTRACT;
        J7.f item7 = J7.f.INTERFACE;
        I7.e item8 = this.e;
        J7.H item9 = I7.e.h(item8);
        G7.h item10 = item9.o();
        A8.O item11 = item10.i();
        java.util.List list = f7.q.e((Object) item11);
        J7.b0 item12 = J7.b0.a;
        z8.n item13 = this.i;
        M7.h item14 = new M7.h(item4, item5, item6, item7, (java.util.Collection) list, item12, false, item13);
        z8.n item15 = this.i;
        I7.a item16 = new I7.a(item15, (J7.e) item14);
        java.util.Set set = f7.V.d();
        item14.H0((t8.h) item16, set, (J7.d) null);
        return item14;
    }

    public Object invoke() {
        M7.h item = this.a();
        return item;
    }
}
