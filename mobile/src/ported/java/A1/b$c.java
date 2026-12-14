package A1;

/** BatteryStatisticsStorageImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final long e;

    public b$c(long value) {
        super(1);
        this.e = value;
    }

    public final p.c a(p.c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$getHistory");
        long value = item.f();
        long value2 = this.e;
        int value3 = Long.compare(value, value2);
        if (value3 >= 0) {
            return item;
        }
        return null;
    }

    public Object invoke(Object object) {
        p.c item = (p.c) object;
        p.c item2 = this.a(item);
        return item2;
    }
}
