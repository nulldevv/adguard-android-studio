package p386n6;

import java.util.Iterator;
import p025C6.KMarkers;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: n6.p, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveIterators.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\f\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Ln6/p;", "", "", "<init>", "()V", "a", "()C", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class PrimitiveIterators4 implements Iterator<Character>, KMarkers {
    /* JADX INFO: renamed from: a */
    public abstract char mo2237a();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Character next() {
        return Character.valueOf(mo2237a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
