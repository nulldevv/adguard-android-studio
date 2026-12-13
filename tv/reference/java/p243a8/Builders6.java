package p243a8;

import p376m6.Unit;
import p426r6.Continuation;
import p436s6.Intrinsics3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: a8.r, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B4\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR9\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m19802d2 = {"La8/r;", "T", "La8/a;", "Lkotlin/Function2;", "La8/f;", "Lr6/d;", "Lm6/E;", "", "block", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "collector", "c", "(La8/f;Lr6/d;)Ljava/lang/Object;", "e", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Builders6<T> extends Flow2<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> block;

    /* JADX WARN: Multi-variable type inference failed */
    public Builders6(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.block = function2;
    }

    @Override // p243a8.Flow2
    /* JADX INFO: renamed from: c */
    public Object mo8903c(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Object objMo26418invoke = this.block.mo26418invoke(flowCollector, continuation);
        return objMo26418invoke == Intrinsics3.m23916d() ? objMo26418invoke : Unit.f18551a;
    }
}
