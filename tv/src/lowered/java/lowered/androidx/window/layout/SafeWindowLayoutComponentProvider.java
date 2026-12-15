package lowered.androidx.window.layout;

/** SafeWindowLayoutComponentProvider.kt (androidx.window.layout.SafeWindowLayoutComponentProvider) */
public final class SafeWindowLayoutComponentProvider {
    /** Landroidx/window/layout/SafeWindowLayoutComponentProvider; */
    public static Object INSTANCE;
    /** Lm6/g; */
    public static Object windowLayoutComponent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.$allocate();
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) o0).$init();
        api.androidx.window.layout.SafeWindowLayoutComponentProvider.INSTANCE = o0;
        o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2.INSTANCE;
        o0 = api.m6.h.a(o0);
        api.androidx.window.layout.SafeWindowLayoutComponentProvider.windowLayoutComponent = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$canUseWindowLayoutComponent(Landroidx/window/layout/SafeWindowLayoutComponentProvider;Ljava/lang/ClassLoader;)Z */
    public static int access$canUseWindowLayoutComponent(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) arg1).canUseWindowLayoutComponent(arg2);
        return iA0;
    }

    /** access$doesReturn(Landroidx/window/layout/SafeWindowLayoutComponentProvider;Ljava/lang/reflect/Method;Ljava/lang/Class;)Z */
    public static int access$doesReturn(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) arg1).doesReturn(arg2, arg3);
        return iA0;
    }

    /** access$doesReturn(Landroidx/window/layout/SafeWindowLayoutComponentProvider;Ljava/lang/reflect/Method;Lkotlin/reflect/KClass;)Z */
    public static int access$doesReturn$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) arg1).doesReturn2(arg2, arg3);
        return iA0;
    }

    /** access$foldingFeatureClass(Landroidx/window/layout/SafeWindowLayoutComponentProvider;Ljava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object access$foldingFeatureClass(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) arg1).foldingFeatureClass(arg2);
        return arg1;
    }

    /** access$isPublic(Landroidx/window/layout/SafeWindowLayoutComponentProvider;Ljava/lang/reflect/Method;)Z */
    public static int access$isPublic(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) arg1).isPublic(arg2);
        return iA0;
    }

    /** access$windowExtensionsClass(Landroidx/window/layout/SafeWindowLayoutComponentProvider;Ljava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object access$windowExtensionsClass(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) arg1).windowExtensionsClass(arg2);
        return arg1;
    }

    /** access$windowExtensionsProviderClass(Landroidx/window/layout/SafeWindowLayoutComponentProvider;Ljava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object access$windowExtensionsProviderClass(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) arg1).windowExtensionsProviderClass(arg2);
        return arg1;
    }

    /** access$windowLayoutComponentClass(Landroidx/window/layout/SafeWindowLayoutComponentProvider;Ljava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object access$windowLayoutComponentClass(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) arg1).windowLayoutComponentClass(arg2);
        return arg1;
    }

    /** canUseWindowLayoutComponent(Ljava/lang/ClassLoader;)Z */
    public static int canUseWindowLayoutComponent(Object self, Object classLoader) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).isWindowLayoutProviderValid(classLoader);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).isWindowExtensionsValid(classLoader);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).isWindowLayoutComponentValid(classLoader);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).isFoldingFeatureValid(classLoader);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    classLoader = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** doesReturn(Ljava/lang/reflect/Method;Ljava/lang/Class;)Z */
    public static int doesReturn(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.java.lang.reflect.Method) arg1).getReturnType();
        iA1 = ((api.java.lang.Object) arg1).$equals(arg2);
        return iA1;
    }

    /** doesReturn(Ljava/lang/reflect/Method;Lkotlin/reflect/KClass;)Z */
    public static int doesReturn2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = api.A6.JvmClassMapping.b(arg2);
        iA1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).doesReturn(arg1, arg2);
        return iA1;
    }

    /** foldingFeatureClass(Ljava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object foldingFeatureClass(Object self, Object classLoader) throws Throwable {
        Object o0 = null;
        o0 = "androidx.window.extensions.layout.FoldingFeature";
        classLoader = ((api.java.lang.ClassLoader) classLoader).loadClass(o0);
        return classLoader;
    }

    /** isFoldingFeatureValid(Ljava/lang/ClassLoader;)Z */
    public static int isFoldingFeatureValid(Object self, Object classLoader) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1.$allocate();
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1) o0).$init(classLoader);
        iA1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).validate(o0);
        return iA1;
    }

    /** isPublic(Ljava/lang/reflect/Method;)Z */
    public static int isPublic(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.lang.reflect.Method) arg1).getModifiers();
        iA1 = api.java.lang.reflect.Modifier.isPublic(iA1);
        return iA1;
    }

    /** isWindowExtensionsValid(Ljava/lang/ClassLoader;)Z */
    public static int isWindowExtensionsValid(Object self, Object classLoader) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1.$allocate();
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1) o0).$init(classLoader);
        iA1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).validate(o0);
        return iA1;
    }

    /** isWindowLayoutComponentValid(Ljava/lang/ClassLoader;)Z */
    public static int isWindowLayoutComponentValid(Object self, Object classLoader) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1.$allocate();
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1) o0).$init(classLoader);
        iA1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).validate(o0);
        return iA1;
    }

    /** isWindowLayoutProviderValid(Ljava/lang/ClassLoader;)Z */
    public static int isWindowLayoutProviderValid(Object self, Object classLoader) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1.$allocate();
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1) o0).$init(classLoader);
        iA1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) self).validate(o0);
        return iA1;
    }

    /** validate(LB6/a;)Z */
    public static int validate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.B6.Functions$a) arg1).invoke();
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return i0;
            }
        }
    }

    /** windowExtensionsClass(Ljava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object windowExtensionsClass(Object self, Object classLoader) throws Throwable {
        Object o0 = null;
        o0 = "androidx.window.extensions.WindowExtensions";
        classLoader = ((api.java.lang.ClassLoader) classLoader).loadClass(o0);
        return classLoader;
    }

    /** windowExtensionsProviderClass(Ljava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object windowExtensionsProviderClass(Object self, Object classLoader) throws Throwable {
        Object o0 = null;
        o0 = "androidx.window.extensions.WindowExtensionsProvider";
        classLoader = ((api.java.lang.ClassLoader) classLoader).loadClass(o0);
        return classLoader;
    }

    /** windowLayoutComponentClass(Ljava/lang/ClassLoader;)Ljava/lang/Class; */
    public static Object windowLayoutComponentClass(Object self, Object classLoader) throws Throwable {
        Object o0 = null;
        o0 = "androidx.window.extensions.layout.WindowLayoutComponent";
        classLoader = ((api.java.lang.ClassLoader) classLoader).loadClass(o0);
        return classLoader;
    }

    /** getWindowLayoutComponent()Landroidx/window/extensions/layout/WindowLayoutComponent; */
    public static Object getWindowLayoutComponent(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.windowLayoutComponent;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.window.extensions.layout.WindowLayoutComponent.class);
        return o0;
    }
}
