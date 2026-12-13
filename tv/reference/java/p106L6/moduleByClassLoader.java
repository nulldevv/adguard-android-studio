package p106L6;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p205W6.RuntimeModuleData;
import p214X6.reflectClassUtil;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.G, reason: use source file name */
/* JADX INFO: compiled from: moduleByClassLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0007¨\u0006\t"}, m19802d2 = {"Ljava/lang/Class;", "LW6/k;", "a", "(Ljava/lang/Class;)LW6/k;", "Ljava/util/concurrent/ConcurrentMap;", "LL6/O;", "Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ConcurrentMap;", "moduleByClassLoader", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class moduleByClassLoader {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentMap<moduleByClassLoader2, WeakReference<RuntimeModuleData>> f3065a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final RuntimeModuleData m3724a(Class<?> cls) {
        Intrinsics.m19859f(cls, "<this>");
        ClassLoader classLoaderM7723e = reflectClassUtil.m7723e(cls);
        moduleByClassLoader2 modulebyclassloader2 = new moduleByClassLoader2(classLoaderM7723e);
        ConcurrentMap<moduleByClassLoader2, WeakReference<RuntimeModuleData>> concurrentMap = f3065a;
        WeakReference<RuntimeModuleData> weakReference = concurrentMap.get(modulebyclassloader2);
        if (weakReference != null) {
            RuntimeModuleData runtimeModuleData = weakReference.get();
            if (runtimeModuleData != null) {
                return runtimeModuleData;
            }
            concurrentMap.remove(modulebyclassloader2, weakReference);
        }
        RuntimeModuleData runtimeModuleDataM7389a = RuntimeModuleData.f6142c.m7389a(classLoaderM7723e);
        while (true) {
            try {
                ConcurrentMap<moduleByClassLoader2, WeakReference<RuntimeModuleData>> concurrentMap2 = f3065a;
                WeakReference<RuntimeModuleData> weakReferencePutIfAbsent = concurrentMap2.putIfAbsent(modulebyclassloader2, new WeakReference<>(runtimeModuleDataM7389a));
                if (weakReferencePutIfAbsent == null) {
                    modulebyclassloader2.m3785a(null);
                    return runtimeModuleDataM7389a;
                }
                RuntimeModuleData runtimeModuleData2 = weakReferencePutIfAbsent.get();
                if (runtimeModuleData2 != null) {
                    modulebyclassloader2.m3785a(null);
                    return runtimeModuleData2;
                }
                concurrentMap2.remove(modulebyclassloader2, weakReferencePutIfAbsent);
            } catch (Throwable th) {
                modulebyclassloader2.m3785a(null);
                throw th;
            }
        }
    }
}
