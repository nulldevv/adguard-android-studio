package p079H8;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: H8.s, reason: use source file name */
/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ArrayMapOwner3<K, V> {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<String, Integer> f3376a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f3377b = new AtomicInteger(0);

    /* JADX INFO: renamed from: H8.s$a */
    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static final class a extends Lambda implements Function1<String, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayMapOwner3<K, V> f3378e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayMapOwner3<K, V> arrayMapOwner3) {
            super(1);
            this.f3378e = arrayMapOwner3;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Integer.valueOf(this.f3378e.f3377b.getAndIncrement());
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo409b(ConcurrentHashMap<String, Integer> concurrentHashMap, String str, Function1<? super String, Integer> function1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final <T extends V, KK extends K> ArrayMapOwner2<K, V, T> m4500c(KClass<KK> kClass) {
        Intrinsics3.m34267g(kClass, "kClass");
        return new ArrayMapOwner2<>(m4502e(kClass));
    }

    /* JADX INFO: renamed from: d */
    public final int m4501d(String keyQualifiedName) {
        Intrinsics3.m34267g(keyQualifiedName, "keyQualifiedName");
        return mo409b(this.f3376a, keyQualifiedName, new a(this));
    }

    /* JADX INFO: renamed from: e */
    public final <T extends K> int m4502e(KClass<T> kClass) {
        Intrinsics3.m34267g(kClass, "kClass");
        String strMo2015d = kClass.mo2015d();
        Intrinsics3.m34264d(strMo2015d);
        return m4501d(strMo2015d);
    }

    /* JADX INFO: renamed from: f */
    public final Collection<Integer> m4503f() {
        Collection<Integer> collectionValues = this.f3376a.values();
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
