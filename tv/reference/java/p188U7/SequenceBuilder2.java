package p188U7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Iterator;
import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: U7.j, reason: use source file name */
/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LU7/j;", "T", "", "<init>", "()V", "value", "Lm6/E;", "a", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "", "iterator", "e", "(Ljava/util/Iterator;Lr6/d;)Ljava/lang/Object;", "LU7/h;", "sequence", DateTokenConverter.CONVERTER_KEY, "(LU7/h;Lr6/d;)Ljava/lang/Object;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class SequenceBuilder2<T> {
    /* JADX INFO: renamed from: a */
    public abstract Object mo6863a(T t9, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: d */
    public final Object m6868d(Sequence2<? extends T> sequence2, Continuation<? super Unit> continuation) {
        Object objMo6864e = mo6864e(sequence2.iterator(), continuation);
        return objMo6864e == Intrinsics3.m23916d() ? objMo6864e : Unit.f18551a;
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo6864e(Iterator<? extends T> it, Continuation<? super Unit> continuation);
}
