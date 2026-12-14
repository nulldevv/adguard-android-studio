package lowered.androidx.core.app;

/** androidx.core.app.NotificationCompat$Action$WearableExtender */
public final class NotificationCompat$Action$WearableExtender {
    public static final int DEFAULT_FLAGS = 1;
    public static final String EXTRA_WEARABLE_EXTENSIONS = "android.wearable.EXTENSIONS";
    public static final int FLAG_AVAILABLE_OFFLINE = 1;
    public static final int FLAG_HINT_DISPLAY_INLINE = 4;
    public static final int FLAG_HINT_LAUNCHES_ACTIVITY = 2;
    public static final String KEY_CANCEL_LABEL = "cancelLabel";
    public static final String KEY_CONFIRM_LABEL = "confirmLabel";
    public static final String KEY_FLAGS = "flags";
    public static final String KEY_IN_PROGRESS_LABEL = "inProgressLabel";
    /** Ljava/lang/CharSequence; */
    public Object mCancelLabel;
    /** Ljava/lang/CharSequence; */
    public Object mConfirmLabel;
    public int mFlags;
    /** Ljava/lang/CharSequence; */
    public Object mInProgressLabel;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags = i0;
        return;
    }

    /** <init>(Landroidx/core/app/NotificationCompat$Action;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags = i0;
                    arg1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getExtras();
                    o1 = "android.wearable.EXTENSIONS";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o1 = "flags";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o1, i0);
                    ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags = i0;
                    o0 = "inProgressLabel";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mInProgressLabel = o0;
                    o0 = "confirmLabel";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mConfirmLabel = o0;
                    o0 = "cancelLabel";
                    arg1 = ((api.android.os.Bundle) arg1).getCharSequence(o0);
                    ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mCancelLabel = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setFlag(IZ)V */
    public static void setFlag(Object self, int arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags;
                    arg1 = arg1 | arg2;
                    ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags = arg1;
                    block = 3; continue;
                case 2:
                    arg2 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags;
                    arg1 = ~arg1;
                    arg1 = arg1 & arg2;
                    ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags = arg1;
                case 3:
                    return;
            }
        }
    }

    /** clone()Landroidx/core/app/NotificationCompat$Action$WearableExtender; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.core.app.NotificationCompat$Action$WearableExtender.$allocate();
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) o0).$init();
        i1 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags;
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) o0).mFlags = i1;
        o1 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mInProgressLabel;
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) o0).mInProgressLabel = o1;
        o1 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mConfirmLabel;
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) o0).mConfirmLabel = o1;
        o1 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mCancelLabel;
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) o0).mCancelLabel = o1;
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).$clone();
        return o0;
    }

    /** extend(Landroidx/core/app/NotificationCompat$Action$Builder;)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object extend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    i1 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags;
                    i2 = 1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    o2 = "flags";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                case 2:
                    o1 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mInProgressLabel;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = "inProgressLabel";
                    ((api.android.os.Bundle) o0).putCharSequence(o2, o1);
                case 4:
                    o1 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mConfirmLabel;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = "confirmLabel";
                    ((api.android.os.Bundle) o0).putCharSequence(o2, o1);
                case 6:
                    o1 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mCancelLabel;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = "cancelLabel";
                    ((api.android.os.Bundle) o0).putCharSequence(o2, o1);
                case 8:
                    o1 = ((api.androidx.core.app.NotificationCompat$Action$Builder) arg1).getExtras();
                    o2 = "android.wearable.EXTENSIONS";
                    ((api.android.os.Bundle) o1).putBundle(o2, o0);
                    return arg1;
            }
        }
    }

    /** getCancelLabel()Ljava/lang/CharSequence; */
    public static Object getCancelLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mCancelLabel;
        return o0;
    }

    /** getConfirmLabel()Ljava/lang/CharSequence; */
    public static Object getConfirmLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mConfirmLabel;
        return o0;
    }

    /** getHintDisplayActionInline()Z */
    public static int getHintDisplayActionInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags;
                    i0 = i0 & 4;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getHintLaunchesActivity()Z */
    public static int getHintLaunchesActivity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags;
                    i0 = i0 & 2;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getInProgressLabel()Ljava/lang/CharSequence; */
    public static Object getInProgressLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mInProgressLabel;
        return o0;
    }

    /** isAvailableOffline()Z */
    public static int isAvailableOffline(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mFlags;
                    i1 = 1;
                    i0 = i0 & i1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** setAvailableOffline(Z)Landroidx/core/app/NotificationCompat$Action$WearableExtender; */
    public static Object setAvailableOffline(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setCancelLabel(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Action$WearableExtender; */
    public static Object setCancelLabel(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mCancelLabel = arg1;
        return self;
    }

    /** setConfirmLabel(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Action$WearableExtender; */
    public static Object setConfirmLabel(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mConfirmLabel = arg1;
        return self;
    }

    /** setHintDisplayActionInline(Z)Landroidx/core/app/NotificationCompat$Action$WearableExtender; */
    public static Object setHintDisplayActionInline(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 4;
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setHintLaunchesActivity(Z)Landroidx/core/app/NotificationCompat$Action$WearableExtender; */
    public static Object setHintLaunchesActivity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).setFlag(i0, arg1);
        return self;
    }

    /** setInProgressLabel(Ljava/lang/CharSequence;)Landroidx/core/app/NotificationCompat$Action$WearableExtender; */
    public static Object setInProgressLabel(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$WearableExtender) self).mInProgressLabel = arg1;
        return self;
    }
}
