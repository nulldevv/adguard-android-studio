package lowered.androidx.appcompat.app;

/** AppCompatViewInflater.java (androidx.appcompat.app.AppCompatViewInflater) */
public final class AppCompatViewInflater {
    public static final String LOG_TAG = "AppCompatViewInflater";
    /** [I */
    public static int[] sAccessibilityHeading;
    /** [I */
    public static int[] sAccessibilityPaneTitle;
    /** [Ljava/lang/String; */
    public static String[] sClassPrefixList;
    /** Landroidx/collection/SimpleArrayMap; */
    public static Object sConstructorMap;
    /** [Ljava/lang/Class; */
    public static Object[] sConstructorSignature;
    /** [I */
    public static int[] sOnClickAttrs;
    /** [I */
    public static int[] sScreenReaderFocusable;
    /** [Ljava/lang/Object; */
    public Object[] mConstructorArgs;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.android.content.Context.class;
        o1 = api.android.util.AttributeSet.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o1};
        api.androidx.appcompat.app.AppCompatViewInflater.sConstructorSignature = o0;
        i0 = 0x101026f;
        o0 = new int[] {i0};
        api.androidx.appcompat.app.AppCompatViewInflater.sOnClickAttrs = o0;
        i0 = 0x1010580;
        o0 = new int[] {i0};
        api.androidx.appcompat.app.AppCompatViewInflater.sAccessibilityHeading = o0;
        i0 = 0x101057c;
        o0 = new int[] {i0};
        api.androidx.appcompat.app.AppCompatViewInflater.sAccessibilityPaneTitle = o0;
        i0 = 0x1010574;
        o0 = new int[] {i0};
        api.androidx.appcompat.app.AppCompatViewInflater.sScreenReaderFocusable = o0;
        o0 = "android.view.";
        o1 = "android.webkit.";
        o2 = "android.widget.";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        api.androidx.appcompat.app.AppCompatViewInflater.sClassPrefixList = o0;
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        api.androidx.appcompat.app.AppCompatViewInflater.sConstructorMap = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 2;
        o0 = new api.java.lang.Object[i0];
        ((api.androidx.appcompat.app.AppCompatViewInflater) self).mConstructorArgs = o0;
        return;
    }

    /** backportAccessibilityAttributes(Landroid/content/Context;Landroid/view/View;Landroid/util/AttributeSet;)V */
    public static void backportAccessibilityAttributes(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.appcompat.app.AppCompatViewInflater.sAccessibilityHeading;
                    o0 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg3, o0);
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.android.content.res.TypedArray) o0).hasValue(i1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i1);
                    api.androidx.core.view.ViewCompat.setAccessibilityHeading(arg2, i2);
                case 4:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = api.androidx.appcompat.app.AppCompatViewInflater.sAccessibilityPaneTitle;
                    o0 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg3, o0);
                    i2 = ((api.android.content.res.TypedArray) o0).hasValue(i1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.android.content.res.TypedArray) o0).getString(i1);
                    api.androidx.core.view.ViewCompat.setAccessibilityPaneTitle(arg2, o2);
                case 6:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = api.androidx.appcompat.app.AppCompatViewInflater.sScreenReaderFocusable;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg3, o0);
                    iA3 = ((api.android.content.res.TypedArray) arg1).hasValue(i1);
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    iA3 = ((api.android.content.res.TypedArray) arg1).getBoolean(i1, i1);
                    api.androidx.core.view.ViewCompat.setScreenReaderFocusable(arg2, iA3);
                case 8:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** checkOnClickListener(Landroid/view/View;Landroid/util/AttributeSet;)V */
    public static void checkOnClickListener(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getContext();
                    i1 = (o0 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i1 = ((api.android.view.View) arg1).hasOnClickListeners();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o1 = api.androidx.appcompat.app.AppCompatViewInflater.sOnClickAttrs;
                    arg2 = ((api.android.content.Context) o0).obtainStyledAttributes(arg2, o1);
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.android.content.res.TypedArray) arg2).getString(i0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener.$allocate();
                    ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) o1).$init(arg1, o0);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                case 5:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                case 6:
                    return;
            }
        }
    }

    /** createViewByPrefix(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/view/View; */
    public static Object createViewByPrefix(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AppCompatViewInflater.sConstructorMap;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Constructor.class);
                    if (o1 != null) { block = 5; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(arg3);
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        arg3 = ((api.java.lang.StringBuilder) o1).$toString();
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        arg3 = arg2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getClassLoader();
                        i1 = 0;
                        o1 = null;
                        arg1 = api.java.lang.Class.forName(arg3, i1, arg1);
                        arg3 = api.android.view.View.class;
                        arg1 = ((api.java.lang.Class) arg1).asSubclass(arg3);
                        arg3 = api.androidx.appcompat.app.AppCompatViewInflater.sConstructorSignature;
                        o1 = ((api.java.lang.Class) arg1).getConstructor(arg3);
                        ((api.androidx.collection.SimpleArrayMap) o0).put(arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        iA1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(iA1);
                        arg1 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).mConstructorArgs;
                        arg1 = ((api.java.lang.reflect.Constructor) o1).newInstance(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** createViewFromTag(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object createViewFromTag(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = "class";
                    arg2 = ((api.android.util.AttributeSet) arg3).getAttributeValue(o1, arg2);
                case 2:
                    i0 = 1;
                    i2 = 0;
                    o2 = null;
                case 3:
                    try {
                        o3 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).mConstructorArgs;
                        ((Object[]) o3)[i2] = arg1;
                        ((Object[]) o3)[i0] = arg3;
                        iA3 = 46;
                        iA3 = ((api.java.lang.String) arg2).indexOf(iA3);
                        i3 = -1;
                        if (i3 != iA3) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 4:
                    try {
                        iA3 = i2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    try {
                        o3 = api.androidx.appcompat.app.AppCompatViewInflater.sClassPrefixList;
                        i4 = java.lang.reflect.Array.getLength(o3);
                        if (iA3 >= i4) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 6:
                    try {
                        o3 = ((Object[]) o3)[iA3];
                        o3 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createViewByPrefix(arg1, arg2, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).mConstructorArgs;
                    ((Object[]) arg1)[i2] = o1;
                    ((Object[]) arg1)[i0] = o1;
                    return o3;
                case 9:
                    iA3 = iA3 + 1;
                    block = 5; continue;
                case 10:
                    arg1 = caughtError;
                    block = 14; continue;
                case 11:
                    arg1 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).mConstructorArgs;
                    ((Object[]) arg1)[i2] = o1;
                    ((Object[]) arg1)[i0] = o1;
                    return o1;
                case 12:
                    try {
                        arg1 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createViewByPrefix(arg1, arg2, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    arg2 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).mConstructorArgs;
                    ((Object[]) arg2)[i2] = o1;
                    ((Object[]) arg2)[i0] = o1;
                    return arg1;
                case 14:
                    arg2 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).mConstructorArgs;
                    ((Object[]) arg2)[i2] = o1;
                    ((Object[]) arg2)[i0] = o1;
                    throw (Throwable) arg1;
                case 15:
                    arg1 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).mConstructorArgs;
                    ((Object[]) arg1)[i2] = o1;
                    ((Object[]) arg1)[i0] = o1;
                    return o1;
            }
        }
    }

    /** themifyContext(Landroid/content/Context;Landroid/util/AttributeSet;ZZ)Landroid/content/Context; */
    public static Object themifyContext(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.R$styleable.View;
                    i1 = 0;
                    o1 = null;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, i1, i1);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.androidx.appcompat.R$styleable.View_android_theme;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i1);
                    block = 3; continue;
                case 2:
                    arg3 = i1;
                case 3:
                    if (arg4 == 0) { block = 7; continue; }
                case 4:
                    if (arg3 != 0) { block = 7; continue; }
                case 5:
                    arg3 = api.androidx.appcompat.R$styleable.View_theme;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getResourceId(arg3, i1);
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    oA3 = "AppCompatViewInflater";
                    o0 = "app:theme is now deprecated. Please move to using android:theme instead.";
                    api.android.util.Log.i(oA3, o0);
                case 7:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    if (arg3 == 0) { block = 11; continue; }
                case 8:
                    iA1 = (arg1 instanceof api.androidx.appcompat.view.ContextThemeWrapper ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.appcompat.view.ContextThemeWrapper.class);
                    iA1 = ((api.androidx.appcompat.view.ContextThemeWrapper) arg2).getThemeResId();
                    if (iA1 == arg3) { block = 11; continue; }
                case 10:
                    arg2 = api.androidx.appcompat.view.ContextThemeWrapper.$allocate();
                    ((api.androidx.appcompat.view.ContextThemeWrapper) arg2).$init(arg1, arg3);
                    arg1 = arg2;
                case 11:
                    return arg1;
            }
        }
    }

    /** verifyNotNull(Landroid/view/View;Ljava/lang/String;)V */
    public static void verifyNotNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " asked to inflate view for <";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ">, but returned null";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createAutoCompleteTextView(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatAutoCompleteTextView; */
    public static Object createAutoCompleteTextView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatAutoCompleteTextView.$allocate();
        ((api.androidx.appcompat.widget.AppCompatAutoCompleteTextView) o0).$init(arg1, arg2);
        return o0;
    }

    /** createButton(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatButton; */
    public static Object createButton(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatButton.$allocate();
        ((api.androidx.appcompat.widget.AppCompatButton) o0).$init(arg1, arg2);
        return o0;
    }

    /** createCheckBox(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatCheckBox; */
    public static Object createCheckBox(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatCheckBox.$allocate();
        ((api.androidx.appcompat.widget.AppCompatCheckBox) o0).$init(arg1, arg2);
        return o0;
    }

    /** createCheckedTextView(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatCheckedTextView; */
    public static Object createCheckedTextView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatCheckedTextView.$allocate();
        ((api.androidx.appcompat.widget.AppCompatCheckedTextView) o0).$init(arg1, arg2);
        return o0;
    }

    /** createEditText(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatEditText; */
    public static Object createEditText(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatEditText.$allocate();
        ((api.androidx.appcompat.widget.AppCompatEditText) o0).$init(arg1, arg2);
        return o0;
    }

    /** createImageButton(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatImageButton; */
    public static Object createImageButton(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatImageButton.$allocate();
        ((api.androidx.appcompat.widget.AppCompatImageButton) o0).$init(arg1, arg2);
        return o0;
    }

    /** createImageView(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatImageView; */
    public static Object createImageView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatImageView.$allocate();
        ((api.androidx.appcompat.widget.AppCompatImageView) o0).$init(arg1, arg2);
        return o0;
    }

    /** createMultiAutoCompleteTextView(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatMultiAutoCompleteTextView; */
    public static Object createMultiAutoCompleteTextView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView.$allocate();
        ((api.androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView) o0).$init(arg1, arg2);
        return o0;
    }

    /** createRadioButton(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatRadioButton; */
    public static Object createRadioButton(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatRadioButton.$allocate();
        ((api.androidx.appcompat.widget.AppCompatRadioButton) o0).$init(arg1, arg2);
        return o0;
    }

    /** createRatingBar(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatRatingBar; */
    public static Object createRatingBar(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatRatingBar.$allocate();
        ((api.androidx.appcompat.widget.AppCompatRatingBar) o0).$init(arg1, arg2);
        return o0;
    }

    /** createSeekBar(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatSeekBar; */
    public static Object createSeekBar(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatSeekBar.$allocate();
        ((api.androidx.appcompat.widget.AppCompatSeekBar) o0).$init(arg1, arg2);
        return o0;
    }

    /** createSpinner(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatSpinner; */
    public static Object createSpinner(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatSpinner.$allocate();
        ((api.androidx.appcompat.widget.AppCompatSpinner) o0).$init(arg1, arg2);
        return o0;
    }

    /** createTextView(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatTextView; */
    public static Object createTextView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatTextView.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextView) o0).$init(arg1, arg2);
        return o0;
    }

    /** createToggleButton(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/appcompat/widget/AppCompatToggleButton; */
    public static Object createToggleButton(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.appcompat.widget.AppCompatToggleButton.$allocate();
        ((api.androidx.appcompat.widget.AppCompatToggleButton) o0).$init(arg1, arg2);
        return o0;
    }

    /** createView(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;)Landroid/view/View; */
    public static Object createView(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** createView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;ZZZZ)Landroid/view/View; */
    public static Object createView$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, int arg7, int arg8) throws Throwable {
        Object oA5 = null, oA6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == 0) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    block = 4; continue;
                case 3:
                    arg1 = arg3;
                case 4:
                    if (arg6 != 0) { block = 6; continue; }
                case 5:
                    if (arg7 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.androidx.appcompat.app.AppCompatViewInflater.themifyContext(arg1, arg4, arg6, arg7);
                case 7:
                    if (arg8 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.androidx.appcompat.widget.TintContextWrapper.wrap(arg1);
                case 9:
                    ((api.java.lang.String) arg2).$hashCode();
                    arg5 = ((api.java.lang.String) arg2).$hashCode();
                    arg6 = -1;
                    switch (arg5) {
                        case -1946472170: block = 50; continue;
                        case -1455429095: block = 47; continue;
                        case -1346021293: block = 44; continue;
                        case -938935918: block = 41; continue;
                        case -937446323: block = 38; continue;
                        case -658531749: block = 35; continue;
                        case -339785223: block = 32; continue;
                        case 776382189: block = 29; continue;
                        case 799298502: block = 26; continue;
                        case 1125864064: block = 23; continue;
                        case 1413872058: block = 20; continue;
                        case 1601505219: block = 17; continue;
                        case 1666676343: block = 14; continue;
                        case 2001146706: block = 11; continue;
                    }
                case 10:
                    block = 53; continue;
                case 11:
                    oA5 = "Button";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 13; continue; }
                case 12:
                    block = 53; continue;
                case 13:
                    arg6 = 13;
                    block = 53; continue;
                case 14:
                    oA5 = "EditText";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 16; continue; }
                case 15:
                    block = 53; continue;
                case 16:
                    arg6 = 12;
                    block = 53; continue;
                case 17:
                    oA5 = "CheckBox";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 19; continue; }
                case 18:
                    block = 53; continue;
                case 19:
                    arg6 = 11;
                    block = 53; continue;
                case 20:
                    oA5 = "AutoCompleteTextView";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 22; continue; }
                case 21:
                    block = 53; continue;
                case 22:
                    arg6 = 10;
                    block = 53; continue;
                case 23:
                    oA5 = "ImageView";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 25; continue; }
                case 24:
                    block = 53; continue;
                case 25:
                    arg6 = 9;
                    block = 53; continue;
                case 26:
                    oA5 = "ToggleButton";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 28; continue; }
                case 27:
                    block = 53; continue;
                case 28:
                    arg6 = 8;
                    block = 53; continue;
                case 29:
                    oA5 = "RadioButton";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 31; continue; }
                case 30:
                    block = 53; continue;
                case 31:
                    arg6 = 7;
                    block = 53; continue;
                case 32:
                    oA5 = "Spinner";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 34; continue; }
                case 33:
                    block = 53; continue;
                case 34:
                    arg6 = 6;
                    block = 53; continue;
                case 35:
                    oA5 = "SeekBar";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 37; continue; }
                case 36:
                    block = 53; continue;
                case 37:
                    arg6 = 5;
                    block = 53; continue;
                case 38:
                    oA5 = "ImageButton";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 40; continue; }
                case 39:
                    block = 53; continue;
                case 40:
                    arg6 = 4;
                    block = 53; continue;
                case 41:
                    oA5 = "TextView";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 43; continue; }
                case 42:
                    block = 53; continue;
                case 43:
                    arg6 = 3;
                    block = 53; continue;
                case 44:
                    oA5 = "MultiAutoCompleteTextView";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 46; continue; }
                case 45:
                    block = 53; continue;
                case 46:
                    arg6 = 2;
                    block = 53; continue;
                case 47:
                    oA5 = "CheckedTextView";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 49; continue; }
                case 48:
                    block = 53; continue;
                case 49:
                    arg6 = 1;
                    block = 53; continue;
                case 50:
                    oA5 = "RatingBar";
                    arg5 = ((api.java.lang.String) arg2).$equals(oA5);
                    if (arg5 != 0) { block = 52; continue; }
                case 51:
                    block = 53; continue;
                case 52:
                    arg6 = 0;
                    oA6 = null;
                case 53:
                    switch (arg6) {
                        case 0: block = 68; continue;
                        case 1: block = 67; continue;
                        case 2: block = 66; continue;
                        case 3: block = 65; continue;
                        case 4: block = 64; continue;
                        case 5: block = 63; continue;
                        case 6: block = 62; continue;
                        case 7: block = 61; continue;
                        case 8: block = 60; continue;
                        case 9: block = 59; continue;
                        case 10: block = 58; continue;
                        case 11: block = 57; continue;
                        case 12: block = 56; continue;
                        case 13: block = 55; continue;
                    }
                case 54:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createView(arg1, arg2, arg4);
                    block = 69; continue;
                case 55:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createButton(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 56:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createEditText(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 57:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createCheckBox(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 58:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createAutoCompleteTextView(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 59:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createImageView(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 60:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createToggleButton(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 61:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createRadioButton(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 62:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createSpinner(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 63:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createSeekBar(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 64:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createImageButton(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 65:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createTextView(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 66:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createMultiAutoCompleteTextView(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 67:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createCheckedTextView(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                    block = 69; continue;
                case 68:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createRatingBar(arg1, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).verifyNotNull(oA5, arg2);
                case 69:
                    if (oA5 != null) { block = 72; continue; }
                case 70:
                    if (arg3 == arg1) { block = 72; continue; }
                case 71:
                    oA5 = ((api.androidx.appcompat.app.AppCompatViewInflater) self).createViewFromTag(arg1, arg2, arg4);
                case 72:
                    if (oA5 == null) { block = 74; continue; }
                case 73:
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).checkOnClickListener(oA5, arg4);
                    ((api.androidx.appcompat.app.AppCompatViewInflater) self).backportAccessibilityAttributes(arg1, oA5, arg4);
                case 74:
                    return oA5;
            }
        }
    }
}
