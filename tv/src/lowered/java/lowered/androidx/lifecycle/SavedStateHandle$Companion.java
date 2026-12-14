package lowered.androidx.lifecycle;

/** androidx.lifecycle.SavedStateHandle$Companion */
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
    public static Object createHandle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 8; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.lifecycle.SavedStateHandle.$allocate();
                    ((api.androidx.lifecycle.SavedStateHandle) arg1).$init();
                    block = 7; continue;
                case 3:
                    arg1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) arg1).$init();
                    o0 = ((api.android.os.BaseBundle) arg2).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = "key";
                    api.kotlin.jvm.internal.p.e(o1, o2);
                    o2 = ((api.android.os.BaseBundle) arg2).get(o1);
                    ((api.java.util.Map) arg1).put(o1, o2);
                    block = 4; continue;
                case 6:
                    arg2 = api.androidx.lifecycle.SavedStateHandle.$allocate();
                    ((api.androidx.lifecycle.SavedStateHandle) arg2).$init(arg1);
                    arg1 = arg2;
                case 7:
                    return arg1;
                case 8:
                    arg2 = "keys";
                    arg2 = ((api.android.os.Bundle) arg1).getParcelableArrayList(arg2);
                    o0 = "values";
                    arg1 = ((api.android.os.Bundle) arg1).getParcelableArrayList(o0);
                    if (arg2 == null) { block = 15; continue; }
                case 9:
                    if (arg1 == null) { block = 15; continue; }
                case 10:
                    i0 = ((api.java.util.ArrayList) arg2).size();
                    i1 = ((api.java.util.ArrayList) arg1).size();
                    if (i0 != i1) { block = 15; continue; }
                case 11:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    i1 = ((api.java.util.ArrayList) arg2).size();
                    i2 = 0;
                    o2 = null;
                case 12:
                    if (i2 >= i1) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.ArrayList) arg2).get(i2);
                    o4 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.p.d(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.util.ArrayList) arg1).get(i2);
                    ((api.java.util.Map) o0).put(o3, o4);
                    i2 = i2 + 1;
                    block = 12; continue;
                case 14:
                    arg1 = api.androidx.lifecycle.SavedStateHandle.$allocate();
                    ((api.androidx.lifecycle.SavedStateHandle) arg1).$init(o0);
                    return arg1;
                case 15:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Invalid bundle passed as restored state";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** validateValue(Ljava/lang/Object;)Z */
    public static int validateValue(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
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
                    api.kotlin.jvm.internal.p.c(o5);
                    i5 = ((api.java.lang.Class) o5).isInstance(arg1);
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
