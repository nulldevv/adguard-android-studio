package p079H8;

import p008A7.KProperty4;
import p521w7.Interfaces;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.n, reason: use source file name */
/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayMapOwner2<K, V, T extends V> extends ArrayMapOwner.a<K, V, T> implements Interfaces<ArrayMapOwner<K, V>, V> {
    public ArrayMapOwner2(int i10) {
        super(i10);
    }

    @Override // p521w7.Interfaces
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T mo4486a(ArrayMapOwner<K, V> thisRef, KProperty4<?> property) {
        Intrinsics3.m34267g(thisRef, "thisRef");
        Intrinsics3.m34267g(property, "property");
        return m4465c(thisRef);
    }
}
