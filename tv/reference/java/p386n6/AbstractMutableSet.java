package p386n6;

import java.util.AbstractSet;
import java.util.Set;
import p025C6.KMarkers6;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: n6.f, reason: use source file name */
/* JADX INFO: compiled from: AbstractMutableSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Ln6/f;", "E", "", "Ljava/util/AbstractSet;", "<init>", "()V", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractMutableSet<E> extends AbstractSet<E> implements Set<E>, KMarkers6 {
    /* JADX INFO: renamed from: a */
    public abstract int mo22056a();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return mo22056a();
    }
}
