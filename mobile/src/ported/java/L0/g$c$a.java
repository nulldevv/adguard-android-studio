package L0;

/** SubscriptionStatusResponse.kt */
public final class g$c$a {
    public g$c$a() {}

    public g$c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final L0.g$c a(String text) {
        if (text == null) {
            return null;
        }
        int value = text.hashCode();
        if (value == -2026521607) {
            boolean flag = text.equals((Object) "DELETED");
            if (flag) {
                L0.g$c item = L0.g$c.Deleted;
                return item;
            }
            return null;
        }
        if (value == 0x72c27306) {
            boolean flag2 = text.equals((Object) "ACTIVE");
            if (flag2) {
                L0.g$c item2 = L0.g$c.Active;
                return item2;
            }
            return null;
        }
        if (value == 0x77413c27) {
            boolean flag3 = text.equals((Object) "PAST_DUE");
            if (flag3) {
                L0.g$c item3 = L0.g$c.PastDue;
                return item3;
            }
            return null;
        }
        return null;
    }
}
