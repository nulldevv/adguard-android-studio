package lowered.androidx.core.view.contentcapture;

/** androidx.core.view.contentcapture.ContentCaptureSessionCompat */
public final class ContentCaptureSessionCompat {
    public static final String KEY_VIEW_TREE_APPEARED = "TREAT_AS_VIEW_TREE_APPEARED";
    public static final String KEY_VIEW_TREE_APPEARING = "TREAT_AS_VIEW_TREE_APPEARING";
    /** Landroid/view/View; */
    public Object mView;
    /** Ljava/lang/Object; */
    public Object mWrappedObj;

    /** <init>(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj = arg1;
        ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mView = arg2;
        return;
    }

    /** toContentCaptureSessionCompat(Landroid/view/contentcapture/ContentCaptureSession;Landroid/view/View;)Landroidx/core/view/contentcapture/ContentCaptureSessionCompat; */
    public static Object toContentCaptureSessionCompat(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat.$allocate();
        ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) o0).$init(arg1, arg2);
        return o0;
    }

    /** newAutofillId(J)Landroid/view/autofill/AutofillId; */
    public static Object newAutofillId(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    o1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mView;
                    o1 = api.androidx.core.view.ViewCompat.getAutofillId(o1);
                    api.java.util.Objects.requireNonNull(o1);
                    o1 = ((api.androidx.core.view.autofill.AutofillIdCompat) o1).toAutofillId();
                    oA1 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.newAutofillId(o0, o1, arg1);
                    return oA1;
                case 2:
                    iA1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** newVirtualViewStructure(Landroid/view/autofill/AutofillId;J)Landroidx/core/view/ViewStructureCompat; */
    public static Object newVirtualViewStructure(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    arg1 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.newVirtualViewStructure(o0, arg1, arg2);
                    arg1 = api.androidx.core.view.ViewStructureCompat.toViewStructureCompat(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** notifyViewTextChanged(Landroid/view/autofill/AutofillId;Ljava/lang/CharSequence;)V */
    public static void notifyViewTextChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.notifyViewTextChanged(o0, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** notifyViewsAppeared(Ljava/util/List;)V */
    public static void notifyViewsAppeared(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api34Impl.notifyViewsAppeared(o0, arg1);
                    block = 7; continue;
                case 2:
                    i1 = 29;
                    if (i0 < i1) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    o1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mView;
                    o0 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.newViewStructure(o0, o1);
                    o1 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api23Impl.getExtras(o0);
                    o2 = "TREAT_AS_VIEW_TREE_APPEARING";
                    i3 = 1;
                    ((api.android.os.BaseBundle) o1).putBoolean(o2, i3);
                    o1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o1 = api.androidx.core.view.contentcapture.a.a(o1);
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(o1, o0);
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.java.util.List) arg1).size();
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o1 = api.androidx.core.view.contentcapture.a.a(o1);
                    o2 = ((api.java.util.List) arg1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewStructure.class);
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(o1, o2);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    arg1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    arg1 = api.androidx.core.view.contentcapture.a.a(arg1);
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mView;
                    arg1 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.newViewStructure(arg1, o0);
                    o0 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api23Impl.getExtras(arg1);
                    o1 = "TREAT_AS_VIEW_TREE_APPEARED";
                    ((api.android.os.BaseBundle) o0).putBoolean(o1, i3);
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(o0, arg1);
                case 7:
                    return;
            }
        }
    }

    /** notifyViewsDisappeared([J)V */
    public static void notifyViewsDisappeared(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    o1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mView;
                    o1 = api.androidx.core.view.ViewCompat.getAutofillId(o1);
                    api.java.util.Objects.requireNonNull(o1);
                    o1 = ((api.androidx.core.view.autofill.AutofillIdCompat) o1).toAutofillId();
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.notifyViewsDisappeared(o0, o1, arg1);
                    block = 4; continue;
                case 2:
                    i1 = 29;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    o1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mView;
                    o0 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.newViewStructure(o0, o1);
                    o1 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api23Impl.getExtras(o0);
                    o2 = "TREAT_AS_VIEW_TREE_APPEARING";
                    i3 = 1;
                    ((api.android.os.BaseBundle) o1).putBoolean(o2, i3);
                    o1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o1 = api.androidx.core.view.contentcapture.a.a(o1);
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(o1, o0);
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    o1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mView;
                    o1 = api.androidx.core.view.ViewCompat.getAutofillId(o1);
                    api.java.util.Objects.requireNonNull(o1);
                    o1 = ((api.androidx.core.view.autofill.AutofillIdCompat) o1).toAutofillId();
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.notifyViewsDisappeared(o0, o1, arg1);
                    arg1 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    arg1 = api.androidx.core.view.contentcapture.a.a(arg1);
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mView;
                    arg1 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.newViewStructure(arg1, o0);
                    o0 = api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api23Impl.getExtras(arg1);
                    o1 = "TREAT_AS_VIEW_TREE_APPEARED";
                    ((api.android.os.BaseBundle) o0).putBoolean(o1, i3);
                    o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
                    o0 = api.androidx.core.view.contentcapture.a.a(o0);
                    api.androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(o0, arg1);
                case 4:
                    return;
            }
        }
    }

    /** toContentCaptureSession()Landroid/view/contentcapture/ContentCaptureSession; */
    public static Object toContentCaptureSession(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.contentcapture.ContentCaptureSessionCompat) self).mWrappedObj;
        o0 = api.androidx.core.view.contentcapture.a.a(o0);
        return o0;
    }
}
