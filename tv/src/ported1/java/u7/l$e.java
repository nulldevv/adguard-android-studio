package u7;

/** OverridingUtil.java */
public final class l$e implements kotlin.jvm.functions.Function1 {
    public final R6.e e;

    public l$e(R6.e item) {
        this.e = item;
    }

    public Boolean a(R6.b item) {
        R6.u item2 = ((R6.D) item).getVisibility();
        boolean flag = R6.t.g(item2);
        if (flag) {
            return Boolean.valueOf(false);
        }
        R6.e item3 = this.e;
        boolean flag2 = R6.t.h((R6.q) item, (R6.m) item3, false);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        R6.b item = (R6.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
