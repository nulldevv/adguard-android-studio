package lowered.L3;

/** SnackBehaviorManager.kt (L3.t) */
public final class SnackBehaviorManager {
    /** Ljava/util/ArrayList; */
    public Object snackRefs;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.L3.SnackBehaviorManager) self).snackRefs = o0;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L3.SnackBehaviorManager) self).snackRefs;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                case 3:
                    try {
                        o1 = ((api.java.lang.ref.Reference) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.com.google.android.material.snackbar.Snackbar.class);
                        if (o1 == null) { block = 1; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 4:
                    try {
                        ((api.com.google.android.material.snackbar.Snackbar) o1).dismiss();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 5:
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** b(Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void b(Object self, Object snackbar) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "snackbar";
        api.kotlin.jvm.internal.Intrinsics.f(snackbar, o0);
        o0 = ((api.L3.SnackBehaviorManager) self).snackRefs;
        o1 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o1).$init(snackbar);
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }
}
