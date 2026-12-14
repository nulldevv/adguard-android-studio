package androidx.work;

/** WorkInfo.kt */
public final class WorkInfo$PeriodicityInfo {
    private final long flexIntervalMillis;
    private final long repeatIntervalMillis;

    public WorkInfo$PeriodicityInfo(long value, long value2) {
        this.repeatIntervalMillis = value;
        this.flexIntervalMillis = value2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = androidx.work.WorkInfo$PeriodicityInfo.class;
            boolean flag = kotlin.jvm.internal.p.a((Object) type2, (Object) type);
            if (flag) {
                androidx.work.WorkInfo$PeriodicityInfo periodicityInfo = (androidx.work.WorkInfo$PeriodicityInfo) object;
                long value = periodicityInfo.repeatIntervalMillis;
                long value2 = this.repeatIntervalMillis;
                int value3 = Long.compare(value, value2);
                if (value3 != 0) {
                    return false;
                }
                long value4 = periodicityInfo.flexIntervalMillis;
                long value5 = this.flexIntervalMillis;
                int value6 = Long.compare(value4, value5);
                if (value6 != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final long getFlexIntervalMillis() {
        return this.flexIntervalMillis;
    }

    public final long getRepeatIntervalMillis() {
        return this.repeatIntervalMillis;
    }

    public int hashCode() {
        long value = this.repeatIntervalMillis;
        int value2 = Long.hashCode(value);
        int value3 = (value2 * 31);
        long value4 = this.flexIntervalMillis;
        int value5 = Long.hashCode(value4);
        return (value3 + value5);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PeriodicityInfo{repeatIntervalMillis=");
        long value = this.repeatIntervalMillis;
        stringBuilder.append(value);
        stringBuilder.append(", flexIntervalMillis=");
        long value2 = this.flexIntervalMillis;
        stringBuilder.append(value2);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
