package lowered.androidx.fragment.app;

/** DialogFragment.java (androidx.fragment.app.DialogFragment) */
public final class DialogFragment {
    public static final String SAVED_BACK_STACK_ID = "android:backStackId";
    public static final String SAVED_CANCELABLE = "android:cancelable";
    public static final String SAVED_DIALOG_STATE_TAG = "android:savedDialogState";
    public static final String SAVED_INTERNAL_DIALOG_SHOWING = "android:dialogShowing";
    public static final String SAVED_SHOWS_DIALOG = "android:showsDialog";
    public static final String SAVED_STYLE = "android:style";
    public static final String SAVED_THEME = "android:theme";
    public static final int STYLE_NORMAL = 0;
    public static final int STYLE_NO_FRAME = 2;
    public static final int STYLE_NO_INPUT = 3;
    public static final int STYLE_NO_TITLE = 1;
    public int mBackStackId;
    public boolean mCancelable;
    public boolean mCreatingDialog;
    /** Landroid/app/Dialog; */
    public Object mDialog;
    public boolean mDialogCreated;
    /** Ljava/lang/Runnable; */
    public Object mDismissRunnable;
    public boolean mDismissed;
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Landroidx/lifecycle/Observer; */
    public Object mObserver;
    /** Landroid/content/DialogInterface$OnCancelListener; */
    public Object mOnCancelListener;
    /** Landroid/content/DialogInterface$OnDismissListener; */
    public Object mOnDismissListener;
    public boolean mShownByMe;
    public boolean mShowsDialog;
    public int mStyle;
    public int mTheme;
    public boolean mViewDestroyed;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.fragment.app.Fragment) self).$init();
        o0 = api.androidx.fragment.app.DialogFragment$1.$allocate();
        ((api.androidx.fragment.app.DialogFragment$1) o0).$init(self);
        ((api.androidx.fragment.app.DialogFragment) self).mDismissRunnable = o0;
        o0 = api.androidx.fragment.app.DialogFragment$2.$allocate();
        ((api.androidx.fragment.app.DialogFragment$2) o0).$init(self);
        ((api.androidx.fragment.app.DialogFragment) self).mOnCancelListener = o0;
        o0 = api.androidx.fragment.app.DialogFragment$3.$allocate();
        ((api.androidx.fragment.app.DialogFragment$3) o0).$init(self);
        ((api.androidx.fragment.app.DialogFragment) self).mOnDismissListener = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.DialogFragment) self).mStyle = i0;
        ((api.androidx.fragment.app.DialogFragment) self).mTheme = i0;
        i1 = 1;
        ((api.androidx.fragment.app.DialogFragment) self).mCancelable = i1;
        ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog = i1;
        i1 = -1;
        ((api.androidx.fragment.app.DialogFragment) self).mBackStackId = i1;
        o1 = api.androidx.fragment.app.DialogFragment$4.$allocate();
        ((api.androidx.fragment.app.DialogFragment$4) o1).$init(self);
        ((api.androidx.fragment.app.DialogFragment) self).mObserver = o1;
        ((api.androidx.fragment.app.DialogFragment) self).mDialogCreated = i0;
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$init(arg1);
        oA1 = api.androidx.fragment.app.DialogFragment$1.$allocate();
        ((api.androidx.fragment.app.DialogFragment$1) oA1).$init(self);
        ((api.androidx.fragment.app.DialogFragment) self).mDismissRunnable = oA1;
        oA1 = api.androidx.fragment.app.DialogFragment$2.$allocate();
        ((api.androidx.fragment.app.DialogFragment$2) oA1).$init(self);
        ((api.androidx.fragment.app.DialogFragment) self).mOnCancelListener = oA1;
        oA1 = api.androidx.fragment.app.DialogFragment$3.$allocate();
        ((api.androidx.fragment.app.DialogFragment$3) oA1).$init(self);
        ((api.androidx.fragment.app.DialogFragment) self).mOnDismissListener = oA1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.fragment.app.DialogFragment) self).mStyle = arg1;
        ((api.androidx.fragment.app.DialogFragment) self).mTheme = arg1;
        i0 = 1;
        ((api.androidx.fragment.app.DialogFragment) self).mCancelable = i0;
        ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog = i0;
        i0 = -1;
        ((api.androidx.fragment.app.DialogFragment) self).mBackStackId = i0;
        o0 = api.androidx.fragment.app.DialogFragment$4.$allocate();
        ((api.androidx.fragment.app.DialogFragment$4) o0).$init(self);
        ((api.androidx.fragment.app.DialogFragment) self).mObserver = o0;
        ((api.androidx.fragment.app.DialogFragment) self).mDialogCreated = arg1;
        return;
    }

    /** access$000(Landroidx/fragment/app/DialogFragment;)Landroid/app/Dialog; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.DialogFragment) arg1).mDialog;
        return arg1;
    }

    /** access$100(Landroidx/fragment/app/DialogFragment;)Landroid/content/DialogInterface$OnDismissListener; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.fragment.app.DialogFragment) arg1).mOnDismissListener;
        return arg1;
    }

    /** access$200(Landroidx/fragment/app/DialogFragment;)Z */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.fragment.app.DialogFragment) arg1).mShowsDialog;
        return iA0;
    }

    /** dismissInternal(ZZZ)V */
    public static void dismissInternal(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mDismissed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.fragment.app.DialogFragment) self).mDismissed = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.DialogFragment) self).mShownByMe = i1;
                    o1 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (o1 == null) { block = 7; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    ((api.android.app.Dialog) o1).setOnDismissListener(o2);
                    o1 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    ((api.android.app.Dialog) o1).dismiss();
                    if (arg2 != 0) { block = 7; continue; }
                case 4:
                    oA2 = api.android.os.Looper.myLooper();
                    o1 = ((api.androidx.fragment.app.DialogFragment) self).mHandler;
                    o1 = ((api.android.os.Handler) o1).getLooper();
                    if (oA2 != o1) { block = 6; continue; }
                case 5:
                    oA2 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    ((api.androidx.fragment.app.DialogFragment) self).onDismiss(oA2);
                    block = 7; continue;
                case 6:
                    oA2 = ((api.androidx.fragment.app.DialogFragment) self).mHandler;
                    o1 = ((api.androidx.fragment.app.DialogFragment) self).mDismissRunnable;
                    ((api.android.os.Handler) oA2).post(o1);
                case 7:
                    ((api.androidx.fragment.app.DialogFragment) self).mViewDestroyed = i0;
                    arg2 = ((api.androidx.fragment.app.DialogFragment) self).mBackStackId;
                    if (arg2 < 0) { block = 12; continue; }
                case 8:
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    arg2 = ((api.androidx.fragment.app.DialogFragment) self).mBackStackId;
                    ((api.androidx.fragment.app.FragmentManager) oA1).popBackStackImmediate(arg2, i0);
                    block = 11; continue;
                case 10:
                    oA2 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    arg3 = ((api.androidx.fragment.app.DialogFragment) self).mBackStackId;
                    ((api.androidx.fragment.app.FragmentManager) oA2).popBackStack(arg3, i0, arg1);
                case 11:
                    arg1 = -1;
                    ((api.androidx.fragment.app.DialogFragment) self).mBackStackId = arg1;
                    block = 17; continue;
                case 12:
                    oA2 = ((api.androidx.fragment.app.Fragment) self).getParentFragmentManager();
                    oA2 = ((api.androidx.fragment.app.FragmentManager) oA2).beginTransaction();
                    ((api.androidx.fragment.app.FragmentTransaction) oA2).setReorderingAllowed(i0);
                    ((api.androidx.fragment.app.FragmentTransaction) oA2).remove(self);
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    ((api.androidx.fragment.app.FragmentTransaction) oA2).commitNow();
                    block = 17; continue;
                case 14:
                    if (arg1 == 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.fragment.app.FragmentTransaction) oA2).commitAllowingStateLoss();
                    block = 17; continue;
                case 16:
                    ((api.androidx.fragment.app.FragmentTransaction) oA2).commit();
                case 17:
                    return;
            }
        }
    }

    /** prepareDialog(Landroid/os/Bundle;)V */
    public static void prepareDialog(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mDialogCreated;
                    if (i0 != 0) { block = 12; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                case 4:
                    try {
                        ((api.androidx.fragment.app.DialogFragment) self).mCreatingDialog = i1;
                        arg1 = ((api.androidx.fragment.app.DialogFragment) self).onCreateDialog(arg1);
                        ((api.androidx.fragment.app.DialogFragment) self).mDialog = arg1;
                        i2 = ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog;
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.androidx.fragment.app.DialogFragment) self).mStyle;
                        ((api.androidx.fragment.app.DialogFragment) self).setupDialog(arg1, i2);
                        arg1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                        i2 = (arg1 instanceof api.android.app.Activity ? 1 : 0);
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                        arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                        ((api.android.app.Dialog) o2).setOwnerActivity(arg1);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                        i2 = ((api.androidx.fragment.app.DialogFragment) self).mCancelable;
                        ((api.android.app.Dialog) arg1).setCancelable(i2);
                        arg1 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                        o2 = ((api.androidx.fragment.app.DialogFragment) self).mOnCancelListener;
                        ((api.android.app.Dialog) arg1).setOnCancelListener(o2);
                        arg1 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                        o2 = ((api.androidx.fragment.app.DialogFragment) self).mOnDismissListener;
                        ((api.android.app.Dialog) arg1).setOnDismissListener(o2);
                        ((api.androidx.fragment.app.DialogFragment) self).mDialogCreated = i1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        ((api.androidx.fragment.app.DialogFragment) self).mDialog = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    ((api.androidx.fragment.app.DialogFragment) self).mCreatingDialog = i0;
                    block = 12; continue;
                case 11:
                    ((api.androidx.fragment.app.DialogFragment) self).mCreatingDialog = i0;
                    throw (Throwable) arg1;
                case 12:
                    return;
            }
        }
    }

    /** createFragmentContainer()Landroidx/fragment/app/FragmentContainer; */
    public static Object createFragmentContainer(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.fragment.app.Fragment) self).$parent$createFragmentContainer();
        o1 = api.androidx.fragment.app.DialogFragment$5.$allocate();
        ((api.androidx.fragment.app.DialogFragment$5) o1).$init(self, o0);
        return o1;
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.DialogFragment) self).dismissInternal(i0, i0, i0);
        return;
    }

    /** dismissAllowingStateLoss()V */
    public static void dismissAllowingStateLoss(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.androidx.fragment.app.DialogFragment) self).dismissInternal(i0, i1, i1);
        return;
    }

    /** dismissNow()V */
    public static void dismissNow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.androidx.fragment.app.DialogFragment) self).dismissInternal(i0, i0, i1);
        return;
    }

    /** getDialog()Landroid/app/Dialog; */
    public static Object getDialog(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
        return o0;
    }

    /** getShowsDialog()Z */
    public static int getShowsDialog(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog;
        return i0;
    }

    /** getTheme()I */
    public static int getTheme(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.DialogFragment) self).mTheme;
        return i0;
    }

    /** isCancelable()Z */
    public static int isCancelable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.DialogFragment) self).mCancelable;
        return i0;
    }

    /** onActivityCreated(Landroid/os/Bundle;)V */
    public static void onActivityCreated(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.Fragment) self).$parent$onActivityCreated(arg1);
        return;
    }

    /** onAttach(Landroid/content/Context;)V */
    public static void onAttach(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onAttach(arg1);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwnerLiveData();
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mObserver;
                    ((api.androidx.lifecycle.LiveData) arg1).observeForever(o0);
                    iA1 = ((api.androidx.fragment.app.DialogFragment) self).mShownByMe;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.fragment.app.DialogFragment) self).mDismissed = iA1;
                case 2:
                    return;
            }
        }
    }

    /** onCancel(Landroid/content/DialogInterface;)V */
    public static void onCancel(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onCreate(arg1);
                    o0 = api.android.os.Handler.$allocate();
                    ((api.android.os.Handler) o0).$init();
                    ((api.androidx.fragment.app.DialogFragment) self).mHandler = o0;
                    i0 = ((api.androidx.fragment.app.Fragment) self).mContainerId;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog = i0;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = "android:style";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i2);
                    ((api.androidx.fragment.app.DialogFragment) self).mStyle = i0;
                    o0 = "android:theme";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0, i2);
                    ((api.androidx.fragment.app.DialogFragment) self).mTheme = i0;
                    o0 = "android:cancelable";
                    i0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0, i1);
                    ((api.androidx.fragment.app.DialogFragment) self).mCancelable = i0;
                    o0 = "android:showsDialog";
                    i1 = ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog;
                    i0 = ((api.android.os.BaseBundle) arg1).getBoolean(o0, i1);
                    ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog = i0;
                    o0 = "android:backStackId";
                    i1 = -1;
                    iA1 = ((api.android.os.BaseBundle) arg1).getInt(o0, i1);
                    ((api.androidx.fragment.app.DialogFragment) self).mBackStackId = iA1;
                case 5:
                    return;
            }
        }
    }

    /** onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog; */
    public static Object onCreateDialog(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 3;
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "onCreateDialog called for DialogFragment ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "FragmentManager";
                    api.android.util.Log.d(o0, arg1);
                case 2:
                    arg1 = api.androidx.activity.ComponentDialog.$allocate();
                    o0 = ((api.androidx.fragment.app.Fragment) self).requireContext();
                    i1 = ((api.androidx.fragment.app.DialogFragment) self).getTheme();
                    ((api.androidx.activity.ComponentDialog) arg1).$init(o0, i1);
                    return arg1;
            }
        }
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    ((api.androidx.fragment.app.DialogFragment) self).mViewDestroyed = i1;
                    i1 = 0;
                    o1 = null;
                    ((api.android.app.Dialog) o0).setOnDismissListener(o1);
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    ((api.android.app.Dialog) o0).dismiss();
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mDismissed;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    ((api.androidx.fragment.app.DialogFragment) self).onDismiss(o0);
                case 3:
                    ((api.androidx.fragment.app.DialogFragment) self).mDialog = o1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.fragment.app.DialogFragment) self).mDialogCreated = i0;
                case 4:
                    return;
            }
        }
    }

    /** onDetach()V */
    public static void onDetach(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDetach();
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mShownByMe;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mDismissed;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    ((api.androidx.fragment.app.DialogFragment) self).mDismissed = i0;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwnerLiveData();
                    o1 = ((api.androidx.fragment.app.DialogFragment) self).mObserver;
                    ((api.androidx.lifecycle.LiveData) o0).removeObserver(o1);
                    return;
            }
        }
    }

    /** onDismiss(Landroid/content/DialogInterface;)V */
    public static void onDismiss(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.fragment.app.DialogFragment) self).mViewDestroyed;
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    iA1 = 3;
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(iA1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "onDismiss called for DialogFragment ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "FragmentManager";
                    api.android.util.Log.d(o0, arg1);
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    i0 = 1;
                    ((api.androidx.fragment.app.DialogFragment) self).dismissInternal(i0, i0, iA1);
                case 4:
                    return;
            }
        }
    }

    /** onFindViewById(I)Landroid/view/View; */
    public static Object onFindViewById(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.android.app.Dialog) o0).findViewById(arg1);
                    return oA1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** onGetLayoutInflater(Landroid/os/Bundle;)Landroid/view/LayoutInflater; */
    public static Object onGetLayoutInflater(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).$parent$onGetLayoutInflater(arg1);
                    i1 = ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog;
                    i2 = 2;
                    o3 = "FragmentManager";
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i1 = ((api.androidx.fragment.app.DialogFragment) self).mCreatingDialog;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    ((api.androidx.fragment.app.DialogFragment) self).prepareDialog(arg1);
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i2);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "get layout inflater for DialogFragment ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(self);
                    o1 = " from dialog context";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.android.util.Log.d(o3, arg1);
                case 5:
                    arg1 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.android.app.Dialog) arg1).getContext();
                    o0 = ((api.android.view.LayoutInflater) o0).cloneInContext(arg1);
                case 7:
                    return o0;
                case 8:
                    iA1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i2);
                    if (iA1 == 0) { block = 12; continue; }
                case 9:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "getting layout inflater for DialogFragment ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    i1 = ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog;
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "mShowsDialog = false: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.d(o3, arg1);
                    block = 12; continue;
                case 11:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "mCreatingDialog = true: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.d(o3, arg1);
                case 12:
                    return o0;
            }
        }
    }

    /** onHasView()Z */
    public static int onHasView(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.fragment.app.DialogFragment) self).mDialogCreated;
        return i0;
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onSaveInstanceState(arg1);
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.app.Dialog) o0).onSaveInstanceState();
                    o1 = "android:dialogShowing";
                    i2 = 0;
                    o2 = null;
                    ((api.android.os.BaseBundle) o0).putBoolean(o1, i2);
                    o1 = "android:savedDialogState";
                    ((api.android.os.Bundle) arg1).putBundle(o1, o0);
                case 2:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mStyle;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = "android:style";
                    ((api.android.os.BaseBundle) arg1).putInt(o1, i0);
                case 4:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mTheme;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o1 = "android:theme";
                    ((api.android.os.BaseBundle) arg1).putInt(o1, i0);
                case 6:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mCancelable;
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o1 = "android:cancelable";
                    ((api.android.os.BaseBundle) arg1).putBoolean(o1, i0);
                case 8:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog;
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    o1 = "android:showsDialog";
                    ((api.android.os.BaseBundle) arg1).putBoolean(o1, i0);
                case 10:
                    i0 = ((api.androidx.fragment.app.DialogFragment) self).mBackStackId;
                    i1 = -1;
                    if (i0 == i1) { block = 12; continue; }
                case 11:
                    o1 = "android:backStackId";
                    ((api.android.os.BaseBundle) arg1).putInt(o1, i0);
                case 12:
                    return;
            }
        }
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onStart();
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.fragment.app.DialogFragment) self).mViewDestroyed = i1;
                    ((api.android.app.Dialog) o0).show();
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    o0 = ((api.android.app.Dialog) o0).getWindow();
                    o0 = ((api.android.view.Window) o0).getDecorView();
                    api.androidx.lifecycle.ViewTreeLifecycleOwner.set(o0, self);
                    api.androidx.lifecycle.ViewTreeViewModelStoreOwner.set(o0, self);
                    api.androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(o0, self);
                case 2:
                    return;
            }
        }
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onStop();
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Dialog) o0).hide();
                case 2:
                    return;
            }
        }
    }

    /** onViewStateRestored(Landroid/os/Bundle;)V */
    public static void onViewStateRestored(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewStateRestored(arg1);
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    o0 = "android:savedDialogState";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o0);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    ((api.android.app.Dialog) o0).onRestoreInstanceState(arg1);
                case 4:
                    return;
            }
        }
    }

    /** performCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V */
    public static void performCreateView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$performCreateView(arg1, arg2, arg3);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).mView;
                    if (arg1 != null) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    if (arg3 == null) { block = 5; continue; }
                case 3:
                    arg1 = "android:savedDialogState";
                    arg1 = ((api.android.os.Bundle) arg3).getBundle(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg2 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    ((api.android.app.Dialog) arg2).onRestoreInstanceState(arg1);
                case 5:
                    return;
            }
        }
    }

    /** requireComponentDialog()Landroidx/activity/ComponentDialog; */
    public static Object requireComponentDialog(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).requireDialog();
                    i1 = (o0 instanceof api.androidx.activity.ComponentDialog ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.ComponentDialog.class);
                    return o0;
                case 2:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "DialogFragment ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(self);
                    o3 = " did not return a ComponentDialog instance from requireDialog(). The actual Dialog is ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** requireDialog()Landroid/app/Dialog; */
    public static Object requireDialog(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).getDialog();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "DialogFragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " does not have a Dialog.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setCancelable(Z)V */
    public static void setCancelable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.DialogFragment) self).mCancelable = arg1;
                    o0 = ((api.androidx.fragment.app.DialogFragment) self).mDialog;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Dialog) o0).setCancelable(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setShowsDialog(Z)V */
    public static void setShowsDialog(Object self, int arg1) throws Throwable {
        ((api.androidx.fragment.app.DialogFragment) self).mShowsDialog = arg1;
        return;
    }

    /** setStyle(II)V */
    public static void setStyle(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = api.androidx.fragment.app.FragmentManager.isLoggingEnabled(i0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Setting style and theme for DialogFragment ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o2 = " to ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "FragmentManager";
                    api.android.util.Log.d(o2, o1);
                case 2:
                    ((api.androidx.fragment.app.DialogFragment) self).mStyle = arg1;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    arg1 = 0x1030059;
                    ((api.androidx.fragment.app.DialogFragment) self).mTheme = arg1;
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.fragment.app.DialogFragment) self).mTheme = arg2;
                case 7:
                    return;
            }
        }
    }

    /** setupDialog(Landroid/app/Dialog;I)V */
    public static void setupDialog(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 == i0) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (arg2 == i1) { block = 6; continue; }
                case 2:
                    i1 = 3;
                    if (arg2 == i1) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    oA2 = ((api.android.app.Dialog) arg1).getWindow();
                    if (oA2 == null) { block = 6; continue; }
                case 5:
                    i1 = 24;
                    ((api.android.view.Window) oA2).addFlags(i1);
                case 6:
                    ((api.android.app.Dialog) arg1).requestWindowFeature(i0);
                case 7:
                    return;
            }
        }
    }

    /** show(Landroidx/fragment/app/FragmentTransaction;Ljava/lang/String;)I */
    public static int show(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.DialogFragment) self).mDismissed = i0;
        i1 = 1;
        ((api.androidx.fragment.app.DialogFragment) self).mShownByMe = i1;
        ((api.androidx.fragment.app.FragmentTransaction) arg1).add(self, arg2);
        ((api.androidx.fragment.app.DialogFragment) self).mViewDestroyed = i0;
        iA1 = ((api.androidx.fragment.app.FragmentTransaction) arg1).commit();
        ((api.androidx.fragment.app.DialogFragment) self).mBackStackId = iA1;
        return iA1;
    }

    /** show(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V */
    public static void show$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.DialogFragment) self).mDismissed = i0;
        i0 = 1;
        ((api.androidx.fragment.app.DialogFragment) self).mShownByMe = i0;
        arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).beginTransaction();
        ((api.androidx.fragment.app.FragmentTransaction) arg1).setReorderingAllowed(i0);
        ((api.androidx.fragment.app.FragmentTransaction) arg1).add(self, arg2);
        ((api.androidx.fragment.app.FragmentTransaction) arg1).commit();
        return;
    }

    /** showNow(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V */
    public static void showNow(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.fragment.app.DialogFragment) self).mDismissed = i0;
        i0 = 1;
        ((api.androidx.fragment.app.DialogFragment) self).mShownByMe = i0;
        arg1 = ((api.androidx.fragment.app.FragmentManager) arg1).beginTransaction();
        ((api.androidx.fragment.app.FragmentTransaction) arg1).setReorderingAllowed(i0);
        ((api.androidx.fragment.app.FragmentTransaction) arg1).add(self, arg2);
        ((api.androidx.fragment.app.FragmentTransaction) arg1).commitNow();
        return;
    }
}
