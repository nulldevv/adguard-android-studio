package X7;

/** CoroutineContext.kt */
public final class C$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.internal.F e;
    public final boolean i;

    public C$b(kotlin.jvm.internal.F item, boolean flag) {
        super(2);
        this.e = item;
        this.i = flag;
    }

    public final r6.g a(r6.g item, r6.g$b item2) {
        boolean flag = item2 instanceof X7.B;
        if (flag) {
            kotlin.jvm.internal.F item3 = this.e;
            Object object = item3.e;
            r6.g item4 = (r6.g) object;
            r6.g$c item5 = item2.getKey();
            r6.g$b item6 = item4.get(item5);
            if (item6 != null) {
                kotlin.jvm.internal.F item7 = this.e;
                Object object2 = item7.e;
                r6.g item8 = (r6.g) object2;
                r6.g$c item9 = item2.getKey();
                r6.g item10 = item8.minusKey(item9);
                item7.e = item10;
                X7.B item11 = (X7.B) item2;
                r6.g item12 = item11.m(item6);
                return item.plus(item12);
            }
            boolean flag2 = this.i;
            X7.B item13 = (X7.B) item2;
            if (!flag2) {
                return item.plus((r6.g) item13);
            }
            X7.B item14 = item13.W();
            return item.plus((r6.g) item14);
        }
        return item.plus((r6.g) item2);
    }

    public Object invoke(Object object, Object object2) {
        r6.g item = (r6.g) object;
        r6.g$b item2 = (r6.g$b) object2;
        r6.g item3 = this.a(item, item2);
        return item3;
    }
}
