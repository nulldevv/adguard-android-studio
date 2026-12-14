package u7;

/** DescriptorEquivalenceForOverrides.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final R6.a e;
    public final R6.a i;

    public d$b(R6.a item, R6.a item2) {
        super(2);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(R6.m item, R6.m item2) {
        R6.a item3 = this.e;
        boolean flag = kotlin.jvm.internal.p.a((Object) item, (Object) item3);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        R6.a item4 = this.i;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        R6.m item = (R6.m) object;
        R6.m item2 = (R6.m) object2;
        Boolean item3 = this.a(item, item2);
        return item3;
    }
}
