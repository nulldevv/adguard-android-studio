package lowered.androidx.lifecycle;

/** SavedStateHandle.kt (androidx.lifecycle.SavedStateHandle) */
public final class SavedStateHandle {
    /** [Ljava/lang/Class; */
    public static Object[] ACCEPTABLE_CLASSES;
    /** Landroidx/lifecycle/SavedStateHandle$Companion; */
    public static Object Companion;
    public static final String KEYS = "keys";
    public static final String VALUES = "values";
    /** Ljava/util/Map; */
    public Object flows;
    /** Ljava/util/Map; */
    public Object liveDatas;
    /** Ljava/util/Map; */
    public Object regular;
    /** Landroidx/savedstate/SavedStateRegistry$SavedStateProvider; */
    public Object savedStateProvider;
    /** Ljava/util/Map; */
    public Object savedStateProviders;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null;
        int i1 = 0;
        o0 = api.androidx.lifecycle.SavedStateHandle$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.lifecycle.SavedStateHandle$Companion) o0).$init(o1);
        api.androidx.lifecycle.SavedStateHandle.Companion = o0;
        o2 = api.java.lang.Boolean.TYPE;
        o4 = api.java.lang.Double.TYPE;
        o6 = api.java.lang.Integer.TYPE;
        o8 = api.java.lang.Long.TYPE;
        o14 = api.java.lang.Byte.TYPE;
        o16 = api.java.lang.Character.TYPE;
        o21 = api.java.lang.Float.TYPE;
        o26 = api.java.lang.Short.TYPE;
        o3 = boolean[].class;
        o5 = double[].class;
        o7 = int[].class;
        o9 = long[].class;
        o10 = api.java.lang.String.class;
        o11 = api.java.lang.String[].class;
        o12 = api.android.os.Binder.class;
        o13 = api.android.os.Bundle.class;
        o15 = byte[].class;
        o17 = char[].class;
        o18 = api.java.lang.CharSequence.class;
        o19 = api.java.lang.CharSequence[].class;
        o20 = api.java.util.ArrayList.class;
        o22 = float[].class;
        o23 = api.android.os.Parcelable.class;
        o24 = api.android.os.Parcelable[].class;
        o25 = api.java.io.Serializable.class;
        o27 = short[].class;
        o28 = api.android.util.SparseArray.class;
        o29 = api.android.util.Size.class;
        o30 = api.android.util.SizeF.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7, (api.java.lang.Class) o8, (api.java.lang.Class) o9, (api.java.lang.Class) o10, (api.java.lang.Class) o11, (api.java.lang.Class) o12, (api.java.lang.Class) o13, (api.java.lang.Class) o14, (api.java.lang.Class) o15, (api.java.lang.Class) o16, (api.java.lang.Class) o17, (api.java.lang.Class) o18, (api.java.lang.Class) o19, (api.java.lang.Class) o20, (api.java.lang.Class) o21, (api.java.lang.Class) o22, (api.java.lang.Class) o23, (api.java.lang.Class) o24, (api.java.lang.Class) o25, (api.java.lang.Class) o26, (api.java.lang.Class) o27, (api.java.lang.Class) o28, (api.java.lang.Class) o29, (api.java.lang.Class) o30};
        api.androidx.lifecycle.SavedStateHandle.ACCEPTABLE_CLASSES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.lifecycle.SavedStateHandle) self).regular = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.lifecycle.SavedStateHandle) self).savedStateProviders = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.lifecycle.SavedStateHandle) self).liveDatas = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.lifecycle.SavedStateHandle) self).flows = o0;
        o0 = api.androidx.lifecycle.h.$allocate();
        ((api.androidx.lifecycle.h) o0).$init(self);
        ((api.androidx.lifecycle.SavedStateHandle) self).savedStateProvider = o0;
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object initialState) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "initialState";
        api.kotlin.jvm.internal.Intrinsics.g(initialState, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.lifecycle.SavedStateHandle) self).regular = o0;
        o1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o1).$init();
        ((api.androidx.lifecycle.SavedStateHandle) self).savedStateProviders = o1;
        o1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o1).$init();
        ((api.androidx.lifecycle.SavedStateHandle) self).liveDatas = o1;
        o1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o1).$init();
        ((api.androidx.lifecycle.SavedStateHandle) self).flows = o1;
        o1 = api.androidx.lifecycle.h.$allocate();
        ((api.androidx.lifecycle.h) o1).$init(self);
        ((api.androidx.lifecycle.SavedStateHandle) self).savedStateProvider = o1;
        ((api.java.util.Map) o0).putAll(initialState);
        return;
    }

    /** a(Landroidx/lifecycle/SavedStateHandle;)Landroid/os/Bundle; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.androidx.lifecycle.SavedStateHandle.savedStateProvider$lambda$0(arg1);
        return arg1;
    }

    /** access$getACCEPTABLE_CLASSES$cp()[Ljava/lang/Class; */
    public static Object access$getACCEPTABLE_CLASSES$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.SavedStateHandle.ACCEPTABLE_CLASSES;
        return o0;
    }

    /** access$getFlows$p(Landroidx/lifecycle/SavedStateHandle;)Ljava/util/Map; */
    public static Object access$getFlows$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.lifecycle.SavedStateHandle) arg1).flows;
        return arg1;
    }

    /** access$getRegular$p(Landroidx/lifecycle/SavedStateHandle;)Ljava/util/Map; */
    public static Object access$getRegular$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.lifecycle.SavedStateHandle) arg1).regular;
        return arg1;
    }

    /** createHandle(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandle; */
    public static Object createHandle(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.SavedStateHandle.Companion;
        arg1 = ((api.androidx.lifecycle.SavedStateHandle$Companion) o0).createHandle(arg1, arg2);
        return arg1;
    }

    /** getLiveDataInternal(Ljava/lang/String;ZLjava/lang/Object;)Landroidx/lifecycle/MutableLiveData; */
    public static Object getLiveDataInternal(Object self, Object key, int hasInitialValue, Object initialValue) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) self).liveDatas;
                    o0 = ((api.java.util.Map) o0).get(key);
                    i1 = (o0 instanceof api.androidx.lifecycle.MutableLiveData ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.MutableLiveData.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                    i0 = ((api.java.util.Map) o0).containsKey(key);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    oA2 = api.androidx.lifecycle.SavedStateHandle$SavingStateLiveData.$allocate();
                    initialValue = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                    initialValue = ((api.java.util.Map) initialValue).get(key);
                    ((api.androidx.lifecycle.SavedStateHandle$SavingStateLiveData) oA2).$init(self, key, initialValue);
                    block = 10; continue;
                case 7:
                    if (hasInitialValue == 0) { block = 9; continue; }
                case 8:
                    oA2 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                    ((api.java.util.Map) oA2).put(key, initialValue);
                    oA2 = api.androidx.lifecycle.SavedStateHandle$SavingStateLiveData.$allocate();
                    ((api.androidx.lifecycle.SavedStateHandle$SavingStateLiveData) oA2).$init(self, key, initialValue);
                    block = 10; continue;
                case 9:
                    oA2 = api.androidx.lifecycle.SavedStateHandle$SavingStateLiveData.$allocate();
                    ((api.androidx.lifecycle.SavedStateHandle$SavingStateLiveData) oA2).$init(self, key);
                case 10:
                    initialValue = ((api.androidx.lifecycle.SavedStateHandle) self).liveDatas;
                    ((api.java.util.Map) initialValue).put(key, oA2);
                    return oA2;
            }
        }
    }

    /** savedStateProvider$lambda$0(Landroidx/lifecycle/SavedStateHandle;)Landroid/os/Bundle; */
    public static Object savedStateProvider$lambda$0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) arg1).savedStateProviders;
                    o0 = api.f7.L.u(o0);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.savedstate.SavedStateRegistry$SavedStateProvider.class);
                    o1 = ((api.androidx.savedstate.SavedStateRegistry$SavedStateProvider) o1).saveState();
                    ((api.androidx.lifecycle.SavedStateHandle) arg1).set(o2, o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) arg1).regular;
                    o0 = ((api.java.util.Map) o0).keySet();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Set) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.ArrayList) o1).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.util.Set) o0).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.java.util.ArrayList) o1).add(o3);
                    o4 = ((api.androidx.lifecycle.SavedStateHandle) arg1).regular;
                    o3 = ((api.java.util.Map) o4).get(o3);
                    ((api.java.util.ArrayList) o2).add(o3);
                    block = 4; continue;
                case 6:
                    arg1 = "keys";
                    arg1 = api.e7.Tuples$t.a(arg1, o1);
                    o0 = "values";
                    o0 = api.e7.Tuples$t.a(o0, o2);
                    arg1 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) arg1, (api.e7.Tuples$n) o0};
                    arg1 = api.androidx.core.os.BundleKt.bundleOf(arg1);
                    return arg1;
            }
        }
    }

    /** clearSavedStateProvider(Ljava/lang/String;)V */
    public static void clearSavedStateProvider(Object self, Object key) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = ((api.androidx.lifecycle.SavedStateHandle) self).savedStateProviders;
        ((api.java.util.Map) o0).remove(key);
        return;
    }

    /** contains(Ljava/lang/String;)Z */
    public static int contains(Object self, Object key) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
        iA1 = ((api.java.util.Map) o0).containsKey(key);
        return iA1;
    }

    /** get(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object get(Object self, Object key) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                        key = ((api.java.util.Map) o0).get(key);
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.androidx.lifecycle.SavedStateHandle) self).remove(key);
                    iA1 = 0;
                    key = null;
                case 4:
                    return key;
            }
        }
    }

    /** getLiveData(Ljava/lang/String;)Landroidx/lifecycle/MutableLiveData; */
    public static Object getLiveData(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        key = ((api.androidx.lifecycle.SavedStateHandle) self).getLiveDataInternal(key, i0, o1);
        o0 = "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>";
        api.kotlin.jvm.internal.Intrinsics.e(key, o0);
        return key;
    }

    /** getLiveData(Ljava/lang/String;Ljava/lang/Object;)Landroidx/lifecycle/MutableLiveData; */
    public static Object getLiveData2(Object self, Object key, Object initialValue) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        i0 = 1;
        key = ((api.androidx.lifecycle.SavedStateHandle) self).getLiveDataInternal(key, i0, initialValue);
        return key;
    }

    /** getStateFlow(Ljava/lang/String;Ljava/lang/Object;)LS8/w; */
    public static Object getStateFlow(Object self, Object key, Object initialValue) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) self).flows;
                    o1 = ((api.java.util.Map) o0).get(key);
                    if (o1 != null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                    i1 = ((api.java.util.Map) o1).containsKey(key);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                    ((api.java.util.Map) o1).put(key, initialValue);
                case 3:
                    initialValue = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                    initialValue = ((api.java.util.Map) initialValue).get(key);
                    o1 = api.S8.StateFlow$y.a(initialValue);
                    initialValue = ((api.androidx.lifecycle.SavedStateHandle) self).flows;
                    ((api.java.util.Map) initialValue).put(key, o1);
                    ((api.java.util.Map) o0).put(key, o1);
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.S8.StateFlow$o.class);
                    key = api.S8.g.b(o1);
                    initialValue = "null cannot be cast to non-null type kotlinx.coroutines.flow.StateFlow<T of androidx.lifecycle.SavedStateHandle.getStateFlow>";
                    api.kotlin.jvm.internal.Intrinsics.e(key, initialValue);
                    return key;
            }
        }
    }

    /** keys()Ljava/util/Set; */
    public static Object keys(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
        o0 = ((api.java.util.Map) o0).keySet();
        o1 = ((api.androidx.lifecycle.SavedStateHandle) self).savedStateProviders;
        o1 = ((api.java.util.Map) o1).keySet();
        o0 = api.f7.V.l(o0, o1);
        o1 = ((api.androidx.lifecycle.SavedStateHandle) self).liveDatas;
        o1 = ((api.java.util.Map) o1).keySet();
        o0 = api.f7.V.l(o0, o1);
        return o0;
    }

    /** remove(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object remove(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                    o0 = ((api.java.util.Map) o0).remove(key);
                    o1 = ((api.androidx.lifecycle.SavedStateHandle) self).liveDatas;
                    o1 = ((api.java.util.Map) o1).remove(key);
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.SavedStateHandle$SavingStateLiveData.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.SavedStateHandle$SavingStateLiveData) o1).detach();
                case 2:
                    o1 = ((api.androidx.lifecycle.SavedStateHandle) self).flows;
                    ((api.java.util.Map) o1).remove(key);
                    return o0;
            }
        }
    }

    /** savedStateProvider()Landroidx/savedstate/SavedStateRegistry$SavedStateProvider; */
    public static Object savedStateProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.SavedStateHandle) self).savedStateProvider;
        return o0;
    }

    /** set(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void set(Object self, Object key, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = api.androidx.lifecycle.SavedStateHandle.Companion;
                    i0 = ((api.androidx.lifecycle.SavedStateHandle$Companion) o0).validateValue(arg2);
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) self).liveDatas;
                    o0 = ((api.java.util.Map) o0).get(key);
                    i1 = (o0 instanceof api.androidx.lifecycle.MutableLiveData ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.MutableLiveData.class);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.lifecycle.MutableLiveData) o0).setValue(arg2);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) self).regular;
                    ((api.java.util.Map) o0).put(key, arg2);
                case 7:
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) self).flows;
                    key = ((api.java.util.Map) o0).get(key);
                    key = bridge.Runtime.cast(key, api.S8.StateFlow$o.class);
                    if (key != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    ((api.S8.StateFlow$o) key).setValue(arg2);
                case 10:
                    return;
                case 11:
                    key = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Can\'t put value with type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = " into saved state";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) key).$init(arg2);
                    throw (Throwable) key;
            }
        }
    }

    /** setSavedStateProvider(Ljava/lang/String;Landroidx/savedstate/SavedStateRegistry$SavedStateProvider;)V */
    public static void setSavedStateProvider(Object self, Object key, Object provider) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = "provider";
        api.kotlin.jvm.internal.Intrinsics.g(provider, o0);
        o0 = ((api.androidx.lifecycle.SavedStateHandle) self).savedStateProviders;
        ((api.java.util.Map) o0).put(key, provider);
        return;
    }
}
