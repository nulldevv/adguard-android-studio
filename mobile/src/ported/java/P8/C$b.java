package P8;

/** CoroutineContext.kt */
public final class C$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.internal.G e;
    public final boolean i;

    public C$b(kotlin.jvm.internal.G item, boolean flag) {
        super(2);
        this.e = item;
        this.i = flag;
    }

    public final j7.g a(j7.g item, j7.g$b item2) {
        boolean flag = item2 instanceof P8.B;
        if (flag) {
            kotlin.jvm.internal.G item3 = this.e;
            Object object = item3.e;
            j7.g item4 = (j7.g) object;
            j7.g$c item5 = item2.getKey();
            j7.g$b item6 = item4.get(item5);
            if (item6 != null) {
                kotlin.jvm.internal.G item7 = this.e;
                Object object2 = item7.e;
                j7.g item8 = (j7.g) object2;
                j7.g$c item9 = item2.getKey();
                j7.g item10 = item8.minusKey(item9);
                item7.e = item10;
                P8.B item11 = (P8.B) item2;
                j7.g item12 = item11.K(item6);
                return item.plus(item12);
            }
            boolean flag2 = this.i;
            P8.B item13 = (P8.B) item2;
            if (!flag2) {
                return item.plus((j7.g) item13);
            }
            P8.B item14 = item13.f0();
            return item.plus((j7.g) item14);
        }
        return item.plus((j7.g) item2);
    }

    public Object invoke(Object object, Object object2) {
        j7.g item = (j7.g) object;
        j7.g$b item2 = (j7.g$b) object2;
        j7.g item3 = this.a(item, item2);
        return item3;
    }
}
