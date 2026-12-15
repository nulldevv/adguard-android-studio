package lowered.androidx.work.impl;

/** StartStopToken.kt (androidx.work.impl.StartStopTokens) */
public final class StartStopTokens {
    /** Ljava/lang/Object; */
    public Object lock;
    /** Ljava/util/Map; */
    public Object runs;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.work.impl.StartStopTokens) self).lock = o0;
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.work.impl.StartStopTokens) self).runs = o0;
        return;
    }

    /** contains(Landroidx/work/impl/model/WorkGenerationalId;)Z */
    public static int contains(Object self, Object id) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.g(id, o0);
                    o0 = ((api.androidx.work.impl.StartStopTokens) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.StartStopTokens) self).runs;
                        iA1 = ((api.java.util.Map) o1).containsKey(id);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return iA1;
                case 3:
                    id = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) id;
            }
        }
    }

    /** remove(Landroidx/work/impl/model/WorkGenerationalId;)Landroidx/work/impl/StartStopToken; */
    public static Object remove(Object self, Object id) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.g(id, o0);
                    o0 = ((api.androidx.work.impl.StartStopTokens) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.StartStopTokens) self).runs;
                        id = ((api.java.util.Map) o1).remove(id);
                        id = bridge.Runtime.cast(id, api.androidx.work.impl.StartStopToken.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return id;
                case 3:
                    id = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) id;
            }
        }
    }

    /** remove(Landroidx/work/impl/model/WorkSpec;)Landroidx/work/impl/StartStopToken; */
    public static Object remove2(Object self, Object spec) throws Throwable {
        Object o0 = null;
        o0 = "spec";
        api.kotlin.jvm.internal.Intrinsics.g(spec, o0);
        spec = api.androidx.work.impl.model.WorkSpecKt.generationalId(spec);
        spec = ((api.androidx.work.impl.StartStopTokens) self).remove(spec);
        return spec;
    }

    /** remove(Ljava/lang/String;)Ljava/util/List; */
    public static Object remove3(Object self, Object workSpecId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "workSpecId";
                    api.kotlin.jvm.internal.Intrinsics.g(workSpecId, o0);
                    o0 = ((api.androidx.work.impl.StartStopTokens) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.StartStopTokens) self).runs;
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        ((api.java.util.LinkedHashMap) o2).$init();
                        o1 = ((api.java.util.Map) o1).entrySet();
                        o1 = ((api.java.util.Set) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                        o4 = ((api.java.util.Map$Entry) o3).getKey();
                        o4 = bridge.Runtime.cast(o4, api.androidx.work.impl.model.WorkGenerationalId.class);
                        o4 = ((api.androidx.work.impl.model.WorkGenerationalId) o4).getWorkSpecId();
                        i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, workSpecId);
                        if (i4 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.java.util.Map$Entry) o3).getKey();
                        o3 = ((api.java.util.Map$Entry) o3).getValue();
                        ((api.java.util.AbstractMap) o2).put(o4, o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        workSpecId = caughtError;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        workSpecId = ((api.java.util.Map) o2).keySet();
                        workSpecId = ((api.java.lang.Iterable) workSpecId).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i1 = ((api.java.util.Iterator) workSpecId).hasNext();
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o1 = ((api.java.util.Iterator) workSpecId).next();
                        o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.model.WorkGenerationalId.class);
                        o3 = ((api.androidx.work.impl.StartStopTokens) self).runs;
                        ((api.java.util.Map) o3).remove(o1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        workSpecId = ((api.java.util.Map) o2).values();
                        workSpecId = api.f7.q.Z0(workSpecId);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(o0);
                    return workSpecId;
                case 11:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) workSpecId;
            }
        }
    }

    /** tokenFor(Landroidx/work/impl/model/WorkGenerationalId;)Landroidx/work/impl/StartStopToken; */
    public static Object tokenFor(Object self, Object id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.g(id, o0);
                    o0 = ((api.androidx.work.impl.StartStopTokens) self).lock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.work.impl.StartStopTokens) self).runs;
                        o2 = ((api.java.util.Map) o1).get(id);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o2 = api.androidx.work.impl.StartStopToken.$allocate();
                        ((api.androidx.work.impl.StartStopToken) o2).$init(id);
                        ((api.java.util.Map) o1).put(id, o2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        id = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.androidx.work.impl.StartStopToken.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o2;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) id;
            }
        }
    }

    /** tokenFor(Landroidx/work/impl/model/WorkSpec;)Landroidx/work/impl/StartStopToken; */
    public static Object tokenFor2(Object self, Object spec) throws Throwable {
        Object o0 = null;
        o0 = "spec";
        api.kotlin.jvm.internal.Intrinsics.g(spec, o0);
        spec = api.androidx.work.impl.model.WorkSpecKt.generationalId(spec);
        spec = ((api.androidx.work.impl.StartStopTokens) self).tokenFor(spec);
        return spec;
    }
}
