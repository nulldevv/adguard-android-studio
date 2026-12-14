package lowered.androidx.appcompat.view;

/** androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener */
public final class SupportMenuInflater$InflatedOnMenuItemClickListener {
    /** [Ljava/lang/Class; */
    public static Object[] PARAM_TYPES;
    /** Ljava/lang/reflect/Method; */
    public Object mMethod;
    /** Ljava/lang/Object; */
    public Object mRealOwner;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.view.MenuItem.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
        api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener.PARAM_TYPES = o0;
        return;
    }

    /** <init>(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener) self).mRealOwner = arg1;
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                case 1:
                    try {
                        o0 = api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener.PARAM_TYPES;
                        o0 = ((api.java.lang.Class) arg1).getMethod(arg2, o0);
                        ((api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener) self).mMethod = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = api.android.view.InflateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Couldn\'t resolve menu item onClick handler ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = " in class ";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.android.view.InflateException) o1).$init(arg1);
                    ((api.java.lang.Throwable) o1).initCause(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** onMenuItemClick(Landroid/view/MenuItem;)Z */
    public static int onMenuItemClick(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener) self).mMethod;
                        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
                        o1 = api.java.lang.Boolean.TYPE;
                        if (o0 != o1) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener) self).mMethod;
                        o1 = ((api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener) self).mRealOwner;
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                        return iA1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener) self).mMethod;
                        o1 = ((api.androidx.appcompat.view.SupportMenuInflater$InflatedOnMenuItemClickListener) self).mRealOwner;
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
