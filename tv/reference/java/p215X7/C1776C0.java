package p215X7;

import p376m6.Result2;
import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.C0 */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LX7/C0;", "LX7/t0;", "Lr6/d;", "Lm6/E;", "continuation", "<init>", "(Lr6/d;)V", "", "cause", "t", "(Ljava/lang/Throwable;)V", "l", "Lr6/d;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class C1776C0 extends AbstractC1850t0 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Continuation<Unit> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public C1776C0(Continuation<? super Unit> continuation) {
        this.continuation = continuation;
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        mo7821t(th);
        return Unit.f18551a;
    }

    @Override // p215X7.CompletionHandler2
    /* JADX INFO: renamed from: t */
    public void mo7821t(Throwable cause) {
        Continuation<Unit> continuation = this.continuation;
        Result2.Companion companion = Result2.INSTANCE;
        continuation.resumeWith(Result2.m21612a(Unit.f18551a));
    }
}
