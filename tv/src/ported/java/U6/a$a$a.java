package U6;

/** AbstractClassDescriptor.java */
public class a$a$a implements kotlin.jvm.functions.Function1 {
    public final U6.a$a e;

    public a$a$a(U6.a$a item) {
        this.e = item;
    }

    public I7.O a(J7.g item) {
        U6.a$a item2 = this.e;
        U6.a item3 = item2.e;
        R6.h item4 = item.f((R6.m) item3);
        if (item4 != null) {
            boolean flag = item4 instanceof R6.f0;
            if (!flag) {
                boolean flag2 = item4 instanceof U6.t;
                if (!flag2) {
                    return item4.r();
                }
                I7.h0 item5 = item4.h();
                I7.h0 item6 = item5.p(item);
                U6.t item7 = (U6.t) item4;
                B7.h item8 = item7.n0(item);
                return I7.t0.u(item6, item8, (kotlin.jvm.functions.Function1) this);
            }
            R6.f0 item9 = (R6.f0) item4;
            I7.h0 item10 = item4.h();
            java.util.List list = item10.getParameters();
            java.util.List list2 = I7.t0.g(list);
            return I7.H.b(item9, list2);
        }
        U6.a$a item11 = this.e;
        U6.a item12 = item11.e;
        H7.i item13 = item12.j;
        Object object = ((B6.a) item13).invoke();
        return (I7.O) object;
    }

    public Object invoke(Object object) {
        J7.g item = (J7.g) object;
        I7.O item2 = this.a(item);
        return item2;
    }
}
