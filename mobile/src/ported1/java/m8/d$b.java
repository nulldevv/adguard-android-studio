package m8;

/** DescriptorEquivalenceForOverrides.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final J7.a e;
    public final J7.a i;

    public d$b(J7.a item, J7.a item2) {
        super(2);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(J7.m item, J7.m item2) {
        J7.a item3 = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
        if (!flag) {
            return Boolean.valueOf(false);
        }
        J7.a item4 = this.i;
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item4);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        J7.m item = (J7.m) object;
        J7.m item2 = (J7.m) object2;
        Boolean item3 = this.a(item, item2);
        return item3;
    }
}
