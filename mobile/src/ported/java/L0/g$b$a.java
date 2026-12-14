package L0;

/** SubscriptionStatusResponse.kt */
public final class g$b$a {
    public g$b$a() {}

    public g$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final L0.g$b a(String MONTHLY) {
        boolean flag = kotlin.jvm.internal.p.b((Object) MONTHLY, (Object) "MONTHLY");
        if (!flag) {
            boolean flag2 = kotlin.jvm.internal.p.b((Object) MONTHLY, (Object) "YEARLY");
            if (!flag2) {
                return null;
            }
            L0.g$b item = L0.g$b.Yearly;
            return item;
        }
        L0.g$b item2 = L0.g$b.Monthly;
        return item2;
    }
}
