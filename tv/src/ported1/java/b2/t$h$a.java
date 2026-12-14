package b2;

/** TvDialogUpdatesViewModel.kt */
public final class t$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final b2.t$h$a e;

    static {
        b2.t$h$a item = new b2.t$h$a();
        e = item;
    }

    public t$h$a() {
        super(2);
    }

    public final Boolean a(int value, boolean flag) {
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        Boolean item = (Boolean) object2;
        boolean flag = item.booleanValue();
        Boolean item2 = this.a(value, flag);
        return item2;
    }
}
