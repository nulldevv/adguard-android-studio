package lowered.com.adguard.mobile.multikit.common.ui.view;

/** ConstructEditText.kt (com.adguard.mobile.multikit.common.ui.view.ConstructEditText) */
public final class ConstructEditText {
    /** Ljava/util/List; */
    public Object listeners;
    /** Ljava/util/LinkedHashSet; */
    public Object externalTextWatchers;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.androidx.appcompat.widget.AppCompatEditText) self).$init(context, attrs, defStyleAttr);
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).listeners = context;
        context = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) context).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).externalTextWatchers = context;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.com.google.android.material.R$attr.editTextStyle;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Landroid/text/TextWatcher;)V */
    public static void a(Object self, Object watcher) throws Throwable {
        Object o0 = null;
        o0 = "watcher";
        api.kotlin.jvm.internal.Intrinsics.f(watcher, o0);
        ((api.android.widget.TextView) self).$parent$addTextChangedListener(watcher);
        return;
    }

    /** addTextChangedListener(Landroid/text/TextWatcher;)V */
    public static void addTextChangedListener(Object self, Object watcher) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (watcher != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).externalTextWatchers;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.AbstractCollection) o0).add(watcher);
                case 4:
                    ((api.android.widget.TextView) self).$parent$addTextChangedListener(watcher);
                    return;
            }
        }
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;)V */
    public static void b(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).listeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).add(listener);
                case 2:
                    return;
            }
        }
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;)V */
    public static void c(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).listeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).remove(listener);
                case 2:
                    return;
            }
        }
    }

    /** dispatchRestoreInstanceState(Landroid/util/SparseArray;)V */
    public static void dispatchRestoreInstanceState(Object self, Object container) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (container == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getId();
                    ((api.android.util.SparseArray) container).remove(i0);
                case 2:
                    ((api.android.view.View) self).$parent$dispatchRestoreInstanceState(container);
                    return;
            }
        }
    }

    /** onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object self, Object outAttrs) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = "outAttrs";
        api.kotlin.jvm.internal.Intrinsics.f(outAttrs, o0);
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).$parent$onCreateInputConnection(outAttrs);
        i1 = ((api.android.view.inputmethod.EditorInfo) outAttrs).imeOptions;
        i2 = 0x2000000;
        i1 = i1 | i2;
        ((api.android.view.inputmethod.EditorInfo) outAttrs).imeOptions = i1;
        return o0;
    }

    /** onSelectionChanged(II)V */
    public static void onSelectionChanged(Object self, int selStart, int selEnd) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$onSelectionChanged(selStart, selEnd);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).listeners;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText$a.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText$a) o1).c(selStart, selEnd);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** removeTextChangedListener(Landroid/text/TextWatcher;)V */
    public static void removeTextChangedListener(Object self, Object watcher) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (watcher != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).externalTextWatchers;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.AbstractCollection) o0).remove(watcher);
                case 4:
                    ((api.android.widget.TextView) self).$parent$removeTextChangedListener(watcher);
                    return;
            }
        }
    }

    /** setTextQuietly(Ljava/lang/CharSequence;)V */
    public static void setTextQuietly(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.f(text, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).externalTextWatchers;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = api.n6.q.Z0(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.text.TextWatcher.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).removeTextChangedListener(o2);
                    block = 4; continue;
                case 6:
                    ((api.android.widget.TextView) self).setText(text);
                    text = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) text).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) text).next();
                    o0 = bridge.Runtime.cast(o0, api.android.text.TextWatcher.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).addTextChangedListener(o0);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }
}
