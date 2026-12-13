package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P8.k0, reason: use source file name */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR&\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LP8/k0;", "LP8/j;", "Lkotlin/Function1;", "", "Le7/E;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "cause", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "e", "Lkotlin/jvm/functions/Function1;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class CancellableContinuationImpl4 extends CancellableContinuationImpl3 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<Throwable, Unit> handler;

    /* JADX WARN: Multi-variable type inference failed */
    public CancellableContinuationImpl4(Function1<? super Throwable, Unit> function1) {
        this.handler = function1;
    }

    @Override // p159P8.CompletionHandler
    /* JADX INFO: renamed from: d */
    public void mo9889d(Throwable cause) {
        this.handler.invoke(cause);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo9889d(th);
        return Unit.f31232a;
    }

    public String toString() {
        return "InvokeOnCancel[" + DebugStrings.m9852a(this.handler) + '@' + DebugStrings.m9853b(this) + ']';
    }
}
