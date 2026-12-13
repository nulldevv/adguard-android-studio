package p079H8;

import java.util.Iterator;
import p499u7.KMarkers;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: H8.a, reason: use source file name */
/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ArrayMapOwner<K, V> implements Iterable<V>, KMarkers {

    /* JADX INFO: renamed from: H8.a$a */
    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static abstract class a<K, V, T extends V> {

        /* JADX INFO: renamed from: a */
        public final int f3279a;

        public a(int i10) {
            this.f3279a = i10;
        }

        /* JADX INFO: renamed from: c */
        public final T m4465c(ArrayMapOwner<K, V> thisRef) {
            Intrinsics3.m34267g(thisRef, "thisRef");
            return thisRef.mo4462a().get(this.f3279a);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract ArrayMap2<V> mo4462a();

    /* JADX INFO: renamed from: b */
    public abstract ArrayMapOwner3<K, V> mo402b();

    /* JADX INFO: renamed from: c */
    public abstract void mo4463c(String str, V v10);

    /* JADX INFO: renamed from: d */
    public final void m4464d(KClass<? extends K> tClass, V value) {
        Intrinsics3.m34267g(tClass, "tClass");
        Intrinsics3.m34267g(value, "value");
        String strMo2015d = tClass.mo2015d();
        Intrinsics3.m34264d(strMo2015d);
        mo4463c(strMo2015d, value);
    }

    public final boolean isEmpty() {
        return mo4462a().mo4468a() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<V> iterator() {
        return mo4462a().iterator();
    }
}
