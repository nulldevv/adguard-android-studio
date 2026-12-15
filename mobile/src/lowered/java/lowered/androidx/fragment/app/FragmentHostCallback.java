package lowered.androidx.fragment.app;

/** FragmentHostCallback.java (androidx.fragment.app.FragmentHostCallback) */
public abstract class FragmentHostCallback {
    /** Landroid/app/Activity; */
    public Object mActivity;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroidx/fragment/app/FragmentManager; */
    public Object mFragmentManager;
    /** Landroid/os/Handler; */
    public Object mHandler;
    public int mWindowAnimations;

    /** onGetHost()Ljava/lang/Object; */
    public abstract Object onGetHost();

    /** <init>(Landroid/app/Activity;Landroid/content/Context;Landroid/os/Handler;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        ((api.androidx.fragment.app.FragmentContainer) self).$init();
        o0 = api.androidx.fragment.app.FragmentManagerImpl.$allocate();
        ((api.androidx.fragment.app.FragmentManagerImpl) o0).$init();
        ((api.androidx.fragment.app.FragmentHostCallback) self).mFragmentManager = o0;
        ((api.androidx.fragment.app.FragmentHostCallback) self).mActivity = arg1;
        arg1 = "context == null";
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.content.Context.class);
        ((api.androidx.fragment.app.FragmentHostCallback) self).mContext = arg1;
        arg1 = "handler == null";
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg3, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.os.Handler.class);
        ((api.androidx.fragment.app.FragmentHostCallback) self).mHandler = arg1;
        ((api.androidx.fragment.app.FragmentHostCallback) self).mWindowAnimations = arg4;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/os/Handler;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.androidx.fragment.app.FragmentHostCallback) self).$init(o0, arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.os.Handler.$allocate();
        ((api.android.os.Handler) o0).$init();
        i1 = 0;
        o1 = null;
        ((api.androidx.fragment.app.FragmentHostCallback) self).$init(arg1, arg1, o0, i1);
        return;
    }

    /** getActivity()Landroid/app/Activity; */
    public static Object getActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentHostCallback) self).mActivity;
        return o0;
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentHostCallback) self).mContext;
        return o0;
    }

    /** getHandler()Landroid/os/Handler; */
    public static Object getHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentHostCallback) self).mHandler;
        return o0;
    }

    /** onDump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V */
    public static void onDump(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        return;
    }

    /** onFindViewById(I)Landroid/view/View; */
    public static Object onFindViewById(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return oA1;
    }

    /** onGetLayoutInflater()Landroid/view/LayoutInflater; */
    public static Object onGetLayoutInflater(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.FragmentHostCallback) self).mContext;
        o0 = api.android.view.LayoutInflater.from(o0);
        return o0;
    }

    /** onGetWindowAnimations()I */
    public static int onGetWindowAnimations(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.FragmentHostCallback) self).mWindowAnimations;
        return i0;
    }

    /** onHasView()Z */
    public static int onHasView(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onHasWindowAnimations()Z */
    public static int onHasWindowAnimations(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onRequestPermissionsFromFragment(Landroidx/fragment/app/Fragment;[Ljava/lang/String;I)V */
    public static void onRequestPermissionsFromFragment(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        return;
    }

    /** onShouldSaveFragmentState(Landroidx/fragment/app/Fragment;)Z */
    public static int onShouldSaveFragmentState(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** onShouldShowRequestPermissionRationale(Ljava/lang/String;)Z */
    public static int onShouldShowRequestPermissionRationale(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onStartActivityFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/Intent;I)V */
    public static void onStartActivityFromFragment(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.FragmentHostCallback) self).onStartActivityFromFragment(arg1, arg2, arg3, o0);
        return;
    }

    /** onStartActivityFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V */
    public static void onStartActivityFromFragment$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = -1;
                    if (arg3 != iA1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.FragmentHostCallback) self).mContext;
                    api.androidx.core.content.ContextCompat.startActivity(arg1, arg2, arg4);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Starting activity with a requestCode requires a FragmentActivity host";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onStartIntentSenderFromFragment(Landroidx/fragment/app/Fragment;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V */
    public static void onStartIntentSenderFromFragment(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o8 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i3 = arg3;
                    if (i3 != i0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    o1 = ((api.androidx.fragment.app.FragmentHostCallback) o0).mActivity;
                    o2 = arg2;
                    i3 = arg3;
                    o4 = arg4;
                    i5 = arg5;
                    i6 = arg6;
                    i7 = arg7;
                    o8 = arg8;
                    api.androidx.core.app.ActivityCompat.startIntentSenderForResult(o1, o2, i3, o4, i5, i6, i7, o8);
                    return;
                case 2:
                    o0 = self;
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = "Starting intent sender with a requestCode requires a FragmentActivity host";
                    ((api.java.lang.IllegalStateException) o1).$init(o2);
                    throw (Throwable) o1;
            }
        }
    }

    /** onSupportInvalidateOptionsMenu()V */
    public static void onSupportInvalidateOptionsMenu(Object self) throws Throwable {
        return;
    }
}
