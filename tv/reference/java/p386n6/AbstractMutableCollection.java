package p386n6;

import java.util.AbstractCollection;
import java.util.Collection;
import p025C6.KMarkers2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: n6.d, reason: use source file name */
/* JADX INFO: compiled from: AbstractMutableCollection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Ln6/d;", "E", "", "Ljava/util/AbstractCollection;", "<init>", "()V", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractMutableCollection<E> extends AbstractCollection<E> implements Collection<E>, KMarkers2 {
    /* JADX INFO: renamed from: a */
    public abstract int mo22055a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return mo22055a();
    }
}
