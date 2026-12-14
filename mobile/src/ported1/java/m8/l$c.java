package m8;

/** OverridingUtil.java */
public final class l$c implements kotlin.jvm.functions.Function1 {
    public final J7.m e;

    public l$c(J7.m item) {
        this.e = item;
    }

    public Boolean a(J7.b item) {
        J7.m item2 = ((J7.n) item).b();
        J7.m item3 = this.e;
        if (item2 != item3) {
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
