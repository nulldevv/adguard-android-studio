package p038D7;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p148O7.RuntimeModuleData;
import p158P7.reflectClassUtil;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D7.G, reason: use source file name */
/* JADX INFO: compiled from: moduleByClassLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0007¨\u0006\t"}, m34209d2 = {"Ljava/lang/Class;", "LO7/k;", "a", "(Ljava/lang/Class;)LO7/k;", "Ljava/util/concurrent/ConcurrentMap;", "LD7/O;", "Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ConcurrentMap;", "moduleByClassLoader", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class moduleByClassLoader {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentMap<moduleByClassLoader2, WeakReference<RuntimeModuleData>> f1177a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final RuntimeModuleData m1880a(Class<?> cls) {
        Intrinsics3.m34267g(cls, "<this>");
        ClassLoader classLoaderM9734e = reflectClassUtil.m9734e(cls);
        moduleByClassLoader2 modulebyclassloader2 = new moduleByClassLoader2(classLoaderM9734e);
        ConcurrentMap<moduleByClassLoader2, WeakReference<RuntimeModuleData>> concurrentMap = f1177a;
        WeakReference<RuntimeModuleData> weakReference = concurrentMap.get(modulebyclassloader2);
        if (weakReference != null) {
            RuntimeModuleData runtimeModuleData = weakReference.get();
            if (runtimeModuleData != null) {
                return runtimeModuleData;
            }
            concurrentMap.remove(modulebyclassloader2, weakReference);
        }
        RuntimeModuleData runtimeModuleDataM9323a = RuntimeModuleData.f7972c.m9323a(classLoaderM9734e);
        while (true) {
            try {
                ConcurrentMap<moduleByClassLoader2, WeakReference<RuntimeModuleData>> concurrentMap2 = f1177a;
                WeakReference<RuntimeModuleData> weakReferencePutIfAbsent = concurrentMap2.putIfAbsent(modulebyclassloader2, new WeakReference<>(runtimeModuleDataM9323a));
                if (weakReferencePutIfAbsent == null) {
                    modulebyclassloader2.m1941a(null);
                    return runtimeModuleDataM9323a;
                }
                RuntimeModuleData runtimeModuleData2 = weakReferencePutIfAbsent.get();
                if (runtimeModuleData2 != null) {
                    modulebyclassloader2.m1941a(null);
                    return runtimeModuleData2;
                }
                concurrentMap2.remove(modulebyclassloader2, weakReferencePutIfAbsent);
            } catch (Throwable th) {
                modulebyclassloader2.m1941a(null);
                throw th;
            }
        }
    }
}
