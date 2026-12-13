package p189S8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import p179R8.BufferOverflow;
import p179R8.Produce3;
import p323e7.Unit;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p389k7.Intrinsics2;
import p559T8.ChannelFlow;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: S8.c, reason: use source file name */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BR\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R9\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m34209d2 = {"LS8/c;", "T", "LT8/d;", "Lkotlin/Function2;", "LR8/r;", "Lj7/d;", "Le7/E;", "", "block", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LR8/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function2;Lj7/g;ILR8/a;)V", Action.SCOPE_ATTRIBUTE, "e", "(LR8/r;Lj7/d;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "k", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class Builders4<T> extends ChannelFlow<T> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Function2<Produce3<? super T>, Continuation<? super Unit>, Object> block;

    /* JADX WARN: Multi-variable type inference failed */
    public Builders4(Function2<? super Produce3<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow) {
        super(coroutineContext4, i10, bufferOverflow);
        this.block = function2;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ <T> Object m11035j(Builders4<T> builders4, Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
        Object objMo40893invoke = builders4.block.mo40893invoke(produce3, continuation);
        return objMo40893invoke == Intrinsics2.m33856d() ? objMo40893invoke : Unit.f31232a;
    }

    @Override // p559T8.ChannelFlow
    /* JADX INFO: renamed from: e */
    public Object mo11033e(Produce3<? super T> produce3, Continuation<? super Unit> continuation) {
        return m11035j(this, produce3, continuation);
    }

    @Override // p559T8.ChannelFlow
    public String toString() {
        return "block[" + this.block + "] -> " + super.toString();
    }
}
