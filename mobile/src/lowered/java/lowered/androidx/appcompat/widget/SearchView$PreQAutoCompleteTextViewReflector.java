package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector */
public final class SearchView$PreQAutoCompleteTextViewReflector {
    /** Ljava/lang/reflect/Method; */
    public Object mDoAfterTextChanged;
    /** Ljava/lang/reflect/Method; */
    public Object mDoBeforeTextChanged;
    /** Ljava/lang/reflect/Method; */
    public Object mEnsureImeVisible;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.widget.AutoCompleteTextView.class;
                    ((api.java.lang.Object) self).$init();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mDoBeforeTextChanged = o1;
                    ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mDoAfterTextChanged = o1;
                    ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mEnsureImeVisible = o1;
                    api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector.preApi29Check();
                    i2 = 1;
                case 1:
                    try {
                        o3 = "doBeforeTextChanged";
                        o3 = ((api.java.lang.Class) o0).getDeclaredMethod(o3, o1);
                        ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mDoBeforeTextChanged = o3;
                        ((api.java.lang.reflect.AccessibleObject) o3).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o3 = "doAfterTextChanged";
                        o1 = ((api.java.lang.Class) o0).getDeclaredMethod(o3, o1);
                        ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mDoAfterTextChanged = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = "ensureImeVisible";
                        o3 = api.java.lang.Boolean.TYPE;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o3);
                        ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mEnsureImeVisible = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    return;
            }
        }
    }

    /** preApi29Check()V */
    public static void preApi29Check() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.UnsupportedClassVersionError.$allocate();
                    o1 = "This function can only be used for API Level < 29.";
                    ((api.java.lang.UnsupportedClassVersionError) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** doAfterTextChanged(Landroid/widget/AutoCompleteTextView;)V */
    public static void doAfterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector.preApi29Check();
                    o0 = ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mDoAfterTextChanged;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    try {
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }

    /** doBeforeTextChanged(Landroid/widget/AutoCompleteTextView;)V */
    public static void doBeforeTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector.preApi29Check();
                    o0 = ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mDoBeforeTextChanged;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    try {
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }

    /** ensureImeVisible(Landroid/widget/AutoCompleteTextView;)V */
    public static void ensureImeVisible(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector.preApi29Check();
                    o0 = ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) self).mEnsureImeVisible;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    try {
                        o1 = api.java.lang.Boolean.TRUE;
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }
}
