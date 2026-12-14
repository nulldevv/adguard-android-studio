package Q6;

/** JvmBuiltInClassDescriptorFactory.kt */
public final class e$c extends kotlin.jvm.internal.r implements B6.a {
    public final Q6.e e;
    public final H7.n i;

    public e$c(Q6.e item, H7.n item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final U6.h a() {
        Q6.e item = this.e;
        kotlin.jvm.functions.Function1 function1 = Q6.e.f(item);
        Q6.e item2 = this.e;
        R6.H item3 = Q6.e.h(item2);
        Object object = function1.invoke((Object) item3);
        R6.m item4 = (R6.m) object;
        q7.f item5 = Q6.e.e();
        R6.E item6 = R6.E.ABSTRACT;
        R6.f item7 = R6.f.INTERFACE;
        Q6.e item8 = this.e;
        R6.H item9 = Q6.e.h(item8);
        O6.h item10 = item9.n();
        I7.O item11 = item10.i();
        java.util.List list = n6.q.e((Object) item11);
        R6.b0 item12 = R6.b0.a;
        H7.n item13 = this.i;
        U6.h item14 = new U6.h(item4, item5, item6, item7, (java.util.Collection) list, item12, false, item13);
        H7.n item15 = this.i;
        Q6.a item16 = new Q6.a(item15, (R6.e) item14);
        java.util.Set set = n6.V.d();
        item14.H0((B7.h) item16, set, (R6.d) null);
        return item14;
    }

    public Object invoke() {
        U6.h item = this.a();
        return item;
    }
}
