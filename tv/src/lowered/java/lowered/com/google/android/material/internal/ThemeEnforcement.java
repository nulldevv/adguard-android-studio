package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.ThemeEnforcement */
public final class ThemeEnforcement {
    /** [I */
    public static int[] APPCOMPAT_CHECK_ATTRS;
    public static final String APPCOMPAT_THEME_NAME = "Theme.AppCompat";
    /** [I */
    public static int[] MATERIAL_CHECK_ATTRS;
    public static final String MATERIAL_THEME_NAME = "Theme.MaterialComponents";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.colorPrimary;
        o0 = new int[] {i0};
        api.com.google.android.material.internal.ThemeEnforcement.APPCOMPAT_CHECK_ATTRS = o0;
        i0 = api.com.google.android.material.R$attr.colorPrimaryVariant;
        o0 = new int[] {i0};
        api.com.google.android.material.internal.ThemeEnforcement.MATERIAL_CHECK_ATTRS = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** checkAppCompatTheme(Landroid/content/Context;)V */
    public static void checkAppCompatTheme(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.ThemeEnforcement.APPCOMPAT_CHECK_ATTRS;
        o1 = "Theme.AppCompat";
        api.com.google.android.material.internal.ThemeEnforcement.checkTheme(arg1, o0, o1);
        return;
    }

    /** checkCompatibleTheme(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void checkCompatibleTheme(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.R$styleable.ThemeEnforcement;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
                    arg3 = api.com.google.android.material.R$styleable.ThemeEnforcement_enforceMaterialTheme;
                    arg4 = 0;
                    oA3 = null;
                    arg3 = ((api.android.content.res.TypedArray) arg2).getBoolean(arg3, arg4);
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    if (arg3 == 0) { block = 5; continue; }
                case 1:
                    arg2 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) arg2).$init();
                    oA2 = ((api.android.content.Context) arg1).getTheme();
                    arg4 = api.com.google.android.material.R$attr.isMaterialTheme;
                    i0 = 1;
                    arg3 = ((api.android.content.res.Resources$Theme) oA2).resolveAttribute(arg4, arg2, i0);
                    if (arg3 == 0) { block = 4; continue; }
                case 2:
                    arg3 = ((api.android.util.TypedValue) arg2).type;
                    arg4 = 18;
                    if (arg3 != arg4) { block = 5; continue; }
                case 3:
                    iA1 = ((api.android.util.TypedValue) arg2).data;
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    api.com.google.android.material.internal.ThemeEnforcement.checkMaterialTheme(arg1);
                case 5:
                    api.com.google.android.material.internal.ThemeEnforcement.checkAppCompatTheme(arg1);
                    return;
            }
        }
    }

    /** checkMaterialTheme(Landroid/content/Context;)V */
    public static void checkMaterialTheme(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.internal.ThemeEnforcement.MATERIAL_CHECK_ATTRS;
        o1 = "Theme.MaterialComponents";
        api.com.google.android.material.internal.ThemeEnforcement.checkTheme(arg1, o0, o1);
        return;
    }

    /** checkTextAppearance(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V */
    public static void checkTextAppearance(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.R$styleable.ThemeEnforcement;
                    o0 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg4, arg5);
                    i1 = api.com.google.android.material.R$styleable.ThemeEnforcement_enforceTextAppearance;
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.android.content.res.TypedArray) o0).getBoolean(i1, i2);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    return;
                case 2:
                    if (arg6 == null) { block = 6; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(arg6);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = api.com.google.android.material.internal.ThemeEnforcement.isCustomTextAppearanceValid(arg1, arg2, arg3, arg4, arg5, arg6);
                    block = 9; continue;
                case 6:
                    iA0 = api.com.google.android.material.R$styleable.ThemeEnforcement_android_textAppearance;
                    iA1 = -1;
                    iA0 = ((api.android.content.res.TypedArray) o0).getResourceId(iA0, iA1);
                    if (iA0 == iA1) { block = 8; continue; }
                case 7:
                    i2 = 1;
                case 8:
                    iA0 = i2;
                case 9:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** checkTheme(Landroid/content/Context;[ILjava/lang/String;)V */
    public static void checkTheme(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.com.google.android.material.internal.ThemeEnforcement.isTheme(arg1, arg2);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "The style on this component requires your app theme to be ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = " (or a descendant).";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isAppCompatTheme(Landroid/content/Context;)Z */
    public static int isAppCompatTheme(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.google.android.material.internal.ThemeEnforcement.APPCOMPAT_CHECK_ATTRS;
        iA0 = api.com.google.android.material.internal.ThemeEnforcement.isTheme(arg1, o0);
        return iA0;
    }

    /** isCustomTextAppearanceValid(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Z */
    public static int isCustomTextAppearanceValid(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, arg3, arg4, arg5);
                    iA1 = java.lang.reflect.Array.getLength(arg6);
                    iA2 = 0;
                    arg3 = null;
                    arg4 = iA2;
                case 1:
                    if (arg4 >= iA1) { block = 5; continue; }
                case 2:
                    arg5 = ((int[]) arg6)[arg4];
                    i0 = -1;
                    arg5 = ((api.android.content.res.TypedArray) arg1).getResourceId(arg5, i0);
                    if (arg5 != i0) { block = 4; continue; }
                case 3:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return iA2;
                case 4:
                    arg4 = arg4 + 1;
                    block = 1; continue;
                case 5:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** isMaterial3Theme(Landroid/content/Context;)Z */
    public static int isMaterial3Theme(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = api.com.google.android.material.R$attr.isMaterial3Theme;
        i1 = 0;
        o1 = null;
        iA0 = api.com.google.android.material.resources.MaterialAttributes.resolveBoolean(arg1, i0, i1);
        return iA0;
    }

    /** isMaterialTheme(Landroid/content/Context;)Z */
    public static int isMaterialTheme(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.com.google.android.material.internal.ThemeEnforcement.MATERIAL_CHECK_ATTRS;
        iA0 = api.com.google.android.material.internal.ThemeEnforcement.isTheme(arg1, o0);
        return iA0;
    }

    /** isTheme(Landroid/content/Context;[I)Z */
    public static int isTheme(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    i2 = ((api.android.content.res.TypedArray) arg1).hasValue(i1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** obtainStyledAttributes(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray; */
    public static Object obtainStyledAttributes(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        api.com.google.android.material.internal.ThemeEnforcement.checkCompatibleTheme(arg1, arg2, arg4, arg5);
        api.com.google.android.material.internal.ThemeEnforcement.checkTextAppearance(arg1, arg2, arg3, arg4, arg5, arg6);
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** obtainTintedStyledAttributes(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroidx/appcompat/widget/TintTypedArray; */
    public static Object obtainTintedStyledAttributes(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        api.com.google.android.material.internal.ThemeEnforcement.checkCompatibleTheme(arg1, arg2, arg4, arg5);
        api.com.google.android.material.internal.ThemeEnforcement.checkTextAppearance(arg1, arg2, arg3, arg4, arg5, arg6);
        arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }
}
