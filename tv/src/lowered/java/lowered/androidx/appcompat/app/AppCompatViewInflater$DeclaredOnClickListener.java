package lowered.androidx.appcompat.app;

/** AppCompatViewInflater.java (androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) */
public final class AppCompatViewInflater$DeclaredOnClickListener {
    /** Landroid/view/View; */
    public Object mHostView;
    public String mMethodName;
    /** Landroid/content/Context; */
    public Object mResolvedContext;
    /** Ljava/lang/reflect/Method; */
    public Object mResolvedMethod;

    /** <init>(Landroid/view/View;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mHostView = arg1;
        ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mMethodName = arg2;
        return;
    }

    /** resolveMethod(Landroid/content/Context;)V */
    public static void resolveMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    try {
                        i0 = ((api.android.content.Context) arg1).isRestricted();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.java.lang.Object) arg1).$getClass();
                        o1 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mMethodName;
                        o2 = api.android.view.View.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        if (o0 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mResolvedMethod = o0;
                        ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mResolvedContext = arg1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return;
                case 5:
                    i0 = (arg1 instanceof api.android.content.ContextWrapper ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ContextWrapper.class);
                    arg1 = ((api.android.content.ContextWrapper) arg1).getBaseContext();
                    block = 0; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    block = 0; continue;
                case 8:
                    arg1 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mHostView;
                    iA1 = ((api.android.view.View) arg1).getId();
                    i0 = -1;
                    if (iA1 != i0) { block = 10; continue; }
                case 9:
                    arg1 = "";
                    block = 11; continue;
                case 10:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = " with id \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mHostView;
                    o1 = ((api.android.view.View) o1).getContext();
                    o1 = ((api.android.content.Context) o1).getResources();
                    arg1 = ((api.android.content.res.Resources) o1).getResourceEntryName(iA1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 11:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not find method ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mMethodName;
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "(View) in a parent or ancestor Context for android:onClick attribute defined on view ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mHostView;
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onClick(Landroid/view/View;)V */
    public static void onClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mResolvedMethod;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mHostView;
                    o0 = ((api.android.view.View) o0).getContext();
                    ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).resolveMethod(o0);
                case 2:
                    try {
                        o0 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mResolvedMethod;
                        o1 = ((api.androidx.appcompat.app.AppCompatViewInflater$DeclaredOnClickListener) self).mResolvedContext;
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Could not execute method for android:onClick";
                    ((api.java.lang.IllegalStateException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Could not execute non-public method for android:onClick";
                    ((api.java.lang.IllegalStateException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
