package lowered.com.google.android.material.snackbar;

/** SnackbarManager.java (com.google.android.material.snackbar.SnackbarManager) */
public final class SnackbarManager {
    public static final int LONG_DURATION_MS = 2750;
    public static final int MSG_TIMEOUT = 0;
    public static final int SHORT_DURATION_MS = 1500;
    /** Lcom/google/android/material/snackbar/SnackbarManager; */
    public static Object snackbarManager;
    /** Lcom/google/android/material/snackbar/SnackbarManager$SnackbarRecord; */
    public Object currentSnackbar;
    /** Landroid/os/Handler; */
    public Object handler;
    /** Ljava/lang/Object; */
    public Object lock;
    /** Lcom/google/android/material/snackbar/SnackbarManager$SnackbarRecord; */
    public Object nextSnackbar;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.com.google.android.material.snackbar.SnackbarManager) self).lock = o0;
        o0 = api.android.os.Handler.$allocate();
        o1 = api.android.os.Looper.getMainLooper();
        o2 = api.com.google.android.material.snackbar.SnackbarManager$1.$allocate();
        ((api.com.google.android.material.snackbar.SnackbarManager$1) o2).$init(self);
        ((api.android.os.Handler) o0).$init(o1, o2);
        ((api.com.google.android.material.snackbar.SnackbarManager) self).handler = o0;
        return;
    }

    /** cancelSnackbarLocked(Lcom/google/android/material/snackbar/SnackbarManager$SnackbarRecord;I)Z */
    public static int cancelSnackbarLocked(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) arg1).callback;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.snackbar.SnackbarManager$Callback.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).handler;
                    ((api.android.os.Handler) o1).removeCallbacksAndMessages(arg1);
                    ((api.com.google.android.material.snackbar.SnackbarManager$Callback) o0).dismiss(arg2);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getInstance()Lcom/google/android/material/snackbar/SnackbarManager; */
    public static Object getInstance() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.snackbar.SnackbarManager.snackbarManager;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.android.material.snackbar.SnackbarManager.$allocate();
                    ((api.com.google.android.material.snackbar.SnackbarManager) o0).$init();
                    api.com.google.android.material.snackbar.SnackbarManager.snackbarManager = o0;
                case 2:
                    o0 = api.com.google.android.material.snackbar.SnackbarManager.snackbarManager;
                    return o0;
            }
        }
    }

    /** isCurrentSnackbarLocked(Lcom/google/android/material/snackbar/SnackbarManager$Callback;)Z */
    public static int isCurrentSnackbarLocked(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) o0).isSnackbar(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** isNextSnackbarLocked(Lcom/google/android/material/snackbar/SnackbarManager$Callback;)Z */
    public static int isNextSnackbarLocked(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).nextSnackbar;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) o0).isSnackbar(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** scheduleTimeoutLocked(Lcom/google/android/material/snackbar/SnackbarManager$SnackbarRecord;)V */
    public static void scheduleTimeoutLocked(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) arg1).duration;
                    i1 = -2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i1 = -1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = 1500;
                    block = 7; continue;
                case 6:
                    i0 = 2750;
                case 7:
                    o1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).handler;
                    ((api.android.os.Handler) o1).removeCallbacksAndMessages(arg1);
                    o1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).handler;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.android.os.Message.obtain(o1, i2, arg1);
                    l2 = (long) i0;
                    ((api.android.os.Handler) o1).sendMessageDelayed(arg1, l2);
                    return;
            }
        }
    }

    /** showNextSnackbarLocked()V */
    public static void showNextSnackbarLocked(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).nextSnackbar;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar = o0;
                    i1 = 0;
                    o1 = null;
                    ((api.com.google.android.material.snackbar.SnackbarManager) self).nextSnackbar = o1;
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) o0).callback;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.com.google.android.material.snackbar.SnackbarManager$Callback.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.snackbar.SnackbarManager$Callback) o0).show();
                    block = 4; continue;
                case 3:
                    ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar = o1;
                case 4:
                    return;
            }
        }
    }

    /** dismiss(Lcom/google/android/material/snackbar/SnackbarManager$Callback;I)V */
    public static void dismiss(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isCurrentSnackbarLocked(arg1);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).cancelSnackbarLocked(arg1, arg2);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isNextSnackbarLocked(arg1);
                        if (iA1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).nextSnackbar;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).cancelSnackbarLocked(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** handleTimeout(Lcom/google/android/material/snackbar/SnackbarManager$SnackbarRecord;)V */
    public static void handleTimeout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                        if (o1 == arg1) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).nextSnackbar;
                        if (o1 != arg1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        i1 = 2;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).cancelSnackbarLocked(arg1, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** isCurrent(Lcom/google/android/material/snackbar/SnackbarManager$Callback;)Z */
    public static int isCurrent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        iA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isCurrentSnackbarLocked(arg1);
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** isCurrentOrNext(Lcom/google/android/material/snackbar/SnackbarManager$Callback;)Z */
    public static int isCurrentOrNext(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isCurrentSnackbarLocked(arg1);
                        if (i1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isNextSnackbarLocked(arg1);
                        if (iA1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        iA1 = 1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                        return iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onDismissed(Lcom/google/android/material/snackbar/SnackbarManager$Callback;)V */
    public static void onDismissed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        iA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isCurrentSnackbarLocked(arg1);
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar = arg1;
                        arg1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).nextSnackbar;
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).showNextSnackbarLocked();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onShown(Lcom/google/android/material/snackbar/SnackbarManager$Callback;)V */
    public static void onShown(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        iA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isCurrentSnackbarLocked(arg1);
                        if (iA1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).scheduleTimeoutLocked(arg1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** pauseTimeout(Lcom/google/android/material/snackbar/SnackbarManager$Callback;)V */
    public static void pauseTimeout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        iA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isCurrentSnackbarLocked(arg1);
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                        i1 = ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) arg1).paused;
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i1 = 1;
                        ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) arg1).paused = i1;
                        o1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).handler;
                        ((api.android.os.Handler) o1).removeCallbacksAndMessages(arg1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** restoreTimeoutIfPaused(Lcom/google/android/material/snackbar/SnackbarManager$Callback;)V */
    public static void restoreTimeoutIfPaused(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        iA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isCurrentSnackbarLocked(arg1);
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                        i1 = ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) arg1).paused;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) arg1).paused = i1;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).scheduleTimeoutLocked(arg1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** show(ILcom/google/android/material/snackbar/SnackbarManager$Callback;)V */
    public static void show(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.snackbar.SnackbarManager) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isCurrentSnackbarLocked(arg2);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                        ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) arg2).duration = arg1;
                        oA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).handler;
                        ((api.android.os.Handler) oA1).removeCallbacksAndMessages(arg2);
                        oA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).scheduleTimeoutLocked(oA1);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).isNextSnackbarLocked(arg2);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg2 = ((api.com.google.android.material.snackbar.SnackbarManager) self).nextSnackbar;
                        ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) arg2).duration = arg1;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord.$allocate();
                        ((api.com.google.android.material.snackbar.SnackbarManager$SnackbarRecord) o1).$init(arg1, arg2);
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).nextSnackbar = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        oA1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar;
                        if (oA1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        iA2 = 4;
                        arg1 = ((api.com.google.android.material.snackbar.SnackbarManager) self).cancelSnackbarLocked(oA1, iA2);
                        if (arg1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        arg1 = 0;
                        oA1 = null;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).currentSnackbar = oA1;
                        ((api.com.google.android.material.snackbar.SnackbarManager) self).showNextSnackbarLocked();
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    throw (Throwable) oA1;
            }
        }
    }
}
