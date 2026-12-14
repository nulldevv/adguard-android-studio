package e1;

/** PeriodicStatisticsMergeJobFactory.kt */
public final class a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final e1.a$b$a e;

    static {
        e1.a$b$a item = new e1.a$b$a();
        e = item;
    }

    public a$b$a() {
        super(1);
    }

    public final androidx.work.Constraints$Builder a(androidx.work.Constraints$Builder builder) {
        kotlin.jvm.internal.p.g((Object) builder, "$this$null");
        return builder.setRequiresBatteryNotLow(true);
    }

    public Object invoke(Object object) {
        androidx.work.Constraints$Builder builder = (androidx.work.Constraints$Builder) object;
        androidx.work.Constraints$Builder builder2 = this.a(builder);
        return builder2;
    }
}
