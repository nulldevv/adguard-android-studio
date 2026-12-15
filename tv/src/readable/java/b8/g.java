package b8;

import Z7.a;
import m6.E;
import s6.b;

/** ChannelFlow.kt */
@kotlin.Metadata(
    d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"},
    d2 = {"Lb8/g;", "T", "Lb8/f;", "La8/e;", "flow", "Lr6/g;", "context", "", "capacity", "LZ7/a;", "onBufferOverflow", "<init>", "(La8/e;Lr6/g;ILZ7/a;)V", "Lb8/d;", "f", "(Lr6/g;ILZ7/a;)Lb8/d;", "La8/f;", "collector", "Lm6/E;", "m", "(La8/f;Lr6/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public final class g extends f {
    public g(a8.e flow, r6.g context, int capacity, a onBufferOverflow) {
        super(flow, context, capacity, onBufferOverflow);
    }

    public g(a8.e value, r6.g value2, int number, a value3, int number2, kotlin.jvm.internal.h value4) {
        this(value, (r6.g)((number2 & 2) != 0 ? r6.h.e : value2), ((number2 & 4) != 0 ? -3 : number), ((number2 & 8) != 0 ? a.SUSPEND : value3));
    }

    public d f(r6.g context, int capacity, a onBufferOverflow) {
        return new g(super.k, context, capacity, onBufferOverflow);
    }

    public Object m(a8.f value, r6.d value2) {
        Object value3 = super.k.collect(value, value2);
        return value3 == b.d() ? value3 : E.a;
    }
}
