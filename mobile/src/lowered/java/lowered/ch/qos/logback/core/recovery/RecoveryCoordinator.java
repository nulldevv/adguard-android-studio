package lowered.ch.qos.logback.core.recovery;

/** ch.qos.logback.core.recovery.RecoveryCoordinator */
public final class RecoveryCoordinator {
    public static long BACKOFF_COEFFICIENT_MAX;
    public static final long BACKOFF_COEFFICIENT_MIN = 20L;
    public static long BACKOFF_MULTIPLIER;
    public static long UNSET;
    public long backOffCoefficient;
    public long currentTime;
    public long next;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        long l0 = 0L, l2 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = 20L;
        ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).backOffCoefficient = l0;
        l0 = api.ch.qos.logback.core.recovery.RecoveryCoordinator.UNSET;
        ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).currentTime = l0;
        l0 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).getCurrentTime();
        l2 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).getBackoffCoefficient();
        l0 = l0 + l2;
        ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).next = l0;
        return;
    }

    /** <init>(J)V */
    public static void initialize$2(Object self, long arg1) throws Throwable {
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = 20L;
        ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).backOffCoefficient = l0;
        ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).currentTime = arg1;
        arg1 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).getCurrentTime();
        l0 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).getBackoffCoefficient();
        arg1 = arg1 + l0;
        ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).next = arg1;
        return;
    }

    /** getBackoffCoefficient()J */
    public static long getBackoffCoefficient(Object self) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).backOffCoefficient;
                    l2 = api.ch.qos.logback.core.recovery.RecoveryCoordinator.BACKOFF_COEFFICIENT_MAX;
                    i2 = Long.compare(l0, l2);
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    l2 = api.ch.qos.logback.core.recovery.RecoveryCoordinator.BACKOFF_MULTIPLIER;
                    l2 = l2 * l0;
                    ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).backOffCoefficient = l2;
                case 2:
                    return l0;
            }
        }
    }

    /** getCurrentTime()J */
    public static long getCurrentTime(Object self) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).currentTime;
                    l2 = api.ch.qos.logback.core.recovery.RecoveryCoordinator.UNSET;
                    i2 = Long.compare(l0, l2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    return l0;
                case 2:
                    l0 = api.java.lang.System.currentTimeMillis();
                    return l0;
            }
        }
    }

    /** isTooSoon()Z */
    public static int isTooSoon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).getCurrentTime();
                    l2 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).next;
                    i2 = Long.compare(l0, l2);
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    l2 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).getBackoffCoefficient();
                    l0 = l0 + l2;
                    ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).next = l0;
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** setCurrentTime(J)V */
    public static void setCurrentTime(Object self, long arg1) throws Throwable {
        ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) self).currentTime = arg1;
        return;
    }
}
