package p520b8;

import p243a8.SharedFlow3;
import p243a8.StateFlow2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: b8.u, reason: use source file name */
/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m19802d2 = {"Lb8/u;", "La8/w;", "", "La8/t;", "delta", "", "W", "(I)Z", "V", "()Ljava/lang/Integer;", "value", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class AbstractSharedFlow4 extends SharedFlow3<Integer> implements StateFlow2<Integer> {
    @Override // p243a8.StateFlow2
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(m8949I().intValue());
        }
        return numValueOf;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m10100W(int delta) {
        boolean zMo8928a;
        synchronized (this) {
            zMo8928a = mo8928a(Integer.valueOf(m8949I().intValue() + delta));
        }
        return zMo8928a;
    }
}
