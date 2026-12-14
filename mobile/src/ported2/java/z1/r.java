package z1;

/** TrialExpirationNotification.kt */
public final class r implements X3.b {
    public static final z1.r$a j;
    public final com.adguard.android.storage.TrialExpirationPeriod e;
    public final long i;

    static {
        z1.r$a item = new z1.r$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public r(com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod, long value) {
        this.e = trialExpirationPeriod;
        this.i = value;
    }

    public static z1.r b(z1.r item, com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod, long value, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            int value4 = (value2 & 2);
            if (value4 == 0) {
                return item.a(trialExpirationPeriod, value);
            }
            long value5 = item.i;
            return item.a(trialExpirationPeriod, value5);
        }
        com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod2 = item.e;
        int value6 = (value2 & 2);
        if (value6 == 0) {
            return item.a(trialExpirationPeriod2, value);
        }
        long value7 = item.i;
        return item.a(trialExpirationPeriod2, value7);
    }

    public final z1.r a(com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod, long value) {
        return new z1.r(trialExpirationPeriod, value);
    }

    public final long c() {
        return this.i;
    }

    public final com.adguard.android.storage.TrialExpirationPeriod d() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof z1.r;
            if (flag) {
                z1.r item = (z1.r) object;
                com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod = this.e;
                com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod2 = item.e;
                if (trialExpirationPeriod == trialExpirationPeriod2) {
                    long value = this.i;
                    long value2 = item.i;
                    int value3 = Long.compare(value, value2);
                    if (value3 == 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod = this.e;
        if (trialExpirationPeriod != null) {
            int value = trialExpirationPeriod.hashCode();
            int value2 = (value * 31);
            long value3 = this.i;
            int value4 = Long.hashCode(value3);
            return (value2 + value4);
        }
        int value5 = (0 * 31);
        long value6 = this.i;
        int value7 = Long.hashCode(value6);
        return (value5 + value7);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod = this.e;
        if (trialExpirationPeriod == null) {
            long value = this.i;
            Long item = Long.valueOf(value);
            view.f("time", item);
            return;
        }
        String text = ((Enum) trialExpirationPeriod).name();
        view.e("type", text);
        long value2 = this.i;
        Long item2 = Long.valueOf(value2);
        view.f("time", item2);
    }

    public String toString() {
        com.adguard.android.storage.TrialExpirationPeriod trialExpirationPeriod = this.e;
        long value = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrialExpirationNotification(type=");
        stringBuilder.append((Object) trialExpirationPeriod);
        stringBuilder.append(", time=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
