package androidx.work.impl.model;

/** WorkSpec.kt */
public final class WorkSpec$Companion {
    private WorkSpec$Companion() {}

    public WorkSpec$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final long calculateNextRunTime(boolean flag, int value, androidx.work.BackoffPolicy backoffPolicy, long value2, long value3, int value4, boolean flag2, long value5, long value6, long value7, long value8) {
        kotlin.jvm.internal.p.g((Object) backoffPolicy, "backoffPolicy");
        int value9 = Long.compare(value8, 9223372036854775807L);
        if (value9 == 0) {
            if (!flag) {
                if (!flag2) {
                    int value10 = Long.compare(value3, -1L);
                    if (value10 != 0) {
                        return (value3 + value5);
                    }
                    return 9223372036854775807L;
                }
                if (value4 != 0) {
                    long value11 = (value3 + value7);
                    int value12 = Long.compare(value6, value7);
                    if (value12 == 0) {
                        return value11;
                    }
                    if (value4 != 0) {
                        return value11;
                    }
                    long value13 = (value7 - value6);
                    long value14 = (value11 + value13);
                    return value14;
                }
                long value15 = (value3 + value5);
                int value16 = Long.compare(value6, value7);
                if (value16 == 0) {
                    return value15;
                }
                if (value4 != 0) {
                    return value15;
                }
                long value17 = (value7 - value6);
                long value18 = (value15 + value17);
                return value18;
            }
            androidx.work.BackoffPolicy backoffPolicy2 = androidx.work.BackoffPolicy.LINEAR;
            if (backoffPolicy != backoffPolicy2) {
                float value19 = (float) value2;
                int value20 = (value + -1);
                float value21 = Math.scalb(value19, value20);
                long value22 = (long) value21;
                long value23 = z7.l.g(value22, 18000000L);
                long value24 = (value3 + value23);
                return value24;
            }
            long value25 = (long) value;
            long value26 = (value25 * value2);
            long value27 = z7.l.g(value26, 18000000L);
            long value28 = (value3 + value27);
            return value28;
        }
        if (!flag2) {
            if (!flag) {
                if (!flag2) {
                    int value29 = Long.compare(value3, -1L);
                    if (value29 != 0) {
                        return (value3 + value5);
                    }
                    return 9223372036854775807L;
                }
                if (value4 != 0) {
                    long value30 = (value3 + value7);
                    int value31 = Long.compare(value6, value7);
                    if (value31 == 0) {
                        return value30;
                    }
                    if (value4 != 0) {
                        return value30;
                    }
                    long value32 = (value7 - value6);
                    long value33 = (value30 + value32);
                    return value33;
                }
                long value34 = (value3 + value5);
                int value35 = Long.compare(value6, value7);
                if (value35 == 0) {
                    return value34;
                }
                if (value4 != 0) {
                    return value34;
                }
                long value36 = (value7 - value6);
                long value37 = (value34 + value36);
                return value37;
            }
            androidx.work.BackoffPolicy backoffPolicy3 = androidx.work.BackoffPolicy.LINEAR;
            if (backoffPolicy != backoffPolicy3) {
                float value38 = (float) value2;
                int value39 = (value + -1);
                float value40 = Math.scalb(value38, value39);
                long value41 = (long) value40;
                long value42 = z7.l.g(value41, 18000000L);
                long value43 = (value3 + value42);
                return value43;
            }
            long value44 = (long) value;
            long value45 = (value44 * value2);
            long value46 = z7.l.g(value45, 18000000L);
            long value47 = (value3 + value46);
            return value47;
        }
        if (value4 != 0) {
            long value48 = (900000L + value3);
            return z7.l.d(value8, value48);
        }
        return value8;
    }
}
