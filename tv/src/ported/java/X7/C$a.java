package X7;

/** CoroutineContext.kt */
public final class C$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final X7.C$a e;

    static {
        X7.C$a item = new X7.C$a();
        e = item;
    }

    public C$a() {
        super(2);
    }

    public final r6.g a(r6.g item, r6.g$b item2) {
        boolean flag = item2 instanceof X7.B;
        if (!flag) {
            return item.plus((r6.g) item2);
        }
        X7.B item3 = (X7.B) item2;
        X7.B item4 = item3.W();
        return item.plus((r6.g) item4);
    }

    public Object invoke(Object object, Object object2) {
        r6.g item = (r6.g) object;
        r6.g$b item2 = (r6.g$b) object2;
        r6.g item3 = this.a(item, item2);
        return item3;
    }
}
