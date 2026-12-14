package m8;

/** OverridingUtil.java */
public final class l$e implements kotlin.jvm.functions.Function1 {
    public final J7.e e;

    public l$e(J7.e item) {
        this.e = item;
    }

    public Boolean a(J7.b item) {
        J7.u item2 = ((J7.D) item).getVisibility();
        boolean flag = J7.t.g(item2);
        if (flag) {
            return Boolean.valueOf(false);
        }
        J7.e item3 = this.e;
        boolean flag2 = J7.t.h((J7.q) item, (J7.m) item3, false);
        if (!flag2) {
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
