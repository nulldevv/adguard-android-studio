package p071H7;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p016B6.InterfaceC0107a;
import p170S7.WrappedValues;
import p170S7.exceptionUtils;
import p197V7.Strings2;
import p376m6.Unit;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: H7.f, reason: use source file name */
/* JADX INFO: compiled from: LockBasedStorageManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class LockBasedStorageManager implements StorageManager {

    /* JADX INFO: renamed from: d */
    public static final String f1948d = Strings2.m7185Z0(LockBasedStorageManager.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e */
    public static final StorageManager f1949e = new a("NO_LOCKS", f.f1958a, locks3.f1947b);

    /* JADX INFO: renamed from: a */
    public final locks4 f1950a;

    /* JADX INFO: renamed from: b */
    public final f f1951b;

    /* JADX INFO: renamed from: c */
    public final String f1952c;

    /* JADX INFO: renamed from: H7.f$a */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class a extends LockBasedStorageManager {
        public a(String str, f fVar, locks4 locks4Var) {
            super(str, fVar, locks4Var, null);
        }

        /* JADX INFO: renamed from: j */
        public static /* synthetic */ void m2314j(int i9) {
            String str = i9 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i9 != 1 ? 3 : 2];
            if (i9 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i9 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i9 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i9 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p071H7.LockBasedStorageManager
        /* JADX INFO: renamed from: p */
        public <K, V> o<V> mo2313p(String str, K k9) {
            if (str == null) {
                m2314j(0);
            }
            o<V> oVarM2338a = o.m2338a();
            if (oVarM2338a == null) {
                m2314j(1);
            }
            return oVarM2338a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: H7.f$b */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public class b<T> extends j<T> {

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Object f1953k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LockBasedStorageManager lockBasedStorageManager, InterfaceC0107a interfaceC0107a, Object obj) {
            super(lockBasedStorageManager, interfaceC0107a);
            this.f1953k = obj;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m2315a(int i9) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // p071H7.LockBasedStorageManager.h
        /* JADX INFO: renamed from: c */
        public o<T> mo2316c(boolean z9) {
            o<T> oVarM2339d = o.m2339d(this.f1953k);
            if (oVarM2339d == null) {
                m2315a(0);
            }
            return oVarM2339d;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: H7.f$c */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public class c<T> extends k<T> {

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function1 f1955l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Function1 f1956m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LockBasedStorageManager lockBasedStorageManager, InterfaceC0107a interfaceC0107a, Function1 function1, Function1 function2) {
            super(lockBasedStorageManager, interfaceC0107a);
            this.f1955l = function1;
            this.f1956m = function2;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m2317a(int i9) {
            String str = i9 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i9 != 2 ? 2 : 3];
            if (i9 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i9 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i9 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i9 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // p071H7.LockBasedStorageManager.h
        /* JADX INFO: renamed from: c */
        public o<T> mo2316c(boolean z9) {
            Function1 function1 = this.f1955l;
            if (function1 == null) {
                o<T> oVarMo2316c = super.mo2316c(z9);
                if (oVarMo2316c == null) {
                    m2317a(0);
                }
                return oVarMo2316c;
            }
            o<T> oVarM2339d = o.m2339d(function1.invoke(Boolean.valueOf(z9)));
            if (oVarM2339d == null) {
                m2317a(1);
            }
            return oVarM2339d;
        }

        @Override // p071H7.LockBasedStorageManager.i
        /* JADX INFO: renamed from: d */
        public void mo2318d(T t9) {
            if (t9 == null) {
                m2317a(2);
            }
            this.f1956m.invoke(t9);
        }
    }

    /* JADX INFO: renamed from: H7.f$d */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class d<K, V> extends e<K, V> implements storage<K, V> {
        public /* synthetic */ d(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, a aVar) {
            this(lockBasedStorageManager, concurrentMap);
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m2319b(int i9) {
            String str = i9 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i9 != 3 ? 3 : 2];
            if (i9 == 1) {
                objArr[0] = "map";
            } else if (i9 == 2) {
                objArr[0] = "computation";
            } else if (i9 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i9 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i9 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i9 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p071H7.LockBasedStorageManager.e, p071H7.storage
        /* JADX INFO: renamed from: a */
        public V mo2293a(K k9, InterfaceC0107a<? extends V> interfaceC0107a) {
            if (interfaceC0107a == null) {
                m2319b(2);
            }
            V v9 = (V) super.mo2293a(k9, interfaceC0107a);
            if (v9 == null) {
                m2319b(3);
            }
            return v9;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, null);
            if (lockBasedStorageManager == null) {
                m2319b(0);
            }
            if (concurrentMap == null) {
                m2319b(1);
            }
        }
    }

    /* JADX INFO: renamed from: H7.f$e */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class e<K, V> extends l<g<K, V>, V> implements storage2<K, V> {

        /* JADX INFO: renamed from: H7.f$e$a */
        /* JADX INFO: compiled from: LockBasedStorageManager.java */
        public class a implements Function1<g<K, V>, V> {
            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public V invoke(g<K, V> gVar) {
                return (V) gVar.f1960b.invoke();
            }
        }

        public /* synthetic */ e(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, a aVar) {
            this(lockBasedStorageManager, concurrentMap);
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m2320b(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "map";
            } else if (i9 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i9 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: a */
        public V mo2293a(K k9, InterfaceC0107a<? extends V> interfaceC0107a) {
            if (interfaceC0107a == null) {
                m2320b(2);
            }
            return invoke(new g(k9, interfaceC0107a));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, new a());
            if (lockBasedStorageManager == null) {
                m2320b(0);
            }
            if (concurrentMap == null) {
                m2320b(1);
            }
        }
    }

    /* JADX INFO: renamed from: H7.f$f */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public interface f {

        /* JADX INFO: renamed from: a */
        public static final f f1958a = new a();

        /* JADX INFO: renamed from: H7.f$f$a */
        /* JADX INFO: compiled from: LockBasedStorageManager.java */
        public static class a implements f {
            /* JADX INFO: renamed from: b */
            public static /* synthetic */ void m2323b(int i9) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // p071H7.LockBasedStorageManager.f
            /* JADX INFO: renamed from: a */
            public RuntimeException mo2322a(Throwable th) {
                if (th == null) {
                    m2323b(0);
                }
                throw exceptionUtils.m6172b(th);
            }
        }

        /* JADX INFO: renamed from: a */
        RuntimeException mo2322a(Throwable th);
    }

    /* JADX INFO: renamed from: H7.f$g */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class g<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f1959a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0107a<? extends V> f1960b;

        public g(K k9, InterfaceC0107a<? extends V> interfaceC0107a) {
            this.f1959a = k9;
            this.f1960b = interfaceC0107a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f1959a.equals(((g) obj).f1959a);
        }

        public int hashCode() {
            return this.f1959a.hashCode();
        }
    }

    /* JADX INFO: renamed from: H7.f$i */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static abstract class i<T> extends h<T> {

        /* JADX INFO: renamed from: k */
        public volatile SingleThreadValue<T> f1964k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LockBasedStorageManager lockBasedStorageManager, InterfaceC0107a<? extends T> interfaceC0107a) {
            super(lockBasedStorageManager, interfaceC0107a);
            if (lockBasedStorageManager == null) {
                m2328a(0);
            }
            if (interfaceC0107a == null) {
                m2328a(1);
            }
            this.f1964k = null;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m2328a(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p071H7.LockBasedStorageManager.h
        /* JADX INFO: renamed from: b */
        public final void mo2326b(T t9) {
            this.f1964k = new SingleThreadValue<>(t9);
            try {
                mo2318d(t9);
            } finally {
                this.f1964k = null;
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract void mo2318d(T t9);

        @Override // p071H7.LockBasedStorageManager.h, p016B6.InterfaceC0107a
        public T invoke() {
            SingleThreadValue<T> singleThreadValue = this.f1964k;
            return (singleThreadValue == null || !singleThreadValue.m2345b()) ? (T) super.invoke() : singleThreadValue.m2344a();
        }
    }

    /* JADX INFO: renamed from: H7.f$j */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class j<T> extends h<T> implements storage5<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(LockBasedStorageManager lockBasedStorageManager, InterfaceC0107a<? extends T> interfaceC0107a) {
            super(lockBasedStorageManager, interfaceC0107a);
            if (lockBasedStorageManager == null) {
                m2329a(0);
            }
            if (interfaceC0107a == null) {
                m2329a(1);
            }
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m2329a(int i9) {
            String str = i9 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i9 != 2 ? 3 : 2];
            if (i9 == 1) {
                objArr[0] = "computable";
            } else if (i9 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i9 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i9 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p071H7.LockBasedStorageManager.h, p016B6.InterfaceC0107a
        public T invoke() {
            T t9 = (T) super.invoke();
            if (t9 == null) {
                m2329a(2);
            }
            return t9;
        }
    }

    /* JADX INFO: renamed from: H7.f$k */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static abstract class k<T> extends i<T> implements storage5<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(LockBasedStorageManager lockBasedStorageManager, InterfaceC0107a<? extends T> interfaceC0107a) {
            super(lockBasedStorageManager, interfaceC0107a);
            if (lockBasedStorageManager == null) {
                m2330a(0);
            }
            if (interfaceC0107a == null) {
                m2330a(1);
            }
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m2330a(int i9) {
            String str = i9 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i9 != 2 ? 3 : 2];
            if (i9 == 1) {
                objArr[0] = "computable";
            } else if (i9 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i9 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i9 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p071H7.LockBasedStorageManager.i, p071H7.LockBasedStorageManager.h, p016B6.InterfaceC0107a
        public T invoke() {
            T t9 = (T) super.invoke();
            if (t9 == null) {
                m2330a(2);
            }
            return t9;
        }
    }

    /* JADX INFO: renamed from: H7.f$l */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class l<K, V> implements storage4<K, V> {

        /* JADX INFO: renamed from: e */
        public final LockBasedStorageManager f1965e;

        /* JADX INFO: renamed from: i */
        public final ConcurrentMap<K, Object> f1966i;

        /* JADX INFO: renamed from: j */
        public final Function1<? super K, ? extends V> f1967j;

        public l(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap<K, Object> concurrentMap, Function1<? super K, ? extends V> function1) {
            if (lockBasedStorageManager == null) {
                m2331b(0);
            }
            if (concurrentMap == null) {
                m2331b(1);
            }
            if (function1 == null) {
                m2331b(2);
            }
            this.f1965e = lockBasedStorageManager;
            this.f1966i = concurrentMap;
            this.f1967j = function1;
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m2331b(int i9) {
            String str = (i9 == 3 || i9 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i9 == 3 || i9 == 4) ? 2 : 3];
            if (i9 == 1) {
                objArr[0] = "map";
            } else if (i9 == 2) {
                objArr[0] = "compute";
            } else if (i9 == 3 || i9 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i9 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i9 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i9 != 3 && i9 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 != 3 && i9 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: c */
        public final AssertionError m2332c(K k9, Object obj) {
            return (AssertionError) LockBasedStorageManager.m2301q(new AssertionError("Inconsistent key detected. " + n.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k9 + " under " + this.f1965e));
        }

        /* JADX INFO: renamed from: d */
        public final AssertionError m2333d(K k9, Object obj) {
            AssertionError assertionError = (AssertionError) LockBasedStorageManager.m2301q(new AssertionError("Race condition detected on input " + k9 + ". Old value is " + obj + " under " + this.f1965e));
            if (assertionError == null) {
                m2331b(4);
            }
            return assertionError;
        }

        /* JADX INFO: renamed from: e */
        public o<V> m2334e(K k9, boolean z9) {
            o<V> oVarMo2313p = this.f1965e.mo2313p("", k9);
            if (oVarMo2313p == null) {
                m2331b(3);
            }
            return oVarMo2313p;
        }

        /* JADX INFO: renamed from: f */
        public final AssertionError m2335f(K k9, Throwable th) {
            return (AssertionError) LockBasedStorageManager.m2301q(new AssertionError("Unable to remove " + k9 + " under " + this.f1965e, th));
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
  0x003e: PHI (r0v8 java.lang.Object) = (r0v7 java.lang.Object), (r0v21 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0042 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0052 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        /* JADX WARN: Code duplicated, block: B:29:0x0071  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #3 {all -> 0x007e, blocks: (B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:66:0x005a, outer: #1 }] */
        @Override // p522kotlin.jvm.functions.Function1
        public V invoke(K k9) {
            AssertionError assertionErrorM2333d;
            V vInvoke;
            Object objPut;
            V vM2340b;
            o<V> oVarM2334e;
            Object obj = this.f1966i.get(k9);
            if (obj != null && obj != n.COMPUTING) {
                return (V) WrappedValues.m6197d(obj);
            }
            this.f1965e.f1950a.mo2294b();
            try {
                Object obj2 = this.f1966i.get(k9);
                n nVar = n.COMPUTING;
                if (obj2 == nVar) {
                    obj2 = n.RECURSION_WAS_DETECTED;
                    o<V> oVarM2334e2 = m2334e(k9, true);
                    if (!oVarM2334e2.m2341c()) {
                        vM2340b = oVarM2334e2.m2340b();
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarM2334e = m2334e(k9, false);
                        if (!oVarM2334e.m2341c()) {
                            vM2340b = oVarM2334e.m2340b();
                        } else {
                            if (obj2 != null) {
                                assertionErrorM2333d = null;
                                try {
                                    this.f1966i.put(k9, nVar);
                                    vInvoke = this.f1967j.invoke(k9);
                                    objPut = this.f1966i.put(k9, WrappedValues.m6195b(vInvoke));
                                    if (objPut == nVar) {
                                        this.f1965e.f1950a.mo2295a();
                                        return vInvoke;
                                    }
                                    assertionErrorM2333d = m2333d(k9, objPut);
                                    throw assertionErrorM2333d;
                                } catch (Throwable th) {
                                    if (exceptionUtils.m6171a(th)) {
                                        try {
                                            Object objRemove = this.f1966i.remove(k9);
                                            if (objRemove != n.COMPUTING) {
                                                throw m2332c(k9, objRemove);
                                            }
                                            throw th;
                                        } catch (Throwable th2) {
                                            throw m2335f(k9, th2);
                                        }
                                    }
                                    if (th != assertionErrorM2333d) {
                                        Object objPut2 = this.f1966i.put(k9, WrappedValues.m6196c(th));
                                        if (objPut2 != n.COMPUTING) {
                                            throw m2333d(k9, objPut2);
                                        }
                                        throw this.f1965e.f1951b.mo2322a(th);
                                    }
                                    try {
                                        this.f1966i.remove(k9);
                                        throw this.f1965e.f1951b.mo2322a(th);
                                    } catch (Throwable th3) {
                                        throw m2335f(k9, th3);
                                    }
                                }
                                this.f1965e.f1950a.mo2295a();
                                throw th;
                            }
                            vM2340b = (V) WrappedValues.m6197d(obj2);
                        }
                    } else {
                        if (obj2 != null) {
                            assertionErrorM2333d = null;
                            this.f1966i.put(k9, nVar);
                            vInvoke = this.f1967j.invoke(k9);
                            objPut = this.f1966i.put(k9, WrappedValues.m6195b(vInvoke));
                            if (objPut == nVar) {
                                this.f1965e.f1950a.mo2295a();
                                return vInvoke;
                            }
                            assertionErrorM2333d = m2333d(k9, objPut);
                            throw assertionErrorM2333d;
                            this.f1965e.f1950a.mo2295a();
                            throw th;
                        }
                        vM2340b = (V) WrappedValues.m6197d(obj2);
                    }
                } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                    oVarM2334e = m2334e(k9, false);
                    if (!oVarM2334e.m2341c()) {
                        vM2340b = oVarM2334e.m2340b();
                    } else {
                        if (obj2 != null) {
                            assertionErrorM2333d = null;
                            this.f1966i.put(k9, nVar);
                            vInvoke = this.f1967j.invoke(k9);
                            objPut = this.f1966i.put(k9, WrappedValues.m6195b(vInvoke));
                            if (objPut == nVar) {
                                this.f1965e.f1950a.mo2295a();
                                return vInvoke;
                            }
                            assertionErrorM2333d = m2333d(k9, objPut);
                            throw assertionErrorM2333d;
                            this.f1965e.f1950a.mo2295a();
                            throw th;
                        }
                        vM2340b = (V) WrappedValues.m6197d(obj2);
                    }
                } else {
                    if (obj2 != null) {
                        assertionErrorM2333d = null;
                        this.f1966i.put(k9, nVar);
                        vInvoke = this.f1967j.invoke(k9);
                        objPut = this.f1966i.put(k9, WrappedValues.m6195b(vInvoke));
                        if (objPut == nVar) {
                            this.f1965e.f1950a.mo2295a();
                            return vInvoke;
                        }
                        assertionErrorM2333d = m2333d(k9, objPut);
                        throw assertionErrorM2333d;
                        this.f1965e.f1950a.mo2295a();
                        throw th;
                    }
                    vM2340b = (V) WrappedValues.m6197d(obj2);
                }
                this.f1965e.f1950a.mo2295a();
                return vM2340b;
            } catch (Throwable th4) {
                this.f1965e.f1950a.mo2295a();
                throw th4;
            }
        }

        @Override // p071H7.storage4
        /* JADX INFO: renamed from: m */
        public boolean mo2336m(K k9) {
            Object obj = this.f1966i.get(k9);
            return (obj == null || obj == n.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: renamed from: H7.f$m */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class m<K, V> extends l<K, V> implements storage3<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap<K, Object> concurrentMap, Function1<? super K, ? extends V> function1) {
            super(lockBasedStorageManager, concurrentMap, function1);
            if (lockBasedStorageManager == null) {
                m2337b(0);
            }
            if (concurrentMap == null) {
                m2337b(1);
            }
            if (function1 == null) {
                m2337b(2);
            }
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m2337b(int i9) {
            String str = i9 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i9 != 3 ? 3 : 2];
            if (i9 == 1) {
                objArr[0] = "map";
            } else if (i9 == 2) {
                objArr[0] = "compute";
            } else if (i9 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i9 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i9 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p071H7.LockBasedStorageManager.l, p522kotlin.jvm.functions.Function1
        public V invoke(K k9) {
            V v9 = (V) super.invoke(k9);
            if (v9 == null) {
                m2337b(3);
            }
            return v9;
        }
    }

    /* JADX INFO: renamed from: H7.f$n */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* JADX INFO: renamed from: H7.f$o */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class o<T> {

        /* JADX INFO: renamed from: a */
        public final T f1968a;

        /* JADX INFO: renamed from: b */
        public final boolean f1969b;

        public o(T t9, boolean z9) {
            this.f1968a = t9;
            this.f1969b = z9;
        }

        /* JADX INFO: renamed from: a */
        public static <T> o<T> m2338a() {
            return new o<>(null, true);
        }

        /* JADX INFO: renamed from: d */
        public static <T> o<T> m2339d(T t9) {
            return new o<>(t9, false);
        }

        /* JADX INFO: renamed from: b */
        public T m2340b() {
            return this.f1968a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m2341c() {
            return this.f1969b;
        }

        public String toString() {
            return m2341c() ? "FALL_THROUGH" : String.valueOf(this.f1968a);
        }
    }

    public /* synthetic */ LockBasedStorageManager(String str, f fVar, locks4 locks4Var, a aVar) {
        this(str, fVar, locks4Var);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX INFO: renamed from: j */
    private static /* synthetic */ void m2297j(int i9) {
        String str = (i9 == 10 || i9 == 13 || i9 == 20 || i9 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 10 || i9 == 13 || i9 == 20 || i9 == 37) ? 2 : 3];
        if (i9 == 1 || i9 == 3 || i9 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i9 != 6) {
            switch (i9) {
                case 8:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case 9:
                case 11:
                case 14:
                case 16:
                case 19:
                case 21:
                    objArr[0] = "compute";
                    break;
                case 10:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case 18:
                case 22:
                    objArr[0] = "map";
                    break;
                case 23:
                case 24:
                case 26:
                case 28:
                case 30:
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                case 32:
                case 34:
                    objArr[0] = "computable";
                    break;
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                case 33:
                    objArr[0] = "postCompute";
                    break;
                case 35:
                    objArr[0] = "source";
                    break;
                case 36:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i9 == 10 || i9 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i9 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i9 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i9) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case 21:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 23:
            case 24:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case 36:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 10 && i9 != 13 && i9 != 20 && i9 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: m */
    public static <K> ConcurrentMap<K, Object> m2300m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: renamed from: q */
    public static <T extends Throwable> T m2301q(T t9) {
        if (t9 == null) {
            m2297j(36);
        }
        StackTraceElement[] stackTrace = t9.getStackTrace();
        int length = stackTrace.length;
        int i9 = 0;
        while (i9 < length) {
            if (!stackTrace[i9].getClassName().startsWith(f1948d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i9, length);
                t9.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
                return t9;
            }
            i9++;
        }
        i9 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i9, length);
        t9.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
        return t9;
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: a */
    public <T> storage5<T> mo2302a(InterfaceC0107a<? extends T> interfaceC0107a) {
        if (interfaceC0107a == null) {
            m2297j(23);
        }
        return new j(this, interfaceC0107a);
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: b */
    public <K, V> storage2<K, V> mo2303b() {
        return new e(this, m2300m(), null);
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: c */
    public <K, V> storage<K, V> mo2304c() {
        return new d(this, m2300m(), null);
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: d */
    public <T> storage6<T> mo2305d(InterfaceC0107a<? extends T> interfaceC0107a) {
        if (interfaceC0107a == null) {
            m2297j(30);
        }
        return new h(this, interfaceC0107a);
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: e */
    public <T> storage5<T> mo2306e(InterfaceC0107a<? extends T> interfaceC0107a, Function1<? super Boolean, ? extends T> function1, Function1<? super T, Unit> function2) {
        if (interfaceC0107a == null) {
            m2297j(28);
        }
        if (function2 == null) {
            m2297j(29);
        }
        return new c(this, interfaceC0107a, function1, function2);
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: f */
    public <T> storage5<T> mo2307f(InterfaceC0107a<? extends T> interfaceC0107a, T t9) {
        if (interfaceC0107a == null) {
            m2297j(26);
        }
        if (t9 == null) {
            m2297j(27);
        }
        return new b(this, interfaceC0107a, t9);
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: g */
    public <K, V> storage3<K, V> mo2308g(Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            m2297j(9);
        }
        storage3<K, V> storage3VarM2311n = m2311n(function1, m2300m());
        if (storage3VarM2311n == null) {
            m2297j(10);
        }
        return storage3VarM2311n;
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: h */
    public <T> T mo2309h(InterfaceC0107a<? extends T> interfaceC0107a) {
        if (interfaceC0107a == null) {
            m2297j(34);
        }
        this.f1950a.mo2294b();
        try {
            T tInvoke = interfaceC0107a.invoke();
            this.f1950a.mo2295a();
            return tInvoke;
        } catch (Throwable th) {
            try {
                throw this.f1951b.mo2322a(th);
            } catch (Throwable th2) {
                this.f1950a.mo2295a();
                throw th2;
            }
        }
    }

    @Override // p071H7.StorageManager
    /* JADX INFO: renamed from: i */
    public <K, V> storage4<K, V> mo2310i(Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            m2297j(19);
        }
        storage4<K, V> storage4VarM2312o = m2312o(function1, m2300m());
        if (storage4VarM2312o == null) {
            m2297j(20);
        }
        return storage4VarM2312o;
    }

    /* JADX INFO: renamed from: n */
    public <K, V> storage3<K, V> m2311n(Function1<? super K, ? extends V> function1, ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            m2297j(14);
        }
        if (concurrentMap == null) {
            m2297j(15);
        }
        return new m(this, concurrentMap, function1);
    }

    /* JADX INFO: renamed from: o */
    public <K, V> storage4<K, V> m2312o(Function1<? super K, ? extends V> function1, ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            m2297j(21);
        }
        if (concurrentMap == null) {
            m2297j(22);
        }
        return new l(this, concurrentMap, function1);
    }

    /* JADX INFO: renamed from: p */
    public <K, V> o<V> mo2313p(String str, K k9) {
        String str2;
        if (str == null) {
            m2297j(35);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Recursion detected ");
        sb.append(str);
        if (k9 == null) {
            str2 = "";
        } else {
            str2 = "on input: " + k9;
        }
        sb.append(str2);
        sb.append(" under ");
        sb.append(this);
        throw ((AssertionError) m2301q(new AssertionError(sb.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f1952c + ")";
    }

    public LockBasedStorageManager(String str, f fVar, locks4 locks4Var) {
        if (str == null) {
            m2297j(4);
        }
        if (fVar == null) {
            m2297j(5);
        }
        if (locks4Var == null) {
            m2297j(6);
        }
        this.f1950a = locks4Var;
        this.f1951b = fVar;
        this.f1952c = str;
    }

    public LockBasedStorageManager(String str) {
        this(str, (Runnable) null, (Function1<InterruptedException, Unit>) null);
    }

    public LockBasedStorageManager(String str, Runnable runnable, Function1<InterruptedException, Unit> function1) {
        this(str, f.f1958a, locks4.f1970a.m2343a(runnable, function1));
    }

    /* JADX INFO: renamed from: H7.f$h */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class h<T> implements storage6<T> {

        /* JADX INFO: renamed from: e */
        public final LockBasedStorageManager f1961e;

        /* JADX INFO: renamed from: i */
        public final InterfaceC0107a<? extends T> f1962i;

        /* JADX INFO: renamed from: j */
        public volatile Object f1963j;

        public h(LockBasedStorageManager lockBasedStorageManager, InterfaceC0107a<? extends T> interfaceC0107a) {
            if (lockBasedStorageManager == null) {
                m2325a(0);
            }
            if (interfaceC0107a == null) {
                m2325a(1);
            }
            this.f1963j = n.NOT_COMPUTED;
            this.f1961e = lockBasedStorageManager;
            this.f1962i = interfaceC0107a;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m2325a(int i9) {
            String str = (i9 == 2 || i9 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i9 == 2 || i9 == 3) ? 2 : 3];
            if (i9 == 1) {
                objArr[0] = "computable";
            } else if (i9 == 2 || i9 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i9 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i9 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i9 != 2 && i9 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i9 != 2 && i9 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: c */
        public o<T> mo2316c(boolean z9) {
            o<T> oVarMo2313p = this.f1961e.mo2313p("in a lazy value", null);
            if (oVarMo2313p == null) {
                m2325a(2);
            }
            return oVarMo2313p;
        }

        /* JADX INFO: renamed from: i */
        public boolean m2327i() {
            return (this.f1963j == n.NOT_COMPUTED || this.f1963j == n.COMPUTING) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // p016B6.InterfaceC0107a
        public T invoke() {
            T tInvoke;
            o<T> oVarMo2316c;
            Object obj = this.f1963j;
            if (!(obj instanceof n)) {
                return (T) WrappedValues.m6199f(obj);
            }
            this.f1961e.f1950a.mo2294b();
            try {
                Object obj2 = this.f1963j;
                if (obj2 instanceof n) {
                    n nVar = n.COMPUTING;
                    if (obj2 == nVar) {
                        this.f1963j = n.RECURSION_WAS_DETECTED;
                        o<T> oVarMo2316c2 = mo2316c(true);
                        if (!oVarMo2316c2.m2341c()) {
                            tInvoke = oVarMo2316c2.m2340b();
                        } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                            oVarMo2316c = mo2316c(false);
                            if (oVarMo2316c.m2341c()) {
                                this.f1963j = nVar;
                                try {
                                    tInvoke = this.f1962i.invoke();
                                    mo2326b(tInvoke);
                                    this.f1963j = tInvoke;
                                } catch (Throwable th) {
                                    if (exceptionUtils.m6171a(th)) {
                                        this.f1963j = n.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.f1963j == n.COMPUTING) {
                                        this.f1963j = WrappedValues.m6196c(th);
                                    }
                                    throw this.f1961e.f1951b.mo2322a(th);
                                }
                            } else {
                                tInvoke = oVarMo2316c.m2340b();
                            }
                        } else {
                            this.f1963j = nVar;
                            tInvoke = this.f1962i.invoke();
                            mo2326b(tInvoke);
                            this.f1963j = tInvoke;
                        }
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarMo2316c = mo2316c(false);
                        if (oVarMo2316c.m2341c()) {
                            tInvoke = oVarMo2316c.m2340b();
                        } else {
                            this.f1963j = nVar;
                            tInvoke = this.f1962i.invoke();
                            mo2326b(tInvoke);
                            this.f1963j = tInvoke;
                        }
                    } else {
                        this.f1963j = nVar;
                        tInvoke = this.f1962i.invoke();
                        mo2326b(tInvoke);
                        this.f1963j = tInvoke;
                    }
                } else {
                    tInvoke = (T) WrappedValues.m6199f(obj2);
                }
                this.f1961e.f1950a.mo2295a();
                return tInvoke;
            } catch (Throwable th2) {
                this.f1961e.f1950a.mo2295a();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo2326b(T t9) {
        }
    }
}
