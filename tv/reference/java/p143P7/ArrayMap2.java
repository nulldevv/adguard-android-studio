package p143P7;

import java.util.Iterator;
import p025C6.KMarkers;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: P7.c, reason: use source file name */
/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ArrayMap2<T> implements Iterable<T>, KMarkers {
    public ArrayMap2() {
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo5265a();

    /* JADX INFO: renamed from: b */
    public abstract void mo5266b(int i9, T t9);

    public abstract T get(int i9);

    @Override // java.lang.Iterable
    public abstract Iterator<T> iterator();

    public /* synthetic */ ArrayMap2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
