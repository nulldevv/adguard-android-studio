package p334f7;

import java.util.AbstractList;
import java.util.List;
import p499u7.KMarkers4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: f7.e, reason: use source file name */
/* JADX INFO: compiled from: AbstractMutableList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lf7/e;", "E", "", "Ljava/util/AbstractList;", "<init>", "()V", "", "index", "b", "(I)Ljava/lang/Object;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractMutableList<E> extends AbstractList<E> implements List<E>, KMarkers4 {
    /* JADX INFO: renamed from: a */
    public abstract int mo2974a();

    /* JADX INFO: renamed from: b */
    public abstract E mo2975b(int index);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i10) {
        return mo2975b(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo2974a();
    }
}
