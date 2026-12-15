package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$Action) */
public final class NotificationCompat$Action {
    public static final String EXTRA_SEMANTIC_ACTION = "android.support.action.semanticAction";
    public static final String EXTRA_SHOWS_USER_INTERFACE = "android.support.action.showsUserInterface";
    public static final int SEMANTIC_ACTION_ARCHIVE = 5;
    public static final int SEMANTIC_ACTION_CALL = 10;
    public static final int SEMANTIC_ACTION_DELETE = 4;
    public static final int SEMANTIC_ACTION_MARK_AS_READ = 2;
    public static final int SEMANTIC_ACTION_MARK_AS_UNREAD = 3;
    public static final int SEMANTIC_ACTION_MUTE = 6;
    public static final int SEMANTIC_ACTION_NONE = 0;
    public static final int SEMANTIC_ACTION_REPLY = 1;
    public static final int SEMANTIC_ACTION_THUMBS_DOWN = 9;
    public static final int SEMANTIC_ACTION_THUMBS_UP = 8;
    public static final int SEMANTIC_ACTION_UNMUTE = 7;
    /** Landroid/app/PendingIntent; */
    public Object actionIntent;
    public int icon;
    public boolean mAllowGeneratedReplies;
    public boolean mAuthenticationRequired;
    /** [Landroidx/core/app/RemoteInput; */
    public Object[] mDataOnlyRemoteInputs;
    /** Landroid/os/Bundle; */
    public Object mExtras;
    /** Landroidx/core/graphics/drawable/IconCompat; */
    public Object mIcon;
    public boolean mIsContextual;
    /** [Landroidx/core/app/RemoteInput; */
    public Object[] mRemoteInputs;
    public int mSemanticAction;
    public boolean mShowsUserInterface;
    /** Ljava/lang/CharSequence; */
    public Object title;

    /** <init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = "";
                    o0 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(o0, o1, arg1);
                case 3:
                    ((api.androidx.core.app.NotificationCompat$Action) self).$init(o0, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Landroidx/core/app/RemoteInput;[Landroidx/core/app/RemoteInput;ZIZZZ)V */
    public static void initialize$2(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, int arg10, int arg11) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o3 = o1;
                    block = 3; continue;
                case 2:
                    o2 = "";
                    o1 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(o1, o2, arg1);
                    block = 1; continue;
                case 3:
                    o2 = self;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    i9 = arg7;
                    i10 = arg8;
                    i11 = arg9;
                    i12 = arg10;
                    i13 = arg11;
                    ((api.androidx.core.app.NotificationCompat$Action) o2).$init(o3, o4, o5, o6, o7, o8, i9, i10, i11, i12, i13);
                    return;
            }
        }
    }

    /** <init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o4 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o4).$init();
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 1;
        i8 = 0;
        o8 = null;
        i9 = 1;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        ((api.androidx.core.app.NotificationCompat$Action) o0).$init(o1, o2, o3, o4, o5, o6, i7, i8, i9, i10, i11);
        return;
    }

    /** <init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Landroidx/core/app/RemoteInput;[Landroidx/core/app/RemoteInput;ZIZZZ)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, int arg10, int arg11) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mShowsUserInterface = i0;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mIcon = arg1;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).getType();
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    iA1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).getResId();
                    ((api.androidx.core.app.NotificationCompat$Action) self).icon = iA1;
                case 3:
                    arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg2);
                    ((api.androidx.core.app.NotificationCompat$Action) self).title = arg1;
                    ((api.androidx.core.app.NotificationCompat$Action) self).actionIntent = arg3;
                    if (arg4 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) arg4).$init();
                case 6:
                    ((api.androidx.core.app.NotificationCompat$Action) self).mExtras = arg4;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mRemoteInputs = arg5;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mDataOnlyRemoteInputs = arg6;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mAllowGeneratedReplies = arg7;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mSemanticAction = arg8;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mShowsUserInterface = arg9;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mIsContextual = arg10;
                    ((api.androidx.core.app.NotificationCompat$Action) self).mAuthenticationRequired = arg11;
                    return;
            }
        }
    }

    /** getActionIntent()Landroid/app/PendingIntent; */
    public static Object getActionIntent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action) self).actionIntent;
        return o0;
    }

    /** getAllowGeneratedReplies()Z */
    public static int getAllowGeneratedReplies(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Action) self).mAllowGeneratedReplies;
        return i0;
    }

    /** getDataOnlyRemoteInputs()[Landroidx/core/app/RemoteInput; */
    public static Object getDataOnlyRemoteInputs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action) self).mDataOnlyRemoteInputs;
        return o0;
    }

    /** getExtras()Landroid/os/Bundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action) self).mExtras;
        return o0;
    }

    /** getIcon()I */
    public static int getIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Action) self).icon;
        return i0;
    }

    /** getIconCompat()Landroidx/core/graphics/drawable/IconCompat; */
    public static Object getIconCompat(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) self).mIcon;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.app.NotificationCompat$Action) self).icon;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    o2 = "";
                    o0 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(o1, o2, i0);
                    ((api.androidx.core.app.NotificationCompat$Action) self).mIcon = o0;
                case 3:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action) self).mIcon;
                    return o0;
            }
        }
    }

    /** getRemoteInputs()[Landroidx/core/app/RemoteInput; */
    public static Object getRemoteInputs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action) self).mRemoteInputs;
        return o0;
    }

    /** getSemanticAction()I */
    public static int getSemanticAction(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Action) self).mSemanticAction;
        return i0;
    }

    /** getShowsUserInterface()Z */
    public static int getShowsUserInterface(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Action) self).mShowsUserInterface;
        return i0;
    }

    /** getTitle()Ljava/lang/CharSequence; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action) self).title;
        return o0;
    }

    /** isAuthenticationRequired()Z */
    public static int isAuthenticationRequired(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Action) self).mAuthenticationRequired;
        return i0;
    }

    /** isContextual()Z */
    public static int isContextual(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.app.NotificationCompat$Action) self).mIsContextual;
        return i0;
    }
}
