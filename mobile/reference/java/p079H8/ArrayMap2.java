package p079H8;

import java.util.Iterator;
import p499u7.KMarkers;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: H8.c, reason: use source file name */
/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ArrayMap2<T> implements Iterable<T>, KMarkers {
    public ArrayMap2() {
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo4468a();

    /* JADX INFO: renamed from: b */
    public abstract void mo4469b(int i10, T t10);

    public abstract T get(int i10);

    @Override // java.lang.Iterable
    public abstract Iterator<T> iterator();

    public /* synthetic */ ArrayMap2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
