package p143P7;

import p043E6.Interfaces;
import p079I6.KProperty4;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.n, reason: use source file name */
/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayMapOwner2<K, V, T extends V> extends ArrayMapOwner.a<K, V, T> implements Interfaces<ArrayMapOwner<K, V>, V> {
    public ArrayMapOwner2(int i9) {
        super(i9);
    }

    @Override // p043E6.Interfaces
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T mo1189a(ArrayMapOwner<K, V> thisRef, KProperty4<?> property) {
        Intrinsics.m19859f(thisRef, "thisRef");
        Intrinsics.m19859f(property, "property");
        return m5262c(thisRef);
    }
}
