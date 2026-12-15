package T8;

import R8.a;
import S8.e;
import e7.E;
import k7.b;

/** ChannelFlow.kt */
@kotlin.Metadata(
    d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"},
    d2 = {"LT8/g;", "T", "LT8/f;", "LS8/e;", "flow", "Lj7/g;", "context", "", "capacity", "LR8/a;", "onBufferOverflow", "<init>", "(LS8/e;Lj7/g;ILR8/a;)V", "LT8/d;", "f", "(Lj7/g;ILR8/a;)LT8/d;", "LS8/f;", "collector", "Le7/E;", "m", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public final class g extends f {
    public g(e flow, j7.g context, int capacity, a onBufferOverflow) {
        super(flow, context, capacity, onBufferOverflow);
    }

    public g(e value, j7.g value2, int number, a value3, int number2, kotlin.jvm.internal.h value4) {
        this(value, (j7.g)((number2 & 2) != 0 ? j7.h.e : value2), ((number2 & 4) != 0 ? -3 : number), ((number2 & 8) != 0 ? a.SUSPEND : value3));
    }

    public d f(j7.g context, int capacity, a onBufferOverflow) {
        return new g(super.k, context, capacity, onBufferOverflow);
    }

    public Object m(S8.f value, j7.d value2) {
        Object value3 = super.k.collect(value, value2);
        return value3 == b.d() ? value3 : E.a;
    }
}
