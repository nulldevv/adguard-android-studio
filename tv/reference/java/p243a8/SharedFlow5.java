package p243a8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p376m6.Unit;
import p426r6.Continuation;
import p520b8.AbstractSharedFlow3;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.v, reason: use source file name */
/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"La8/v;", "Lb8/c;", "La8/t;", "<init>", "()V", "flow", "", "c", "(La8/t;)Z", "", "Lr6/d;", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(La8/t;)[Lr6/d;", "", "a", "J", "index", "b", "Lr6/d;", "cont", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class SharedFlow5 extends AbstractSharedFlow3<SharedFlow3<?>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long index = -1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Continuation<? super Unit> cont;

    @Override // p520b8.AbstractSharedFlow3
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo8976a(SharedFlow3<?> flow) {
        if (this.index >= 0) {
            return false;
        }
        this.index = flow.m8961U();
        return true;
    }

    @Override // p520b8.AbstractSharedFlow3
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Continuation<Unit>[] mo8977b(SharedFlow3<?> flow) {
        long j9 = this.index;
        this.index = -1L;
        this.cont = null;
        return flow.m8960T(j9);
    }
}
