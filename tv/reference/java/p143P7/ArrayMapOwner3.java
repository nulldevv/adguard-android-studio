package p143P7;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: P7.s, reason: use source file name */
/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ArrayMapOwner3<K, V> {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<String, Integer> f4574a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f4575b = new AtomicInteger(0);

    /* JADX INFO: renamed from: P7.s$a */
    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static final class a extends Lambda implements Function1<String, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayMapOwner3<K, V> f4576e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayMapOwner3<K, V> arrayMapOwner3) {
            super(1);
            this.f4576e = arrayMapOwner3;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return Integer.valueOf(this.f4576e.f4575b.getAndIncrement());
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo2638b(ConcurrentHashMap<String, Integer> concurrentHashMap, String str, Function1<? super String, Integer> function1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final <T extends V, KK extends K> ArrayMapOwner2<K, V, T> m5296c(KClass<KK> kClass) {
        Intrinsics.m19859f(kClass, "kClass");
        return new ArrayMapOwner2<>(m5298e(kClass));
    }

    /* JADX INFO: renamed from: d */
    public final int m5297d(String keyQualifiedName) {
        Intrinsics.m19859f(keyQualifiedName, "keyQualifiedName");
        return mo2638b(this.f4574a, keyQualifiedName, new a(this));
    }

    /* JADX INFO: renamed from: e */
    public final <T extends K> int m5298e(KClass<T> kClass) {
        Intrinsics.m19859f(kClass, "kClass");
        String strMo3858b = kClass.mo3858b();
        Intrinsics.m19856c(strMo3858b);
        return m5297d(strMo3858b);
    }

    /* JADX INFO: renamed from: f */
    public final Collection<Integer> m5299f() {
        Collection<Integer> collectionValues = this.f4574a.values();
        Intrinsics.m19858e(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
