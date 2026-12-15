package lowered.androidx.core.app;

/** NotificationCompat.java (androidx.core.app.NotificationCompat$Action$Builder) */
public final class NotificationCompat$Action$Builder {
    public boolean mAllowGeneratedReplies;
    public boolean mAuthenticationRequired;
    /** Landroid/os/Bundle; */
    public Object mExtras;
    /** Landroidx/core/graphics/drawable/IconCompat; */
    public Object mIcon;
    /** Landroid/app/PendingIntent; */
    public Object mIntent;
    public boolean mIsContextual;
    /** Ljava/util/ArrayList; */
    public Object mRemoteInputs;
    public int mSemanticAction;
    public boolean mShowsUserInterface;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;

    /** <init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null;
        int i0 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    o2 = o0;
                    block = 3; continue;
                case 2:
                    o1 = "";
                    o0 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(o0, o1, arg1);
                    block = 1; continue;
                case 3:
                    o5 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o5).$init();
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    i9 = 1;
                    o1 = self;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).$init(o2, o3, o4, o5, o6, i7, i8, i9, i10, i11);
                    return;
            }
        }
    }

    /** <init>(Landroidx/core/app/NotificationCompat$Action;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o1 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getIconCompat();
        o2 = ((api.androidx.core.app.NotificationCompat$Action) arg1).title;
        o3 = ((api.androidx.core.app.NotificationCompat$Action) arg1).actionIntent;
        o4 = api.android.os.Bundle.$allocate();
        o0 = ((api.androidx.core.app.NotificationCompat$Action) arg1).mExtras;
        ((api.android.os.Bundle) o4).$init(o0);
        o5 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getRemoteInputs();
        i6 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getAllowGeneratedReplies();
        i7 = ((api.androidx.core.app.NotificationCompat$Action) arg1).getSemanticAction();
        i8 = ((api.androidx.core.app.NotificationCompat$Action) arg1).mShowsUserInterface;
        i9 = ((api.androidx.core.app.NotificationCompat$Action) arg1).isContextual();
        i10 = ((api.androidx.core.app.NotificationCompat$Action) arg1).isAuthenticationRequired();
        o0 = self;
        ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).$init(o1, o2, o3, o4, o5, i6, i7, i8, i9, i10);
        return;
    }

    /** <init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null, o10 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o4 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o4).$init();
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i5 = 0;
        o5 = null;
        i6 = 1;
        i7 = 0;
        o7 = null;
        i8 = 1;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).$init(o1, o2, o3, o4, o5, i6, i7, i8, i9, i10);
        return;
    }

    /** <init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;Landroid/os/Bundle;[Landroidx/core/app/RemoteInput;ZIZZZ)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mAllowGeneratedReplies = i0;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mShowsUserInterface = i0;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mIcon = arg1;
                    arg1 = api.androidx.core.app.NotificationCompat$Builder.limitCharSequenceLength(arg2);
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mTitle = arg1;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mIntent = arg3;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mExtras = arg4;
                    if (arg5 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.java.util.ArrayList.$allocate();
                    arg2 = api.java.util.Arrays.asList(arg5);
                    ((api.java.util.ArrayList) arg1).$init(arg2);
                case 3:
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mRemoteInputs = arg1;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mAllowGeneratedReplies = arg6;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mSemanticAction = arg7;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mShowsUserInterface = arg8;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mIsContextual = arg9;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mAuthenticationRequired = arg10;
                    return;
            }
        }
    }

    /** checkContextualActionNullFields()V */
    public static void checkContextualActionNullFields(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mIsContextual;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mIntent;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.java.lang.NullPointerException.$allocate();
                    o1 = "Contextual Actions must contain a valid PendingIntent";
                    ((api.java.lang.NullPointerException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** fromAndroidAction(Landroid/app/Notification$Action;)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object fromAndroidAction(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.NotificationCompat$Action$Builder$Api23Impl.getIcon(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.app.NotificationCompat$Action$Builder$Api23Impl.getIcon(arg1);
                    o0 = api.androidx.core.graphics.drawable.IconCompat.createFromIconOrNullIfZeroResId(o0);
                    o1 = api.androidx.core.app.NotificationCompat$Action$Builder.$allocate();
                    o2 = ((api.android.app.Notification$Action) arg1).title;
                    o3 = ((api.android.app.Notification$Action) arg1).actionIntent;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).$init(o0, o2, o3);
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.core.app.NotificationCompat$Action$Builder.$allocate();
                    i0 = ((api.android.app.Notification$Action) arg1).icon;
                    o2 = ((api.android.app.Notification$Action) arg1).title;
                    o3 = ((api.android.app.Notification$Action) arg1).actionIntent;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).$init(i0, o2, o3);
                case 3:
                    o0 = api.androidx.core.app.NotificationCompat$Action$Builder$Api20Impl.getRemoteInputs(arg1);
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 6:
                    if (i3 >= i2) { block = 8; continue; }
                case 7:
                    o4 = ((Object[]) o0)[i3];
                    o4 = api.androidx.core.app.RemoteInput.fromPlatform(o4);
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).addRemoteInput(o4);
                    i3 = i3 + 1;
                    block = 6; continue;
                case 8:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = api.androidx.core.app.NotificationCompat$Action$Builder$Api24Impl.getAllowGeneratedReplies(arg1);
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).mAllowGeneratedReplies = i2;
                    i2 = api.androidx.core.app.NotificationCompat$Action$Builder$Api28Impl.getSemanticAction(arg1);
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).setSemanticAction(i2);
                    i2 = 29;
                    if (i0 < i2) { block = 10; continue; }
                case 9:
                    i2 = api.androidx.core.app.NotificationCompat$Action$Builder$Api29Impl.isContextual(arg1);
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).setContextual(i2);
                case 10:
                    i2 = 31;
                    if (i0 < i2) { block = 12; continue; }
                case 11:
                    i0 = api.androidx.core.app.NotificationCompat$Action$Builder$Api31Impl.isAuthenticationRequired(arg1);
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).setAuthenticationRequired(i0);
                case 12:
                    arg1 = api.androidx.core.app.NotificationCompat$Action$Builder$Api20Impl.getExtras(arg1);
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) o1).addExtras(arg1);
                    return o1;
            }
        }
    }

    /** addExtras(Landroid/os/Bundle;)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object addExtras(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mExtras;
                    ((api.android.os.Bundle) o0).putAll(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** addRemoteInput(Landroidx/core/app/RemoteInput;)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object addRemoteInput(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mRemoteInputs;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mRemoteInputs = o0;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mRemoteInputs;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 4:
                    return self;
            }
        }
    }

    /** build()Landroidx/core/app/NotificationCompat$Action; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    ((api.androidx.core.app.NotificationCompat$Action$Builder) self).checkContextualActionNullFields();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mRemoteInputs;
                    if (o3 == null) { block = 6; continue; }
                case 1:
                    o3 = ((api.java.util.ArrayList) o3).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.app.RemoteInput.class);
                    i5 = ((api.androidx.core.app.RemoteInput) o4).isDataOnly();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.List) o1).add(o4);
                    block = 2; continue;
                case 5:
                    ((api.java.util.List) o2).add(o4);
                    block = 2; continue;
                case 6:
                    i3 = ((api.java.util.List) o1).isEmpty();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o11 = o4;
                    block = 9; continue;
                case 8:
                    i3 = ((api.java.util.List) o1).size();
                    o3 = new api.androidx.core.app.RemoteInput[i3];
                    o1 = ((api.java.util.List) o1).toArray(o3);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.app.RemoteInput[].class);
                    o11 = o1;
                case 9:
                    i1 = ((api.java.util.List) o2).isEmpty();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o10 = o4;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.util.List) o2).size();
                    o1 = new api.androidx.core.app.RemoteInput[i1];
                    o1 = ((api.java.util.List) o2).toArray(o1);
                    o4 = o1;
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.app.RemoteInput[].class);
                    block = 10; continue;
                case 12:
                    o1 = api.androidx.core.app.NotificationCompat$Action.$allocate();
                    o6 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mIcon;
                    o7 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mTitle;
                    o8 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mIntent;
                    o9 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mExtras;
                    i12 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mAllowGeneratedReplies;
                    i13 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mSemanticAction;
                    i14 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mShowsUserInterface;
                    i15 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mIsContextual;
                    i2 = ((api.androidx.core.app.NotificationCompat$Action$Builder) o0).mAuthenticationRequired;
                    o5 = o1;
                    i16 = i2;
                    ((api.androidx.core.app.NotificationCompat$Action) o5).$init(o6, o7, o8, o9, o10, o11, i12, i13, i14, i15, i16);
                    return o1;
            }
        }
    }

    /** extend(Landroidx/core/app/NotificationCompat$Action$Extender;)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object extend(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$Extender) arg1).extend(self);
        return self;
    }

    /** getExtras()Landroid/os/Bundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mExtras;
        return o0;
    }

    /** setAllowGeneratedReplies(Z)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object setAllowGeneratedReplies(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mAllowGeneratedReplies = arg1;
        return self;
    }

    /** setAuthenticationRequired(Z)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object setAuthenticationRequired(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mAuthenticationRequired = arg1;
        return self;
    }

    /** setContextual(Z)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object setContextual(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mIsContextual = arg1;
        return self;
    }

    /** setSemanticAction(I)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object setSemanticAction(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mSemanticAction = arg1;
        return self;
    }

    /** setShowsUserInterface(Z)Landroidx/core/app/NotificationCompat$Action$Builder; */
    public static Object setShowsUserInterface(Object self, int arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompat$Action$Builder) self).mShowsUserInterface = arg1;
        return self;
    }
}
