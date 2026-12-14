package lowered.androidx.lifecycle;

/** androidx.lifecycle.ViewModelStore */
public final class ViewModelStore {
    /** Ljava/util/Map; */
    public Object map;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.lifecycle.ViewModelStore) self).map = o0;
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.ViewModelStore) self).map;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.ViewModel.class);
                    ((api.androidx.lifecycle.ViewModel) o1).clear();
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.lifecycle.ViewModelStore) self).map;
                    ((api.java.util.Map) o0).clear();
                    return;
            }
        }
    }

    /** get(Ljava/lang/String;)Landroidx/lifecycle/ViewModel; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.androidx.lifecycle.ViewModelStore) self).map;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ViewModel.class);
        return arg1;
    }

    /** keys()Ljava/util/Set; */
    public static Object keys(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.HashSet.$allocate();
        o1 = ((api.androidx.lifecycle.ViewModelStore) self).map;
        o1 = ((api.java.util.Map) o1).keySet();
        ((api.java.util.HashSet) o0).$init(o1);
        return o0;
    }

    /** put(Ljava/lang/String;Landroidx/lifecycle/ViewModel;)V */
    public static void put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "viewModel";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.androidx.lifecycle.ViewModelStore) self).map;
                    arg1 = ((api.java.util.Map) o0).put(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ViewModel.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.ViewModel) arg1).onCleared();
                case 2:
                    return;
            }
        }
    }
}
