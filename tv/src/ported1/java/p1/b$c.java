package p1;

/** BatteryStatisticsStorageImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final long e;

    public b$c(long value) {
        super(1);
        this.e = value;
    }

    public final n.b a(n.b item) {
        kotlin.jvm.internal.p.f((Object) item, "$this$getHistory");
        long value = item.d();
        long value2 = this.e;
        int value3 = Long.compare(value, value2);
        if (value3 >= 0) {
            return item;
        }
        return null;
    }

    public Object invoke(Object object) {
        n.b item = (n.b) object;
        n.b item2 = this.a(item);
        return item2;
    }
}
