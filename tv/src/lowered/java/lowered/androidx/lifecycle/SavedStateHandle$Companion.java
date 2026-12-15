package lowered.androidx.lifecycle;

/** SavedStateHandle.kt (androidx.lifecycle.SavedStateHandle$Companion) */
public final class SavedStateHandle$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.SavedStateHandle$Companion) self).$init();
        return;
    }

    /** createHandle(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandle; */
    public static Object createHandle(Object self, Object restoredState, Object defaultState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (restoredState != null) { block = 8; continue; }
                case 1:
                    if (defaultState != null) { block = 3; continue; }
                case 2:
                    restoredState = api.androidx.lifecycle.SavedStateHandle.$allocate();
                    ((api.androidx.lifecycle.SavedStateHandle) restoredState).$init();
                    block = 7; continue;
                case 3:
                    restoredState = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) restoredState).$init();
                    o0 = ((api.android.os.BaseBundle) defaultState).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = "key";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o2 = ((api.android.os.BaseBundle) defaultState).get(o1);
                    ((api.java.util.Map) restoredState).put(o1, o2);
                    block = 4; continue;
                case 6:
                    defaultState = api.androidx.lifecycle.SavedStateHandle.$allocate();
                    ((api.androidx.lifecycle.SavedStateHandle) defaultState).$init(restoredState);
                    restoredState = defaultState;
                case 7:
                    return restoredState;
                case 8:
                    defaultState = "keys";
                    defaultState = ((api.android.os.Bundle) restoredState).getParcelableArrayList(defaultState);
                    o0 = "values";
                    restoredState = ((api.android.os.Bundle) restoredState).getParcelableArrayList(o0);
                    if (defaultState == null) { block = 15; continue; }
                case 9:
                    if (restoredState == null) { block = 15; continue; }
                case 10:
                    i0 = ((api.java.util.ArrayList) defaultState).size();
                    i1 = ((api.java.util.ArrayList) restoredState).size();
                    if (i0 != i1) { block = 15; continue; }
                case 11:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    i1 = ((api.java.util.ArrayList) defaultState).size();
                    i2 = 0;
                    o2 = null;
                case 12:
                    if (i2 >= i1) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.ArrayList) defaultState).get(i2);
                    o4 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.Intrinsics.d(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.util.ArrayList) restoredState).get(i2);
                    ((api.java.util.Map) o0).put(o3, o4);
                    i2 = i2 + 1;
                    block = 12; continue;
                case 14:
                    restoredState = api.androidx.lifecycle.SavedStateHandle.$allocate();
                    ((api.androidx.lifecycle.SavedStateHandle) restoredState).$init(o0);
                    return restoredState;
                case 15:
                    restoredState = api.java.lang.IllegalStateException.$allocate();
                    defaultState = "Invalid bundle passed as restored state";
                    defaultState = ((api.java.lang.Object) defaultState).$toString();
                    ((api.java.lang.IllegalStateException) restoredState).$init(defaultState);
                    throw (Throwable) restoredState;
            }
        }
    }

    /** validateValue(Ljava/lang/Object;)Z */
    public static int validateValue(Object self, Object value) throws Throwable {
        Object o1 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (value != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = api.androidx.lifecycle.SavedStateHandle.access$getACCEPTABLE_CLASSES$cp();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 3:
                    if (i4 >= i2) { block = 7; continue; }
                case 4:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.Intrinsics.c(o5);
                    i5 = ((api.java.lang.Class) o5).isInstance(value);
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 7:
                    return i3;
            }
        }
    }
}
