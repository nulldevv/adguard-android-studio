package lowered.androidx.core.view.inputmethod;

/** InputConnectionCompat.java (androidx.core.view.inputmethod.InputConnectionCompat) */
public final class InputConnectionCompat {
    public static final String COMMIT_CONTENT_ACTION = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
    public static final String COMMIT_CONTENT_CONTENT_URI_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    public static final String COMMIT_CONTENT_CONTENT_URI_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    public static final String COMMIT_CONTENT_DESCRIPTION_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    public static final String COMMIT_CONTENT_DESCRIPTION_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    public static final String COMMIT_CONTENT_FLAGS_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    public static final String COMMIT_CONTENT_FLAGS_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    public static final String COMMIT_CONTENT_INTEROP_ACTION = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
    public static final String COMMIT_CONTENT_LINK_URI_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    public static final String COMMIT_CONTENT_LINK_URI_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    public static final String COMMIT_CONTENT_OPTS_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    public static final String COMMIT_CONTENT_OPTS_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    public static final String COMMIT_CONTENT_RESULT_INTEROP_RECEIVER_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    public static final String COMMIT_CONTENT_RESULT_RECEIVER_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    public static final String EXTRA_INPUT_CONTENT_INFO = "androidx.core.view.extra.INPUT_CONTENT_INFO";
    public static final int INPUT_CONTENT_GRANT_READ_URI_PERMISSION = 1;
    public static final String LOG_TAG = "InputConnectionCompat";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/view/View;Landroidx/core/view/inputmethod/InputContentInfoCompat;ILandroid/os/Bundle;)Z */
    public static int a(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.view.inputmethod.InputConnectionCompat.lambda$createOnCommitContentListenerUsingPerformReceiveContent$0(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** commitContent(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;Landroidx/core/view/inputmethod/InputContentInfoCompat;ILandroid/os/Bundle;)Z */
    public static int commitContent(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        arg2 = ((api.androidx.core.view.inputmethod.InputContentInfoCompat) arg3).unwrap();
        arg2 = bridge.Runtime.cast(arg2, api.android.view.inputmethod.InputContentInfo.class);
        iA0 = api.androidx.core.view.inputmethod.InputConnectionCompat$Api25Impl.commitContent(arg1, arg2, arg4, arg5);
        return iA0;
    }

    /** createOnCommitContentListenerUsingPerformReceiveContent(Landroid/view/View;)Landroidx/core/view/inputmethod/InputConnectionCompat$OnCommitContentListener; */
    public static Object createOnCommitContentListenerUsingPerformReceiveContent(Object arg1) throws Throwable {
        Object o0 = null;
        api.androidx.core.util.Preconditions.checkNotNull(arg1);
        o0 = api.androidx.core.view.inputmethod.a.$allocate();
        ((api.androidx.core.view.inputmethod.a) o0).$init(arg1);
        return o0;
    }

    /** createWrapper(Landroid/view/View;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object createWrapper(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.androidx.core.view.inputmethod.InputConnectionCompat.createOnCommitContentListenerUsingPerformReceiveContent(arg1);
        arg1 = api.androidx.core.view.inputmethod.InputConnectionCompat.createWrapper$2(arg2, arg3, arg1);
        return arg1;
    }

    /** createWrapper(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;Landroidx/core/view/inputmethod/InputConnectionCompat$OnCommitContentListener;)Landroid/view/inputmethod/InputConnection; */
    public static Object createWrapper$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "inputConnection must be non-null";
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1, o0);
        o0 = "editorInfo must be non-null";
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg2, o0);
        arg2 = "onCommitContentListener must be non-null";
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg3, arg2);
        arg2 = api.androidx.core.view.inputmethod.InputConnectionCompat$1.$allocate();
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.inputmethod.InputConnectionCompat$1) arg2).$init(arg1, i0, arg3);
        return arg2;
    }

    /** handlePerformPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;Landroidx/core/view/inputmethod/InputConnectionCompat$OnCommitContentListener;)Z */
    public static int handlePerformPrivateCommand(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i6 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
                    i1 = api.android.text.TextUtils.$equals(o1, arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    iA0 = i0;
                    block = 6; continue;
                case 4:
                    o1 = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
                    iA0 = api.android.text.TextUtils.$equals(o1, arg1);
                    if (iA0 == 0) { block = 36; continue; }
                case 5:
                    iA0 = 1;
                case 6:
                    i1 = 0;
                    o1 = null;
                    if (iA0 == 0) { block = 9; continue; }
                case 7:
                    try {
                        o2 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        o2 = o1;
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o2 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.android.os.Bundle) arg2).getParcelable(o2);
                        o2 = bridge.Runtime.cast(o2, api.android.os.ResultReceiver.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    if (iA0 == 0) { block = 14; continue; }
                case 12:
                    try {
                        o3 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        o3 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        o3 = ((api.android.os.Bundle) arg2).getParcelable(o3);
                        o3 = bridge.Runtime.cast(o3, api.android.net.Uri.class);
                        if (iA0 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    try {
                        o4 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        o4 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        o4 = ((api.android.os.Bundle) arg2).getParcelable(o4);
                        o4 = bridge.Runtime.cast(o4, api.android.content.ClipDescription.class);
                        if (iA0 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    try {
                        o5 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 20:
                    try {
                        o5 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 21:
                    try {
                        o5 = ((api.android.os.Bundle) arg2).getParcelable(o5);
                        o5 = bridge.Runtime.cast(o5, api.android.net.Uri.class);
                        if (iA0 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 22:
                    try {
                        o6 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 23:
                    try {
                        o6 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 24:
                    try {
                        i6 = ((api.android.os.BaseBundle) arg2).getInt(o6);
                        if (iA0 == 0) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 25:
                    try {
                        arg1 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 26:
                    try {
                        arg1 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 27:
                    try {
                        arg1 = ((api.android.os.Bundle) arg2).getParcelable(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.Bundle.class);
                        if (o3 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 28:
                    try {
                        if (o4 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 29:
                    try {
                        arg2 = api.androidx.core.view.inputmethod.InputContentInfoCompat.$allocate();
                        ((api.androidx.core.view.inputmethod.InputContentInfoCompat) arg2).$init(o3, o4, o5);
                        i0 = ((api.androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener) arg3).onCommitContent(arg2, i6, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 30:
                    if (o2 == null) { block = 32; continue; }
                case 31:
                    ((api.android.os.ResultReceiver) o2).send(i0, o1);
                case 32:
                    return i0;
                case 33:
                    if (o2 == null) { block = 35; continue; }
                case 34:
                    ((api.android.os.ResultReceiver) o2).send(i0, o1);
                case 35:
                    throw (Throwable) arg1;
                case 36:
                    return i0;
            }
        }
    }

    /** lambda$createOnCommitContentListenerUsingPerformReceiveContent$0(Landroid/view/View;Landroidx/core/view/inputmethod/InputContentInfoCompat;ILandroid/os/Bundle;)Z */
    public static int lambda$createOnCommitContentListenerUsingPerformReceiveContent$0(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg3 = arg3 & i0;
                    i1 = 0;
                    o1 = null;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    try {
                        ((api.androidx.core.view.inputmethod.InputContentInfoCompat) arg2).requestPermission();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    oA2 = ((api.androidx.core.view.inputmethod.InputContentInfoCompat) arg2).unwrap();
                    oA2 = bridge.Runtime.cast(oA2, api.android.os.Parcelable.class);
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    arg4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) arg4).$init();
                    block = 5; continue;
                case 4:
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init(arg4);
                    arg4 = o2;
                case 5:
                    o2 = "androidx.core.view.extra.INPUT_CONTENT_INFO";
                    ((api.android.os.Bundle) arg4).putParcelable(o2, oA2);
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    arg2 = "InputConnectionCompat";
                    oA2 = "Can\'t insert content from IME; requestPermission() failed";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(arg2, oA2, arg1);
                    return i1;
                case 7:
                    oA2 = api.android.content.ClipData.$allocate();
                    o2 = ((api.androidx.core.view.inputmethod.InputContentInfoCompat) arg2).getDescription();
                    o3 = api.android.content.ClipData$Item.$allocate();
                    o4 = ((api.androidx.core.view.inputmethod.InputContentInfoCompat) arg2).getContentUri();
                    ((api.android.content.ClipData$Item) o3).$init(o4);
                    ((api.android.content.ClipData) oA2).$init(o2, o3);
                    o2 = api.androidx.core.view.ContentInfoCompat$Builder.$allocate();
                    i3 = 2;
                    ((api.androidx.core.view.ContentInfoCompat$Builder) o2).$init(oA2, i3);
                    arg2 = ((api.androidx.core.view.inputmethod.InputContentInfoCompat) arg2).getLinkUri();
                    arg2 = ((api.androidx.core.view.ContentInfoCompat$Builder) o2).setLinkUri(arg2);
                    arg2 = ((api.androidx.core.view.ContentInfoCompat$Builder) arg2).setExtras(arg4);
                    arg2 = ((api.androidx.core.view.ContentInfoCompat$Builder) arg2).build();
                    arg1 = api.androidx.core.view.ViewCompat.performReceiveContent(arg1, arg2);
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
            }
        }
    }
}
