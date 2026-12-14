package M7;

/** AbstractClassDescriptor.java */
public class a$a$a implements kotlin.jvm.functions.Function1 {
    public final M7.a$a e;

    public a$a$a(M7.a$a item) {
        this.e = item;
    }

    public A8.O a(B8.g item) {
        M7.a$a item2 = this.e;
        M7.a item3 = item2.e;
        J7.h item4 = item.f((J7.m) item3);
        if (item4 != null) {
            boolean flag = item4 instanceof J7.f0;
            if (!flag) {
                boolean flag2 = item4 instanceof M7.t;
                if (!flag2) {
                    return item4.r();
                }
                A8.h0 item5 = item4.h();
                A8.h0 item6 = item5.q(item);
                M7.t item7 = (M7.t) item4;
                t8.h item8 = item7.u0(item);
                return A8.t0.u(item6, item8, (kotlin.jvm.functions.Function1) this);
            }
            J7.f0 item9 = (J7.f0) item4;
            A8.h0 item10 = item4.h();
            java.util.List list = item10.getParameters();
            java.util.List list2 = A8.t0.g(list);
            return A8.H.b(item9, list2);
        }
        M7.a$a item11 = this.e;
        M7.a item12 = item11.e;
        z8.i item13 = item12.j;
        Object object = ((t7.a) item13).invoke();
        return (A8.O) object;
    }

    public Object invoke(Object object) {
        B8.g item = (B8.g) object;
        A8.O item2 = this.a(item);
        return item2;
    }
}
