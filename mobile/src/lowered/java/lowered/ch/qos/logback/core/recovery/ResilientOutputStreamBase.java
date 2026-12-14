package lowered.ch.qos.logback.core.recovery;

/** ch.qos.logback.core.recovery.ResilientOutputStreamBase */
public abstract class ResilientOutputStreamBase {
    public static final int STATUS_COUNT_LIMIT = 8;
    /** Lch/qos/logback/core/Context; */
    public Object context;
    public int noContextWarning;
    /** Ljava/io/OutputStream; */
    public Object os;
    public boolean presumedClean;
    /** Lch/qos/logback/core/recovery/RecoveryCoordinator; */
    public Object recoveryCoordinator;
    public int statusCount;

    /** getDescription()Ljava/lang/String; */
    public abstract String getDescription();

    /** openNewOutputStream()Ljava/io/OutputStream; */
    public abstract Object openNewOutputStream();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.io.OutputStream) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).noContextWarning = i0;
        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).statusCount = i0;
        i0 = 1;
        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).presumedClean = i0;
        return;
    }

    /** isPresumedInError()Z */
    public static int isPresumedInError(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).recoveryCoordinator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).presumedClean;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** postSuccessfulWrite()V */
    public static void postSuccessfulWrite(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).recoveryCoordinator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).recoveryCoordinator = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).statusCount = i0;
                    o0 = api.ch.qos.logback.core.status.InfoStatus.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Recovered from IO failure on ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).getDescription();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.status.InfoStatus) o0).$init(o1, self);
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).addStatus(o0);
                case 2:
                    return;
            }
        }
    }

    /** addStatus(Lch/qos/logback/core/status/Status;)V */
    public static void addStatus(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).context;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).noContextWarning;
                    i0 = iA1 + 1;
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).noContextWarning = i0;
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.System.out;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "LOGBACK: No context given for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.PrintStream) arg1).println(o0);
                case 3:
                    return;
                case 4:
                    o0 = ((api.ch.qos.logback.core.Context) o0).getStatusManager();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.ch.qos.logback.core.status.StatusManager) o0).add(arg1);
                case 6:
                    return;
            }
        }
    }

    /** addStatusIfCountNotOverLimit(Lch/qos/logback/core/status/Status;)V */
    public static void addStatusIfCountNotOverLimit(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).statusCount;
                    i0 = i0 + 1;
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).statusCount = i0;
                    i1 = 8;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).addStatus(arg1);
                case 2:
                    i0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).statusCount;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).addStatus(arg1);
                    arg1 = api.ch.qos.logback.core.status.InfoStatus.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Will supress future messages regarding ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).getDescription();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.status.InfoStatus) arg1).$init(o0, self);
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).addStatus(arg1);
                case 4:
                    return;
            }
        }
    }

    /** attemptRecovery()V */
    public static void attemptRecovery(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    o0 = api.ch.qos.logback.core.status.InfoStatus.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Attempting to recover from IO failure on ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).getDescription();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.status.InfoStatus) o0).$init(o1, self);
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).addStatusIfCountNotOverLimit(o0);
                case 2:
                    try {
                        o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).openNewOutputStream();
                        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).os = o0;
                        i0 = 1;
                        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).presumedClean = i0;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to open ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).getDescription();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o1).$init(o2, self, o0);
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).addStatusIfCountNotOverLimit(o1);
                case 5:
                    return;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).os;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.io.OutputStream) o0).close();
                case 2:
                    return;
            }
        }
    }

    /** flush()V */
    public static void flush(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).os;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        ((api.java.io.OutputStream) o0).flush();
                        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).postSuccessfulWrite();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).postIOFailure(o0);
                case 4:
                    return;
            }
        }
    }

    /** getContext()Lch/qos/logback/core/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).context;
        return o0;
    }

    /** postIOFailure(Ljava/io/IOException;)V */
    public static void postIOFailure(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.status.ErrorStatus.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "IO failure while writing to ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).getDescription();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.status.ErrorStatus) o0).$init(o1, self, arg1);
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).addStatusIfCountNotOverLimit(o0);
                    iA1 = 0;
                    arg1 = null;
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).presumedClean = iA1;
                    arg1 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).recoveryCoordinator;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.core.recovery.RecoveryCoordinator.$allocate();
                    ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) arg1).$init();
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).recoveryCoordinator = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setContext(Lch/qos/logback/core/Context;)V */
    public static void setContext(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).context = arg1;
        return;
    }

    /** write(I)V */
    public static void write(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).isPresumedInError();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).recoveryCoordinator;
                    arg1 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) oA1).isTooSoon();
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).attemptRecovery();
                case 3:
                    return;
                case 4:
                    try {
                        o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).os;
                        ((api.java.io.OutputStream) o0).write(arg1);
                        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).postSuccessfulWrite();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = caughtError;
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).postIOFailure(oA1);
                case 7:
                    return;
            }
        }
    }

    /** write([BII)V */
    public static void write$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).isPresumedInError();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).recoveryCoordinator;
                    iA1 = ((api.ch.qos.logback.core.recovery.RecoveryCoordinator) arg1).isTooSoon();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).attemptRecovery();
                case 3:
                    return;
                case 4:
                    try {
                        o0 = ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).os;
                        ((api.java.io.OutputStream) o0).write(arg1, arg2, arg3);
                        ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).postSuccessfulWrite();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    ((api.ch.qos.logback.core.recovery.ResilientOutputStreamBase) self).postIOFailure(arg1);
                case 7:
                    return;
            }
        }
    }
}
