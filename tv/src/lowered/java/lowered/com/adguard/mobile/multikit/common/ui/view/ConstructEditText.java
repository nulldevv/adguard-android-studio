package lowered.com.adguard.mobile.multikit.common.ui.view;

/** com.adguard.mobile.multikit.common.ui.view.ConstructEditText */
public final class ConstructEditText {
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/LinkedHashSet; */
    public Object i;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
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
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.appcompat.widget.AppCompatEditText) self).$init(arg1, arg2, arg3);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).e = arg1;
        arg1 = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) arg1).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).i = arg1;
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
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "watcher";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.android.widget.TextView) self).$parent$addTextChangedListener(arg1);
        return;
    }

    /** addTextChangedListener(Landroid/text/TextWatcher;)V */
    public static void addTextChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.AbstractCollection) o0).add(arg1);
                case 4:
                    ((api.android.widget.TextView) self).$parent$addTextChangedListener(arg1);
                    return;
            }
        }
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText$a;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).remove(arg1);
                case 2:
                    return;
            }
        }
    }

    /** dispatchRestoreInstanceState(Landroid/util/SparseArray;)V */
    public static void dispatchRestoreInstanceState(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getId();
                    ((api.android.util.SparseArray) arg1).remove(i0);
                case 2:
                    ((api.android.view.View) self).$parent$dispatchRestoreInstanceState(arg1);
                    return;
            }
        }
    }

    /** onCreateInputConnection(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = "outAttrs";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.appcompat.widget.AppCompatEditText) self).$parent$onCreateInputConnection(arg1);
        i1 = ((api.android.view.inputmethod.EditorInfo) arg1).imeOptions;
        i2 = 0x2000000;
        i1 = i1 | i2;
        ((api.android.view.inputmethod.EditorInfo) arg1).imeOptions = i1;
        return o0;
    }

    /** onSelectionChanged(II)V */
    public static void onSelectionChanged(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$onSelectionChanged(arg1, arg2);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).e;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText$a.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText$a) o1).c(arg1, arg2);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** removeTextChangedListener(Landroid/text/TextWatcher;)V */
    public static void removeTextChangedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.AbstractCollection) o0).remove(arg1);
                case 4:
                    ((api.android.widget.TextView) self).$parent$removeTextChangedListener(arg1);
                    return;
            }
        }
    }

    /** setTextQuietly(Ljava/lang/CharSequence;)V */
    public static void setTextQuietly(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).i;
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
                    ((api.android.widget.TextView) self).setText(arg1);
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.android.text.TextWatcher.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) self).addTextChangedListener(o0);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }
}
