package lowered.androidx.core.app;

/** NotificationCompatJellybean.java (androidx.core.app.NotificationCompatJellybean) */
public final class NotificationCompatJellybean {
    public static final String EXTRA_ALLOW_GENERATED_REPLIES = "android.support.allowGeneratedReplies";
    public static final String EXTRA_DATA_ONLY_REMOTE_INPUTS = "android.support.dataRemoteInputs";
    public static final String KEY_ACTION_INTENT = "actionIntent";
    public static final String KEY_ALLOWED_DATA_TYPES = "allowedDataTypes";
    public static final String KEY_ALLOW_FREE_FORM_INPUT = "allowFreeFormInput";
    public static final String KEY_CHOICES = "choices";
    public static final String KEY_DATA_ONLY_REMOTE_INPUTS = "dataOnlyRemoteInputs";
    public static final String KEY_EXTRAS = "extras";
    public static final String KEY_ICON = "icon";
    public static final String KEY_LABEL = "label";
    public static final String KEY_REMOTE_INPUTS = "remoteInputs";
    public static final String KEY_RESULT_KEY = "resultKey";
    public static final String KEY_SEMANTIC_ACTION = "semanticAction";
    public static final String KEY_SHOWS_USER_INTERFACE = "showsUserInterface";
    public static final String KEY_TITLE = "title";
    public static final String TAG = "NotificationCompat";
    /** Ljava/lang/reflect/Field; */
    public static Object sActionIconField;
    /** Ljava/lang/reflect/Field; */
    public static Object sActionIntentField;
    /** Ljava/lang/reflect/Field; */
    public static Object sActionTitleField;
    public static boolean sActionsAccessFailed;
    /** Ljava/lang/reflect/Field; */
    public static Object sActionsField;
    /** Ljava/lang/Object; */
    public static Object sActionsLock;
    /** Ljava/lang/reflect/Field; */
    public static Object sExtrasField;
    public static boolean sExtrasFieldAccessFailed;
    /** Ljava/lang/Object; */
    public static Object sExtrasLock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.app.NotificationCompatJellybean.sExtrasLock = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.app.NotificationCompatJellybean.sActionsLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** buildActionExtrasMap(Ljava/util/List;)Landroid/util/SparseArray; */
    public static Object buildActionExtrasMap(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 7; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                    if (o3 == null) { block = 6; continue; }
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o1).$init();
                case 5:
                    ((api.android.util.SparseArray) o1).put(i2, o3);
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** ensureActionReflectionReadyLocked()Z */
    public static int ensureActionReflectionReadyLocked() throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Unable to access notification actions";
                    o1 = "NotificationCompat";
                    i2 = api.androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i2 = 1;
                case 3:
                    try {
                        o3 = api.androidx.core.app.NotificationCompatJellybean.sActionsField;
                        if (o3 != null) { block = 10; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o3 = "android.app.Notification$Action";
                        o3 = api.java.lang.Class.forName(o3);
                        o4 = "icon";
                        o4 = ((api.java.lang.Class) o3).getDeclaredField(o4);
                        api.androidx.core.app.NotificationCompatJellybean.sActionIconField = o4;
                        o4 = "title";
                        o4 = ((api.java.lang.Class) o3).getDeclaredField(o4);
                        api.androidx.core.app.NotificationCompatJellybean.sActionTitleField = o4;
                        o4 = "actionIntent";
                        o3 = ((api.java.lang.Class) o3).getDeclaredField(o4);
                        api.androidx.core.app.NotificationCompatJellybean.sActionIntentField = o3;
                        o3 = api.android.app.Notification.class;
                        o4 = "actions";
                        o3 = ((api.java.lang.Class) o3).getDeclaredField(o4);
                        api.androidx.core.app.NotificationCompatJellybean.sActionsField = o3;
                        ((api.java.lang.reflect.AccessibleObject) o3).setAccessible(i2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 10; continue;
                case 6:
                    o3 = caughtError;
                    block = 8; continue;
                case 7:
                    o3 = caughtError;
                    block = 9; continue;
                case 8:
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, o3);
                    api.androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = i2;
                    block = 10; continue;
                case 9:
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, o3);
                    api.androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = i2;
                case 10:
                    i0 = api.androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed;
                    i0 = i0 ^ i2;
                    return i0;
            }
        }
    }

    /** fromBundle(Landroid/os/Bundle;)Landroidx/core/app/RemoteInput; */
    public static Object fromBundle(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "allowedDataTypes";
                    o0 = ((api.android.os.Bundle) arg1).getStringArrayList(o0);
                    o8 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o8).$init();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.java.util.Set) o8).add(o1);
                    block = 2; continue;
                case 4:
                    o0 = api.androidx.core.app.RemoteInput.$allocate();
                    o1 = "resultKey";
                    o2 = ((api.android.os.BaseBundle) arg1).getString(o1);
                    o1 = "label";
                    o3 = ((api.android.os.Bundle) arg1).getCharSequence(o1);
                    o1 = "choices";
                    o4 = ((api.android.os.Bundle) arg1).getCharSequenceArray(o1);
                    o1 = "allowFreeFormInput";
                    i5 = ((api.android.os.BaseBundle) arg1).getBoolean(o1);
                    o1 = "extras";
                    o7 = ((api.android.os.Bundle) arg1).getBundle(o1);
                    i6 = 0;
                    o6 = null;
                    o1 = o0;
                    ((api.androidx.core.app.RemoteInput) o1).$init(o2, o3, o4, i5, i6, o7, o8);
                    return o0;
            }
        }
    }

    /** fromBundleArray([Landroid/os/Bundle;)[Landroidx/core/app/RemoteInput; */
    public static Object fromBundleArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.androidx.core.app.RemoteInput[i0];
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = api.androidx.core.app.NotificationCompatJellybean.fromBundle(o2);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** getAction(Landroid/app/Notification;I)Landroidx/core/app/NotificationCompat$Action; */
    public static Object getAction(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationCompatJellybean.sActionsLock;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = api.androidx.core.app.NotificationCompatJellybean.getActionObjectsLocked(arg1);
                        if (o2 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o2 = ((Object[]) o2)[arg2];
                        arg1 = api.androidx.core.app.NotificationCompatJellybean.getExtras(arg1);
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = "android.support.actionExtras";
                        arg1 = ((api.android.os.Bundle) arg1).getSparseParcelableArray(o3);
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.android.util.SparseArray) arg1).get(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = o1;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        oA1 = api.androidx.core.app.NotificationCompatJellybean.sActionIconField;
                        arg2 = ((api.java.lang.reflect.Field) oA1).getInt(o2);
                        o3 = api.androidx.core.app.NotificationCompatJellybean.sActionTitleField;
                        o3 = ((api.java.lang.reflect.Field) o3).get(o2);
                        o3 = bridge.Runtime.cast(o3, api.java.lang.CharSequence.class);
                        o4 = api.androidx.core.app.NotificationCompatJellybean.sActionIntentField;
                        o2 = ((api.java.lang.reflect.Field) o4).get(o2);
                        o2 = bridge.Runtime.cast(o2, api.android.app.PendingIntent.class);
                        arg1 = api.androidx.core.app.NotificationCompatJellybean.readAction(arg2, o3, o2, arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        oA1 = "NotificationCompat";
                        o2 = "Unable to access notification actions";
                        api.io.sentry.android.core.SentryLogcatAdapter.e(oA1, o2, arg1);
                        iA0 = 1;
                        api.androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getActionCount(Landroid/app/Notification;)I */
    public static int getActionCount(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationCompatJellybean.sActionsLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = api.androidx.core.app.NotificationCompatJellybean.getActionObjectsLocked(arg1);
                        if (arg1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA0 = java.lang.reflect.Array.getLength(arg1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA0 = 0;
                        arg1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getActionFromBundle(Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Action; */
    public static Object getActionFromBundle(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o13 = null, o14 = null;
        int i2 = 0, i4 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extras";
                    o1 = ((api.android.os.Bundle) arg1).getBundle(o0);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o3 = "android.support.allowGeneratedReplies";
                    i2 = ((api.android.os.BaseBundle) o1).getBoolean(o3, i2);
                case 2:
                    i10 = i2;
                    o1 = api.androidx.core.app.NotificationCompat$Action.$allocate();
                    o2 = "icon";
                    i4 = ((api.android.os.BaseBundle) arg1).getInt(o2);
                    o2 = "title";
                    o5 = ((api.android.os.Bundle) arg1).getCharSequence(o2);
                    o2 = "actionIntent";
                    o2 = ((api.android.os.Bundle) arg1).getParcelable(o2);
                    o6 = o2;
                    o6 = bridge.Runtime.cast(o6, api.android.app.PendingIntent.class);
                    o7 = ((api.android.os.Bundle) arg1).getBundle(o0);
                    o0 = "remoteInputs";
                    o0 = api.androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(arg1, o0);
                    o8 = api.androidx.core.app.NotificationCompatJellybean.fromBundleArray(o0);
                    o0 = "dataOnlyRemoteInputs";
                    o0 = api.androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(arg1, o0);
                    o9 = api.androidx.core.app.NotificationCompatJellybean.fromBundleArray(o0);
                    o0 = "semanticAction";
                    i11 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    o0 = "showsUserInterface";
                    i12 = ((api.android.os.BaseBundle) arg1).getBoolean(o0);
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o3 = o1;
                    ((api.androidx.core.app.NotificationCompat$Action) o3).$init(i4, o5, o6, o7, o8, o9, i10, i11, i12, i13, i14);
                    return o1;
            }
        }
    }

    /** getActionObjectsLocked(Landroid/app/Notification;)[Ljava/lang/Object; */
    public static Object getActionObjectsLocked(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationCompatJellybean.sActionsLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = api.androidx.core.app.NotificationCompatJellybean.ensureActionReflectionReadyLocked();
                        i2 = 0;
                        o2 = null;
                        if (i1 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o2;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    try {
                        o1 = api.androidx.core.app.NotificationCompatJellybean.sActionsField;
                        arg1 = ((api.java.lang.reflect.Field) o1).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Object[].class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        o1 = "NotificationCompat";
                        o3 = "Unable to access notification actions";
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o3, arg1);
                        iA0 = 1;
                        api.androidx.core.app.NotificationCompatJellybean.sActionsAccessFailed = iA0;
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getBundleArrayFromBundle(Landroid/os/Bundle;Ljava/lang/String;)[Landroid/os/Bundle; */
    public static Object getBundleArrayFromBundle(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.os.Bundle) arg1).getParcelableArray(arg2);
                    i1 = (o0 instanceof api.android.os.Bundle[] ? 1 : 0);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = api.android.os.Bundle[].class;
                    o0 = api.java.util.Arrays.copyOf(o0, i1, o2);
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle[].class);
                    ((api.android.os.Bundle) arg1).putParcelableArray(arg2, o0);
                    return o0;
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.android.os.Bundle[].class);
                    return o0;
            }
        }
    }

    /** getBundleForAction(Landroidx/core/app/NotificationCompat$Action;)Landroid/os/Bundle; */
    public static Object getBundleForAction(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getIconCompat();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) o1).getResId();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = "icon";
                    ((api.android.os.BaseBundle) o0).putInt(o2, i1);
                    o1 = "title";
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getTitle();
                    ((api.android.os.Bundle) o0).putCharSequence(o1, o2);
                    o1 = "actionIntent";
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getActionIntent();
                    ((api.android.os.Bundle) o0).putParcelable(o1, o2);
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getExtras();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o1 = api.android.os.Bundle.$allocate();
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getExtras();
                    ((api.android.os.Bundle) o1).$init(o2);
                    block = 6; continue;
                case 5:
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                case 6:
                    o2 = "android.support.allowGeneratedReplies";
                    i3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getAllowGeneratedReplies();
                    ((api.android.os.BaseBundle) o1).putBoolean(o2, i3);
                    o2 = "extras";
                    ((api.android.os.Bundle) o0).putBundle(o2, o1);
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getRemoteInputs();
                    o1 = api.androidx.core.app.NotificationCompatJellybean.toBundleArray(o1);
                    o2 = "remoteInputs";
                    ((api.android.os.Bundle) o0).putParcelableArray(o2, o1);
                    o1 = "showsUserInterface";
                    i2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getShowsUserInterface();
                    ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
                    o1 = "semanticAction";
                    iA0 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getSemanticAction();
                    ((api.android.os.BaseBundle) o0).putInt(o1, iA0);
                    return o0;
            }
        }
    }

    /** getExtras(Landroid/app/Notification;)Landroid/os/Bundle; */
    public static Object getExtras(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationCompatJellybean.sExtrasLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = api.androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed;
                        i2 = 0;
                        o2 = null;
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o2;
                case 4:
                    arg1 = caughtError;
                    block = 20; continue;
                case 5:
                    i1 = 1;
                case 6:
                    try {
                        o3 = api.androidx.core.app.NotificationCompatJellybean.sExtrasField;
                        if (o3 != null) { block = 14; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o3 = api.android.app.Notification.class;
                        o4 = "extras";
                        o3 = ((api.java.lang.Class) o3).getDeclaredField(o4);
                        o4 = api.android.os.Bundle.class;
                        o5 = ((api.java.lang.reflect.Field) o3).getType();
                        i4 = ((api.java.lang.Class) o4).isAssignableFrom(o5);
                        if (i4 != 0) { block = 13; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        arg1 = "NotificationCompat";
                        o3 = "Notification.extras field is not of type Bundle";
                        api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, o3);
                        api.androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed = i1;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    return o2;
                case 11:
                    arg1 = caughtError;
                    block = 17; continue;
                case 12:
                    arg1 = caughtError;
                    block = 18; continue;
                case 13:
                    try {
                        ((api.java.lang.reflect.AccessibleObject) o3).setAccessible(i1);
                        api.androidx.core.app.NotificationCompatJellybean.sExtrasField = o3;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o3 = api.androidx.core.app.NotificationCompatJellybean.sExtrasField;
                        o3 = ((api.java.lang.reflect.Field) o3).get(arg1);
                        o3 = bridge.Runtime.cast(o3, api.android.os.Bundle.class);
                        if (o3 != null) { block = 16; continue; }
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        o3 = api.android.os.Bundle.$allocate();
                        ((api.android.os.Bundle) o3).$init();
                        o4 = api.androidx.core.app.NotificationCompatJellybean.sExtrasField;
                        ((api.java.lang.reflect.Field) o4).set(arg1, o3);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    try {
                        o3 = "NotificationCompat";
                        o4 = "Unable to access notification extras";
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o4, arg1);
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 18:
                    try {
                        o3 = "NotificationCompat";
                        o4 = "Unable to access notification extras";
                        api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o4, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 19:
                    try {
                        api.androidx.core.app.NotificationCompatJellybean.sExtrasFieldAccessFailed = i1;
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 20:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 21:
                    throw (Throwable) arg1;
            }
        }
    }

    /** readAction(ILjava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Action; */
    public static Object readAction(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o4 = arg4;
                    if (o4 == null) { block = 2; continue; }
                case 1:
                    o0 = "android.support.remoteInputs";
                    o0 = api.androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(o4, o0);
                    o0 = api.androidx.core.app.NotificationCompatJellybean.fromBundleArray(o0);
                    o1 = "android.support.dataRemoteInputs";
                    o1 = api.androidx.core.app.NotificationCompatJellybean.getBundleArrayFromBundle(o4, o1);
                    o1 = api.androidx.core.app.NotificationCompatJellybean.fromBundleArray(o1);
                    o2 = "android.support.allowGeneratedReplies";
                    i2 = ((api.android.os.BaseBundle) o4).getBoolean(o2);
                    o5 = o0;
                    o6 = o1;
                    i7 = i2;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o5 = o0;
                    o6 = o5;
                    i7 = i1;
                case 3:
                    o12 = api.androidx.core.app.NotificationCompat$Action.$allocate();
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 1;
                    o0 = o12;
                    i1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.androidx.core.app.NotificationCompat$Action) o0).$init(i1, o2, o3, o4, o5, o6, i7, i8, i9, i10, i11);
                    return o12;
            }
        }
    }

    /** toBundle(Landroidx/core/app/RemoteInput;)Landroid/os/Bundle; */
    public static Object toBundle(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.androidx.core.app.RemoteInput) arg1).getResultKey();
                    o2 = "resultKey";
                    ((api.android.os.BaseBundle) o0).putString(o2, o1);
                    o1 = "label";
                    o2 = ((api.androidx.core.app.RemoteInput) arg1).getLabel();
                    ((api.android.os.Bundle) o0).putCharSequence(o1, o2);
                    o1 = "choices";
                    o2 = ((api.androidx.core.app.RemoteInput) arg1).getChoices();
                    ((api.android.os.Bundle) o0).putCharSequenceArray(o1, o2);
                    o1 = "allowFreeFormInput";
                    i2 = ((api.androidx.core.app.RemoteInput) arg1).getAllowFreeFormInput();
                    ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
                    o1 = "extras";
                    o2 = ((api.androidx.core.app.RemoteInput) arg1).getExtras();
                    ((api.android.os.Bundle) o0).putBundle(o1, o2);
                    arg1 = ((api.androidx.core.app.RemoteInput) arg1).getAllowedDataTypes();
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.java.util.Set) arg1).isEmpty();
                    if (i1 != 0) { block = 6; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Set) arg1).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 3; continue;
                case 5:
                    arg1 = "allowedDataTypes";
                    ((api.android.os.Bundle) o0).putStringArrayList(arg1, o1);
                case 6:
                    return o0;
            }
        }
    }

    /** toBundleArray([Landroidx/core/app/RemoteInput;)[Landroid/os/Bundle; */
    public static Object toBundleArray(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.android.os.Bundle[i0];
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = api.androidx.core.app.NotificationCompatJellybean.toBundle(o2);
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** writeActionAndGetExtras(Landroid/app/Notification$Builder;Landroidx/core/app/NotificationCompat$Action;)Landroid/os/Bundle; */
    public static Object writeActionAndGetExtras(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getIconCompat();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) o0).getResId();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getTitle();
                    o2 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getActionIntent();
                    ((api.android.app.Notification$Builder) arg1).addAction(i0, o1, o2);
                    arg1 = api.android.os.Bundle.$allocate();
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getExtras();
                    ((api.android.os.Bundle) arg1).$init(o0);
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getRemoteInputs();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getRemoteInputs();
                    o0 = api.androidx.core.app.NotificationCompatJellybean.toBundleArray(o0);
                    o1 = "android.support.remoteInputs";
                    ((api.android.os.Bundle) arg1).putParcelableArray(o1, o0);
                case 5:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getDataOnlyRemoteInputs();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getDataOnlyRemoteInputs();
                    o0 = api.androidx.core.app.NotificationCompatJellybean.toBundleArray(o0);
                    o1 = "android.support.dataRemoteInputs";
                    ((api.android.os.Bundle) arg1).putParcelableArray(o1, o0);
                case 7:
                    o0 = "android.support.allowGeneratedReplies";
                    iA1 = ((api.androidx.core.app.NotificationCompat$Action) arg2).getAllowGeneratedReplies();
                    ((api.android.os.BaseBundle) arg1).putBoolean(o0, iA1);
                    return arg1;
            }
        }
    }
}
