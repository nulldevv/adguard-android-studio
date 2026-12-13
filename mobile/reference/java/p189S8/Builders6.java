package p189S8;

import p323e7.Unit;
import p378j7.Continuation;
import p389k7.Intrinsics2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: S8.r, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B4\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR9\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m34209d2 = {"LS8/r;", "T", "LS8/a;", "Lkotlin/Function2;", "LS8/f;", "Lj7/d;", "Le7/E;", "", "block", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "collector", "c", "(LS8/f;Lj7/d;)Ljava/lang/Object;", "e", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Builders6<T> extends Flow2<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> block;

    /* JADX WARN: Multi-variable type inference failed */
    public Builders6(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.block = function2;
    }

    @Override // p189S8.Flow2
    /* JADX INFO: renamed from: c */
    public Object mo11032c(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Object objMo40893invoke = this.block.mo40893invoke(flowCollector, continuation);
        return objMo40893invoke == Intrinsics2.m33856d() ? objMo40893invoke : Unit.f31232a;
    }
}
