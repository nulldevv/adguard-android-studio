package p553z8;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p109K8.WrappedValues;
import p109K8.exceptionUtils;
import p139N8.Strings2;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: z8.f, reason: use source file name */
/* JADX INFO: compiled from: LockBasedStorageManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class LockBasedStorageManager implements StorageManager {

    /* JADX INFO: renamed from: d */
    public static final String f42523d = Strings2.m9039Z0(LockBasedStorageManager.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e */
    public static final StorageManager f42524e = new a("NO_LOCKS", f.f42533a, locks3.f42522b);

    /* JADX INFO: renamed from: a */
    public final locks4 f42525a;

    /* JADX INFO: renamed from: b */
    public final f f42526b;

    /* JADX INFO: renamed from: c */
    public final String f42527c;

    /* JADX INFO: renamed from: z8.f$a */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class a extends LockBasedStorageManager {
        public a(String str, f fVar, locks4 locks4Var) {
            super(str, fVar, locks4Var, null);
        }

        /* JADX INFO: renamed from: j */
        public static /* synthetic */ void m40856j(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 1 ? 3 : 2];
            if (i10 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i10 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p553z8.LockBasedStorageManager
        /* JADX INFO: renamed from: p */
        public <K, V> o<V> mo40855p(String str, K k10) {
            if (str == null) {
                m40856j(0);
            }
            o<V> oVarM40880a = o.m40880a();
            if (oVarM40880a == null) {
                m40856j(1);
            }
            return oVarM40880a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: z8.f$b */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public class b<T> extends j<T> {

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Object f42528k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LockBasedStorageManager lockBasedStorageManager, InterfaceC10177a interfaceC10177a, Object obj) {
            super(lockBasedStorageManager, interfaceC10177a);
            this.f42528k = obj;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m40857a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // p553z8.LockBasedStorageManager.h
        /* JADX INFO: renamed from: c */
        public o<T> mo40858c(boolean z9) {
            o<T> oVarM40881d = o.m40881d(this.f42528k);
            if (oVarM40881d == null) {
                m40857a(0);
            }
            return oVarM40881d;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: z8.f$c */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public class c<T> extends k<T> {

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function1 f42530l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Function1 f42531m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LockBasedStorageManager lockBasedStorageManager, InterfaceC10177a interfaceC10177a, Function1 function1, Function1 function2) {
            super(lockBasedStorageManager, interfaceC10177a);
            this.f42530l = function1;
            this.f42531m = function2;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m40859a(int i10) {
            String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i10 != 2 ? 2 : 3];
            if (i10 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i10 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i10 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // p553z8.LockBasedStorageManager.h
        /* JADX INFO: renamed from: c */
        public o<T> mo40858c(boolean z9) {
            Function1 function1 = this.f42530l;
            if (function1 == null) {
                o<T> oVarMo40858c = super.mo40858c(z9);
                if (oVarMo40858c == null) {
                    m40859a(0);
                }
                return oVarMo40858c;
            }
            o<T> oVarM40881d = o.m40881d(function1.invoke(Boolean.valueOf(z9)));
            if (oVarM40881d == null) {
                m40859a(1);
            }
            return oVarM40881d;
        }

        @Override // p553z8.LockBasedStorageManager.i
        /* JADX INFO: renamed from: d */
        public void mo40860d(T t10) {
            if (t10 == null) {
                m40859a(2);
            }
            this.f42531m.invoke(t10);
        }
    }

    /* JADX INFO: renamed from: z8.f$d */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class d<K, V> extends e<K, V> implements storage<K, V> {
        public /* synthetic */ d(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, a aVar) {
            this(lockBasedStorageManager, concurrentMap);
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m40861b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p553z8.LockBasedStorageManager.e, p553z8.storage
        /* JADX INFO: renamed from: a */
        public V mo40835a(K k10, InterfaceC10177a<? extends V> interfaceC10177a) {
            if (interfaceC10177a == null) {
                m40861b(2);
            }
            V v10 = (V) super.mo40835a(k10, interfaceC10177a);
            if (v10 == null) {
                m40861b(3);
            }
            return v10;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, null);
            if (lockBasedStorageManager == null) {
                m40861b(0);
            }
            if (concurrentMap == null) {
                m40861b(1);
            }
        }
    }

    /* JADX INFO: renamed from: z8.f$e */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class e<K, V> extends l<g<K, V>, V> implements storage2<K, V> {

        /* JADX INFO: renamed from: z8.f$e$a */
        /* JADX INFO: compiled from: LockBasedStorageManager.java */
        public class a implements Function1<g<K, V>, V> {
            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public V invoke(g<K, V> gVar) {
                return (V) gVar.f42535b.invoke();
            }
        }

        public /* synthetic */ e(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap concurrentMap, a aVar) {
            this(lockBasedStorageManager, concurrentMap);
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m40862b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i10 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: a */
        public V mo40835a(K k10, InterfaceC10177a<? extends V> interfaceC10177a) {
            if (interfaceC10177a == null) {
                m40862b(2);
            }
            return invoke(new g(k10, interfaceC10177a));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap<g<K, V>, Object> concurrentMap) {
            super(lockBasedStorageManager, concurrentMap, new a());
            if (lockBasedStorageManager == null) {
                m40862b(0);
            }
            if (concurrentMap == null) {
                m40862b(1);
            }
        }
    }

    /* JADX INFO: renamed from: z8.f$f */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public interface f {

        /* JADX INFO: renamed from: a */
        public static final f f42533a = new a();

        /* JADX INFO: renamed from: z8.f$f$a */
        /* JADX INFO: compiled from: LockBasedStorageManager.java */
        public static class a implements f {
            /* JADX INFO: renamed from: b */
            public static /* synthetic */ void m40865b(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // p553z8.LockBasedStorageManager.f
            /* JADX INFO: renamed from: a */
            public RuntimeException mo40864a(Throwable th) {
                if (th == null) {
                    m40865b(0);
                }
                throw exceptionUtils.m7246b(th);
            }
        }

        /* JADX INFO: renamed from: a */
        RuntimeException mo40864a(Throwable th);
    }

    /* JADX INFO: renamed from: z8.f$g */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class g<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f42534a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC10177a<? extends V> f42535b;

        public g(K k10, InterfaceC10177a<? extends V> interfaceC10177a) {
            this.f42534a = k10;
            this.f42535b = interfaceC10177a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f42534a.equals(((g) obj).f42534a);
        }

        public int hashCode() {
            return this.f42534a.hashCode();
        }
    }

    /* JADX INFO: renamed from: z8.f$i */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static abstract class i<T> extends h<T> {

        /* JADX INFO: renamed from: k */
        public volatile SingleThreadValue<T> f42539k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(LockBasedStorageManager lockBasedStorageManager, InterfaceC10177a<? extends T> interfaceC10177a) {
            super(lockBasedStorageManager, interfaceC10177a);
            if (lockBasedStorageManager == null) {
                m40870a(0);
            }
            if (interfaceC10177a == null) {
                m40870a(1);
            }
            this.f42539k = null;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m40870a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p553z8.LockBasedStorageManager.h
        /* JADX INFO: renamed from: b */
        public final void mo40868b(T t10) {
            this.f42539k = new SingleThreadValue<>(t10);
            try {
                mo40860d(t10);
            } finally {
                this.f42539k = null;
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract void mo40860d(T t10);

        @Override // p553z8.LockBasedStorageManager.h, p488t7.InterfaceC10177a
        public T invoke() {
            SingleThreadValue<T> singleThreadValue = this.f42539k;
            return (singleThreadValue == null || !singleThreadValue.m40887b()) ? (T) super.invoke() : singleThreadValue.m40886a();
        }
    }

    /* JADX INFO: renamed from: z8.f$j */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class j<T> extends h<T> implements storage5<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(LockBasedStorageManager lockBasedStorageManager, InterfaceC10177a<? extends T> interfaceC10177a) {
            super(lockBasedStorageManager, interfaceC10177a);
            if (lockBasedStorageManager == null) {
                m40871a(0);
            }
            if (interfaceC10177a == null) {
                m40871a(1);
            }
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m40871a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p553z8.LockBasedStorageManager.h, p488t7.InterfaceC10177a
        public T invoke() {
            T t10 = (T) super.invoke();
            if (t10 == null) {
                m40871a(2);
            }
            return t10;
        }
    }

    /* JADX INFO: renamed from: z8.f$k */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static abstract class k<T> extends i<T> implements storage5<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(LockBasedStorageManager lockBasedStorageManager, InterfaceC10177a<? extends T> interfaceC10177a) {
            super(lockBasedStorageManager, interfaceC10177a);
            if (lockBasedStorageManager == null) {
                m40872a(0);
            }
            if (interfaceC10177a == null) {
                m40872a(1);
            }
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m40872a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p553z8.LockBasedStorageManager.i, p553z8.LockBasedStorageManager.h, p488t7.InterfaceC10177a
        public T invoke() {
            T t10 = (T) super.invoke();
            if (t10 == null) {
                m40872a(2);
            }
            return t10;
        }
    }

    /* JADX INFO: renamed from: z8.f$l */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class l<K, V> implements storage4<K, V> {

        /* JADX INFO: renamed from: e */
        public final LockBasedStorageManager f42540e;

        /* JADX INFO: renamed from: i */
        public final ConcurrentMap<K, Object> f42541i;

        /* JADX INFO: renamed from: j */
        public final Function1<? super K, ? extends V> f42542j;

        public l(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap<K, Object> concurrentMap, Function1<? super K, ? extends V> function1) {
            if (lockBasedStorageManager == null) {
                m40873b(0);
            }
            if (concurrentMap == null) {
                m40873b(1);
            }
            if (function1 == null) {
                m40873b(2);
            }
            this.f42540e = lockBasedStorageManager;
            this.f42541i = concurrentMap;
            this.f42542j = function1;
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m40873b(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: c */
        public final AssertionError m40874c(K k10, Object obj) {
            return (AssertionError) LockBasedStorageManager.m40843q(new AssertionError("Inconsistent key detected. " + n.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k10 + " under " + this.f42540e));
        }

        /* JADX INFO: renamed from: d */
        public final AssertionError m40875d(K k10, Object obj) {
            AssertionError assertionError = (AssertionError) LockBasedStorageManager.m40843q(new AssertionError("Race condition detected on input " + k10 + ". Old value is " + obj + " under " + this.f42540e));
            if (assertionError == null) {
                m40873b(4);
            }
            return assertionError;
        }

        /* JADX INFO: renamed from: e */
        public o<V> m40876e(K k10, boolean z9) {
            o<V> oVarMo40855p = this.f42540e.mo40855p("", k10);
            if (oVarMo40855p == null) {
                m40873b(3);
            }
            return oVarMo40855p;
        }

        /* JADX INFO: renamed from: f */
        public final AssertionError m40877f(K k10, Throwable th) {
            return (AssertionError) LockBasedStorageManager.m40843q(new AssertionError("Unable to remove " + k10 + " under " + this.f42540e, th));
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
        @Override // p568kotlin.jvm.functions.Function1
        public V invoke(K k10) {
            AssertionError assertionErrorM40875d;
            V vInvoke;
            Object objPut;
            V vM40882b;
            o<V> oVarM40876e;
            Object obj = this.f42541i.get(k10);
            if (obj != null && obj != n.COMPUTING) {
                return (V) WrappedValues.m7271d(obj);
            }
            this.f42540e.f42525a.mo40836b();
            try {
                Object obj2 = this.f42541i.get(k10);
                n nVar = n.COMPUTING;
                if (obj2 == nVar) {
                    obj2 = n.RECURSION_WAS_DETECTED;
                    o<V> oVarM40876e2 = m40876e(k10, true);
                    if (!oVarM40876e2.m40883c()) {
                        vM40882b = oVarM40876e2.m40882b();
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarM40876e = m40876e(k10, false);
                        if (!oVarM40876e.m40883c()) {
                            vM40882b = oVarM40876e.m40882b();
                        } else {
                            if (obj2 != null) {
                                assertionErrorM40875d = null;
                                try {
                                    this.f42541i.put(k10, nVar);
                                    vInvoke = this.f42542j.invoke(k10);
                                    objPut = this.f42541i.put(k10, WrappedValues.m7269b(vInvoke));
                                    if (objPut == nVar) {
                                        this.f42540e.f42525a.mo40837a();
                                        return vInvoke;
                                    }
                                    assertionErrorM40875d = m40875d(k10, objPut);
                                    throw assertionErrorM40875d;
                                } catch (Throwable th) {
                                    if (exceptionUtils.m7245a(th)) {
                                        try {
                                            Object objRemove = this.f42541i.remove(k10);
                                            if (objRemove != n.COMPUTING) {
                                                throw m40874c(k10, objRemove);
                                            }
                                            throw th;
                                        } catch (Throwable th2) {
                                            throw m40877f(k10, th2);
                                        }
                                    }
                                    if (th != assertionErrorM40875d) {
                                        Object objPut2 = this.f42541i.put(k10, WrappedValues.m7270c(th));
                                        if (objPut2 != n.COMPUTING) {
                                            throw m40875d(k10, objPut2);
                                        }
                                        throw this.f42540e.f42526b.mo40864a(th);
                                    }
                                    try {
                                        this.f42541i.remove(k10);
                                        throw this.f42540e.f42526b.mo40864a(th);
                                    } catch (Throwable th3) {
                                        throw m40877f(k10, th3);
                                    }
                                }
                                this.f42540e.f42525a.mo40837a();
                                throw th;
                            }
                            vM40882b = (V) WrappedValues.m7271d(obj2);
                        }
                    } else {
                        if (obj2 != null) {
                            assertionErrorM40875d = null;
                            this.f42541i.put(k10, nVar);
                            vInvoke = this.f42542j.invoke(k10);
                            objPut = this.f42541i.put(k10, WrappedValues.m7269b(vInvoke));
                            if (objPut == nVar) {
                                this.f42540e.f42525a.mo40837a();
                                return vInvoke;
                            }
                            assertionErrorM40875d = m40875d(k10, objPut);
                            throw assertionErrorM40875d;
                            this.f42540e.f42525a.mo40837a();
                            throw th;
                        }
                        vM40882b = (V) WrappedValues.m7271d(obj2);
                    }
                } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                    oVarM40876e = m40876e(k10, false);
                    if (!oVarM40876e.m40883c()) {
                        vM40882b = oVarM40876e.m40882b();
                    } else {
                        if (obj2 != null) {
                            assertionErrorM40875d = null;
                            this.f42541i.put(k10, nVar);
                            vInvoke = this.f42542j.invoke(k10);
                            objPut = this.f42541i.put(k10, WrappedValues.m7269b(vInvoke));
                            if (objPut == nVar) {
                                this.f42540e.f42525a.mo40837a();
                                return vInvoke;
                            }
                            assertionErrorM40875d = m40875d(k10, objPut);
                            throw assertionErrorM40875d;
                            this.f42540e.f42525a.mo40837a();
                            throw th;
                        }
                        vM40882b = (V) WrappedValues.m7271d(obj2);
                    }
                } else {
                    if (obj2 != null) {
                        assertionErrorM40875d = null;
                        this.f42541i.put(k10, nVar);
                        vInvoke = this.f42542j.invoke(k10);
                        objPut = this.f42541i.put(k10, WrappedValues.m7269b(vInvoke));
                        if (objPut == nVar) {
                            this.f42540e.f42525a.mo40837a();
                            return vInvoke;
                        }
                        assertionErrorM40875d = m40875d(k10, objPut);
                        throw assertionErrorM40875d;
                        this.f42540e.f42525a.mo40837a();
                        throw th;
                    }
                    vM40882b = (V) WrappedValues.m7271d(obj2);
                }
                this.f42540e.f42525a.mo40837a();
                return vM40882b;
            } catch (Throwable th4) {
                this.f42540e.f42525a.mo40837a();
                throw th4;
            }
        }

        @Override // p553z8.storage4
        /* JADX INFO: renamed from: n */
        public boolean mo40878n(K k10) {
            Object obj = this.f42541i.get(k10);
            return (obj == null || obj == n.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: renamed from: z8.f$m */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class m<K, V> extends l<K, V> implements storage3<K, V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(LockBasedStorageManager lockBasedStorageManager, ConcurrentMap<K, Object> concurrentMap, Function1<? super K, ? extends V> function1) {
            super(lockBasedStorageManager, concurrentMap, function1);
            if (lockBasedStorageManager == null) {
                m40879b(0);
            }
            if (concurrentMap == null) {
                m40879b(1);
            }
            if (function1 == null) {
                m40879b(2);
            }
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m40879b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p553z8.LockBasedStorageManager.l, p568kotlin.jvm.functions.Function1
        public V invoke(K k10) {
            V v10 = (V) super.invoke(k10);
            if (v10 == null) {
                m40879b(3);
            }
            return v10;
        }
    }

    /* JADX INFO: renamed from: z8.f$n */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* JADX INFO: renamed from: z8.f$o */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class o<T> {

        /* JADX INFO: renamed from: a */
        public final T f42543a;

        /* JADX INFO: renamed from: b */
        public final boolean f42544b;

        public o(T t10, boolean z9) {
            this.f42543a = t10;
            this.f42544b = z9;
        }

        /* JADX INFO: renamed from: a */
        public static <T> o<T> m40880a() {
            return new o<>(null, true);
        }

        /* JADX INFO: renamed from: d */
        public static <T> o<T> m40881d(T t10) {
            return new o<>(t10, false);
        }

        /* JADX INFO: renamed from: b */
        public T m40882b() {
            return this.f42543a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m40883c() {
            return this.f42544b;
        }

        public String toString() {
            return m40883c() ? "FALL_THROUGH" : String.valueOf(this.f42543a);
        }
    }

    public /* synthetic */ LockBasedStorageManager(String str, f fVar, locks4 locks4Var, a aVar) {
        this(str, fVar, locks4Var);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX INFO: renamed from: j */
    private static /* synthetic */ void m40839j(int i10) {
        String str = (i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? 2 : 3];
        if (i10 == 1 || i10 == 3 || i10 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i10 != 6) {
            switch (i10) {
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
        if (i10 == 10 || i10 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i10 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i10 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i10) {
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
        if (i10 != 10 && i10 != 13 && i10 != 20 && i10 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: m */
    public static <K> ConcurrentMap<K, Object> m40842m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: renamed from: q */
    public static <T extends Throwable> T m40843q(T t10) {
        if (t10 == null) {
            m40839j(36);
        }
        StackTraceElement[] stackTrace = t10.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            if (!stackTrace[i10].getClassName().startsWith(f42523d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i10, length);
                t10.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
                return t10;
            }
            i10++;
        }
        i10 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i10, length);
        t10.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
        return t10;
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: a */
    public <T> storage6<T> mo40844a(InterfaceC10177a<? extends T> interfaceC10177a) {
        if (interfaceC10177a == null) {
            m40839j(30);
        }
        return new h(this, interfaceC10177a);
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: b */
    public <K, V> storage2<K, V> mo40845b() {
        return new e(this, m40842m(), null);
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: c */
    public <T> storage5<T> mo40846c(InterfaceC10177a<? extends T> interfaceC10177a, Function1<? super Boolean, ? extends T> function1, Function1<? super T, Unit> function2) {
        if (interfaceC10177a == null) {
            m40839j(28);
        }
        if (function2 == null) {
            m40839j(29);
        }
        return new c(this, interfaceC10177a, function1, function2);
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: d */
    public <K, V> storage<K, V> mo40847d() {
        return new d(this, m40842m(), null);
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: e */
    public <T> T mo40848e(InterfaceC10177a<? extends T> interfaceC10177a) {
        if (interfaceC10177a == null) {
            m40839j(34);
        }
        this.f42525a.mo40836b();
        try {
            T tInvoke = interfaceC10177a.invoke();
            this.f42525a.mo40837a();
            return tInvoke;
        } catch (Throwable th) {
            try {
                throw this.f42526b.mo40864a(th);
            } catch (Throwable th2) {
                this.f42525a.mo40837a();
                throw th2;
            }
        }
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: f */
    public <T> storage5<T> mo40849f(InterfaceC10177a<? extends T> interfaceC10177a) {
        if (interfaceC10177a == null) {
            m40839j(23);
        }
        return new j(this, interfaceC10177a);
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: g */
    public <T> storage5<T> mo40850g(InterfaceC10177a<? extends T> interfaceC10177a, T t10) {
        if (interfaceC10177a == null) {
            m40839j(26);
        }
        if (t10 == null) {
            m40839j(27);
        }
        return new b(this, interfaceC10177a, t10);
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: h */
    public <K, V> storage3<K, V> mo40851h(Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            m40839j(9);
        }
        storage3<K, V> storage3VarM40853n = m40853n(function1, m40842m());
        if (storage3VarM40853n == null) {
            m40839j(10);
        }
        return storage3VarM40853n;
    }

    @Override // p553z8.StorageManager
    /* JADX INFO: renamed from: i */
    public <K, V> storage4<K, V> mo40852i(Function1<? super K, ? extends V> function1) {
        if (function1 == null) {
            m40839j(19);
        }
        storage4<K, V> storage4VarM40854o = m40854o(function1, m40842m());
        if (storage4VarM40854o == null) {
            m40839j(20);
        }
        return storage4VarM40854o;
    }

    /* JADX INFO: renamed from: n */
    public <K, V> storage3<K, V> m40853n(Function1<? super K, ? extends V> function1, ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            m40839j(14);
        }
        if (concurrentMap == null) {
            m40839j(15);
        }
        return new m(this, concurrentMap, function1);
    }

    /* JADX INFO: renamed from: o */
    public <K, V> storage4<K, V> m40854o(Function1<? super K, ? extends V> function1, ConcurrentMap<K, Object> concurrentMap) {
        if (function1 == null) {
            m40839j(21);
        }
        if (concurrentMap == null) {
            m40839j(22);
        }
        return new l(this, concurrentMap, function1);
    }

    /* JADX INFO: renamed from: p */
    public <K, V> o<V> mo40855p(String str, K k10) {
        String str2;
        if (str == null) {
            m40839j(35);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Recursion detected ");
        sb.append(str);
        if (k10 == null) {
            str2 = "";
        } else {
            str2 = "on input: " + k10;
        }
        sb.append(str2);
        sb.append(" under ");
        sb.append(this);
        throw ((AssertionError) m40843q(new AssertionError(sb.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f42527c + ")";
    }

    public LockBasedStorageManager(String str, f fVar, locks4 locks4Var) {
        if (str == null) {
            m40839j(4);
        }
        if (fVar == null) {
            m40839j(5);
        }
        if (locks4Var == null) {
            m40839j(6);
        }
        this.f42525a = locks4Var;
        this.f42526b = fVar;
        this.f42527c = str;
    }

    public LockBasedStorageManager(String str) {
        this(str, (Runnable) null, (Function1<InterruptedException, Unit>) null);
    }

    public LockBasedStorageManager(String str, Runnable runnable, Function1<InterruptedException, Unit> function1) {
        this(str, f.f42533a, locks4.f42545a.m40885a(runnable, function1));
    }

    /* JADX INFO: renamed from: z8.f$h */
    /* JADX INFO: compiled from: LockBasedStorageManager.java */
    public static class h<T> implements storage6<T> {

        /* JADX INFO: renamed from: e */
        public final LockBasedStorageManager f42536e;

        /* JADX INFO: renamed from: i */
        public final InterfaceC10177a<? extends T> f42537i;

        /* JADX INFO: renamed from: j */
        public volatile Object f42538j;

        public h(LockBasedStorageManager lockBasedStorageManager, InterfaceC10177a<? extends T> interfaceC10177a) {
            if (lockBasedStorageManager == null) {
                m40867a(0);
            }
            if (interfaceC10177a == null) {
                m40867a(1);
            }
            this.f42538j = n.NOT_COMPUTED;
            this.f42536e = lockBasedStorageManager;
            this.f42537i = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m40867a(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i10 != 2 && i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: c */
        public o<T> mo40858c(boolean z9) {
            o<T> oVarMo40855p = this.f42536e.mo40855p("in a lazy value", null);
            if (oVarMo40855p == null) {
                m40867a(2);
            }
            return oVarMo40855p;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // p488t7.InterfaceC10177a
        public T invoke() {
            T tInvoke;
            o<T> oVarMo40858c;
            Object obj = this.f42538j;
            if (!(obj instanceof n)) {
                return (T) WrappedValues.m7273f(obj);
            }
            this.f42536e.f42525a.mo40836b();
            try {
                Object obj2 = this.f42538j;
                if (obj2 instanceof n) {
                    n nVar = n.COMPUTING;
                    if (obj2 == nVar) {
                        this.f42538j = n.RECURSION_WAS_DETECTED;
                        o<T> oVarMo40858c2 = mo40858c(true);
                        if (!oVarMo40858c2.m40883c()) {
                            tInvoke = oVarMo40858c2.m40882b();
                        } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                            oVarMo40858c = mo40858c(false);
                            if (oVarMo40858c.m40883c()) {
                                this.f42538j = nVar;
                                try {
                                    tInvoke = this.f42537i.invoke();
                                    mo40868b(tInvoke);
                                    this.f42538j = tInvoke;
                                } catch (Throwable th) {
                                    if (exceptionUtils.m7245a(th)) {
                                        this.f42538j = n.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.f42538j == n.COMPUTING) {
                                        this.f42538j = WrappedValues.m7270c(th);
                                    }
                                    throw this.f42536e.f42526b.mo40864a(th);
                                }
                            } else {
                                tInvoke = oVarMo40858c.m40882b();
                            }
                        } else {
                            this.f42538j = nVar;
                            tInvoke = this.f42537i.invoke();
                            mo40868b(tInvoke);
                            this.f42538j = tInvoke;
                        }
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarMo40858c = mo40858c(false);
                        if (oVarMo40858c.m40883c()) {
                            tInvoke = oVarMo40858c.m40882b();
                        } else {
                            this.f42538j = nVar;
                            tInvoke = this.f42537i.invoke();
                            mo40868b(tInvoke);
                            this.f42538j = tInvoke;
                        }
                    } else {
                        this.f42538j = nVar;
                        tInvoke = this.f42537i.invoke();
                        mo40868b(tInvoke);
                        this.f42538j = tInvoke;
                    }
                } else {
                    tInvoke = (T) WrappedValues.m7273f(obj2);
                }
                this.f42536e.f42525a.mo40837a();
                return tInvoke;
            } catch (Throwable th2) {
                this.f42536e.f42525a.mo40837a();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: k */
        public boolean m40869k() {
            return (this.f42538j == n.NOT_COMPUTED || this.f42538j == n.COMPUTING) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        public void mo40868b(T t10) {
        }
    }
}
