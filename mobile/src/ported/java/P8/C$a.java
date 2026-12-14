package P8;

/** CoroutineContext.kt */
public final class C$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final P8.C$a e;

    static {
        P8.C$a item = new P8.C$a();
        e = item;
    }

    public C$a() {
        super(2);
    }

    public final j7.g a(j7.g item, j7.g$b item2) {
        boolean flag = item2 instanceof P8.B;
        if (!flag) {
            return item.plus((j7.g) item2);
        }
        P8.B item3 = (P8.B) item2;
        P8.B item4 = item3.f0();
        return item.plus((j7.g) item4);
    }

    public Object invoke(Object object, Object object2) {
        j7.g item = (j7.g) object;
        j7.g$b item2 = (j7.g$b) object2;
        j7.g item3 = this.a(item, item2);
        return item3;
    }
}
