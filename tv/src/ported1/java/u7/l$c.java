package u7;

/** OverridingUtil.java */
public final class l$c implements kotlin.jvm.functions.Function1 {
    public final R6.m e;

    public l$c(R6.m item) {
        this.e = item;
    }

    public Boolean a(R6.b item) {
        R6.m item2 = ((R6.n) item).b();
        R6.m item3 = this.e;
        if (item2 != item3) {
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
