package p143P7;

import java.util.Iterator;
import p025C6.KMarkers;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: P7.a, reason: use source file name */
/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ArrayMapOwner<K, V> implements Iterable<V>, KMarkers {

    /* JADX INFO: renamed from: P7.a$a */
    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static abstract class a<K, V, T extends V> {

        /* JADX INFO: renamed from: a */
        public final int f4477a;

        public a(int i9) {
            this.f4477a = i9;
        }

        /* JADX INFO: renamed from: c */
        public final T m5262c(ArrayMapOwner<K, V> thisRef) {
            Intrinsics.m19859f(thisRef, "thisRef");
            return thisRef.mo5259a().get(this.f4477a);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract ArrayMap2<V> mo5259a();

    /* JADX INFO: renamed from: b */
    public abstract ArrayMapOwner3<K, V> mo2631b();

    /* JADX INFO: renamed from: c */
    public abstract void mo5260c(String str, V v9);

    /* JADX INFO: renamed from: d */
    public final void m5261d(KClass<? extends K> tClass, V value) {
        Intrinsics.m19859f(tClass, "tClass");
        Intrinsics.m19859f(value, "value");
        String strMo3858b = tClass.mo3858b();
        Intrinsics.m19856c(strMo3858b);
        mo5260c(strMo3858b, value);
    }

    public final boolean isEmpty() {
        return mo5259a().mo5265a() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<V> iterator() {
        return mo5259a().iterator();
    }
}
