package lowered.androidx.navigation;

/** NavControllerViewModel.kt (androidx.navigation.NavControllerViewModel) */
public final class NavControllerViewModel {
    /** Landroidx/navigation/NavControllerViewModel$Companion; */
    public static Object Companion;
    /** Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object FACTORY;
    /** Ljava/util/Map; */
    public Object viewModelStores;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavControllerViewModel$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavControllerViewModel$Companion) o0).$init(o1);
        api.androidx.navigation.NavControllerViewModel.Companion = o0;
        o0 = api.androidx.navigation.NavControllerViewModel$Companion$FACTORY$1.$allocate();
        ((api.androidx.navigation.NavControllerViewModel$Companion$FACTORY$1) o0).$init();
        api.androidx.navigation.NavControllerViewModel.FACTORY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.lifecycle.ViewModel) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.navigation.NavControllerViewModel) self).viewModelStores = o0;
        return;
    }

    /** access$getFACTORY$cp()Landroidx/lifecycle/ViewModelProvider$Factory; */
    public static Object access$getFACTORY$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavControllerViewModel.FACTORY;
        return o0;
    }

    /** getInstance(Landroidx/lifecycle/ViewModelStore;)Landroidx/navigation/NavControllerViewModel; */
    public static Object getInstance(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavControllerViewModel.Companion;
        arg1 = ((api.androidx.navigation.NavControllerViewModel$Companion) o0).getInstance(arg1);
        return arg1;
    }

    /** clear(Ljava/lang/String;)V */
    public static void clear(Object self, Object backStackEntryId) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntryId";
                    api.kotlin.jvm.internal.Intrinsics.g(backStackEntryId, o0);
                    o0 = ((api.androidx.navigation.NavControllerViewModel) self).viewModelStores;
                    backStackEntryId = ((api.java.util.Map) o0).remove(backStackEntryId);
                    backStackEntryId = bridge.Runtime.cast(backStackEntryId, api.androidx.lifecycle.ViewModelStore.class);
                    if (backStackEntryId == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.ViewModelStore) backStackEntryId).clear();
                case 2:
                    return;
            }
        }
    }

    /** getViewModelStore(Ljava/lang/String;)Landroidx/lifecycle/ViewModelStore; */
    public static Object getViewModelStore(Object self, Object backStackEntryId) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "backStackEntryId";
                    api.kotlin.jvm.internal.Intrinsics.g(backStackEntryId, o0);
                    o0 = ((api.androidx.navigation.NavControllerViewModel) self).viewModelStores;
                    o0 = ((api.java.util.Map) o0).get(backStackEntryId);
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.ViewModelStore.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.ViewModelStore.$allocate();
                    ((api.androidx.lifecycle.ViewModelStore) o0).$init();
                    o1 = ((api.androidx.navigation.NavControllerViewModel) self).viewModelStores;
                    ((api.java.util.Map) o1).put(backStackEntryId, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavControllerViewModel) self).viewModelStores;
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.ViewModelStore.class);
                    ((api.androidx.lifecycle.ViewModelStore) o1).clear();
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.navigation.NavControllerViewModel) self).viewModelStores;
                    ((api.java.util.Map) o0).clear();
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "NavControllerViewModel{";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    i1 = api.java.lang.System.identityHashCode(self);
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "} ViewModelStores (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavControllerViewModel) self).viewModelStores;
                    o1 = ((api.java.util.Map) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 4:
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }
}
