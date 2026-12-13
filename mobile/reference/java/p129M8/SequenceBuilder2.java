package p129M8;

import java.util.Iterator;
import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: M8.j, reason: use source file name */
/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002B\t\b\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LM8/j;", "T", "", "<init>", "()V", "value", "Le7/E;", "a", "(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object;", "", "iterator", "c", "(Ljava/util/Iterator;Lj7/d;)Ljava/lang/Object;", "LM8/h;", "sequence", "b", "(LM8/h;Lj7/d;)Ljava/lang/Object;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SequenceBuilder2<T> {
    /* JADX INFO: renamed from: a */
    public abstract Object mo8173a(T t10, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: b */
    public final Object m8178b(Sequence2<? extends T> sequence2, Continuation<? super Unit> continuation) {
        Object objMo8174c = mo8174c(sequence2.iterator(), continuation);
        return objMo8174c == Intrinsics2.m33856d() ? objMo8174c : Unit.f31232a;
    }

    /* JADX INFO: renamed from: c */
    public abstract Object mo8174c(Iterator<? extends T> it, Continuation<? super Unit> continuation);
}
