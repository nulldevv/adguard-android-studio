package p189S8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p378j7.Continuation;
import p559T8.AbstractSharedFlow3;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: S8.v, reason: use source file name */
/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"LS8/v;", "LT8/c;", "LS8/t;", "<init>", "()V", "flow", "", "c", "(LS8/t;)Z", "", "Lj7/d;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(LS8/t;)[Lj7/d;", "", "a", "J", "index", "b", "Lj7/d;", "cont", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SharedFlow5 extends AbstractSharedFlow3<SharedFlow3<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long index = -1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Continuation<? super Unit> cont;

    @Override // p559T8.AbstractSharedFlow3
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo11105a(SharedFlow3<?> flow) {
        if (this.index >= 0) {
            return false;
        }
        this.index = flow.m11090U();
        return true;
    }

    @Override // p559T8.AbstractSharedFlow3
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Continuation<Unit>[] mo11106b(SharedFlow3<?> flow) {
        long j10 = this.index;
        this.index = -1L;
        this.cont = null;
        return flow.m11089T(j10);
    }
}
