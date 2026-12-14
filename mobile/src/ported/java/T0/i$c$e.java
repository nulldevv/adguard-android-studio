package T0;

/** StateInfo.kt */
public final class i$c$e implements T0.i$c {
    public final long a;
    public final com.adguard.android.management.protection.PauseDuration b;

    public i$c$e(long value, com.adguard.android.management.protection.PauseDuration duration) {
        kotlin.jvm.internal.p.g((Object) duration, "duration");
        this.a = value;
        this.b = duration;
    }

    public final long a() {
        return this.a;
    }

    public final com.adguard.android.management.protection.PauseDuration b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof T0.i$c$e;
            if (flag) {
                T0.i$c$e item = (T0.i$c$e) object;
                long value = this.a;
                long value2 = item.a;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    com.adguard.android.management.protection.PauseDuration pauseDuration = this.b;
                    com.adguard.android.management.protection.PauseDuration pauseDuration2 = item.b;
                    if (pauseDuration == pauseDuration2) {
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
        long value = this.a;
        int value2 = Long.hashCode(value);
        int value3 = (value2 * 31);
        com.adguard.android.management.protection.PauseDuration pauseDuration = this.b;
        int value4 = pauseDuration.hashCode();
        return (value3 + value4);
    }

    public String toString() {
        long value = this.a;
        com.adguard.android.management.protection.PauseDuration pauseDuration = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Timer(deadlineMillis=");
        stringBuilder.append(value);
        stringBuilder.append(", duration=");
        stringBuilder.append((Object) pauseDuration);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
