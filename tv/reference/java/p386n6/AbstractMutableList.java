package p386n6;

import java.util.AbstractList;
import java.util.List;
import p025C6.KMarkers4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: n6.e, reason: use source file name */
/* JADX INFO: compiled from: AbstractMutableList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Ln6/e;", "E", "", "Ljava/util/AbstractList;", "<init>", "()V", "", "index", "b", "(I)Ljava/lang/Object;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractMutableList<E> extends AbstractList<E> implements List<E>, KMarkers4 {
    /* JADX INFO: renamed from: a */
    public abstract int mo4175a();

    /* JADX INFO: renamed from: b */
    public abstract E mo4176b(int index);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i9) {
        return mo4176b(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo4175a();
    }
}
