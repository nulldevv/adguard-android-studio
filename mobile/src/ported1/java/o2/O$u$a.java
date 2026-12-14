package o2;

/** LowLevelSettingActions.kt */
public final class O$u$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.internal.D e;
    public final kotlin.jvm.internal.D i;
    public final kotlin.jvm.internal.D j;
    public final y4.p k;
    public final int l;
    public final t7.a m;
    public final int n;
    public final int o;

    public O$u$a(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, kotlin.jvm.internal.D item3, y4.p item4, int value, t7.a item5, int value2, int value3) {
        super(2);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
        this.l = value;
        this.m = item5;
        this.n = value2;
        this.o = value3;
    }

    public final void a(boolean flag, boolean flag2) {
        kotlin.jvm.internal.D item = this.e;
        item.e = flag;
        kotlin.jvm.internal.D item2 = this.i;
        item2.e = flag2;
        kotlin.jvm.internal.D item3 = this.j;
        boolean flag3 = item3.e;
        if (flag3) {
            boolean flag4 = item.e;
            if (!flag4) {
                y4.p item4 = this.k;
                if (!flag4) {
                    int value = this.o;
                    item4.e(value);
                    return;
                }
                int value2 = this.n;
                item4.e(value2);
                return;
            }
            if (!flag2) {
                y4.p item5 = this.k;
                if (!flag4) {
                    int value3 = this.o;
                    item5.e(value3);
                    return;
                }
                int value4 = this.n;
                item5.e(value4);
                return;
            }
            t7.a item6 = this.m;
            item6.invoke();
            y4.p item7 = this.k;
            ((y4.d) item7).dismiss();
            return;
        }
        y4.p item8 = this.k;
        int value5 = this.l;
        item8.e(value5);
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        Boolean item2 = (Boolean) object2;
        boolean flag2 = item2.booleanValue();
        this.a(flag, flag2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
