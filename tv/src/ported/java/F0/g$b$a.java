package F0;

/** SubscriptionStatusResponse.kt */
public final class g$b$a {
    public g$b$a() {}

    public g$b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final F0.g$b a(String MONTHLY) {
        boolean flag = kotlin.jvm.internal.p.a((Object) MONTHLY, (Object) "MONTHLY");
        if (!flag) {
            boolean flag2 = kotlin.jvm.internal.p.a((Object) MONTHLY, (Object) "YEARLY");
            if (!flag2) {
                return null;
            }
            F0.g$b item = F0.g$b.Yearly;
            return item;
        }
        F0.g$b item2 = F0.g$b.Monthly;
        return item2;
    }
}
