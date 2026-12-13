package p159P8;

import ch.qos.logback.core.CoreConstants;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u0010J\u001e\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0010¢\u0006\u0004\b#\u0010\u0018JJ\u0010*\u001a\u00020\u000e\"\u0004\b\u0001\u0010$2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u00012\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190(ø\u0001\u0000¢\u0006\u0004\b*\u0010+R\u001d\u00102\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0014\u00107\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, m34209d2 = {"LP8/a;", "T", "LP8/u0;", "LP8/n0;", "Lj7/d;", "LP8/G;", "Lj7/g;", "parentContext", "", "initParentJob", "active", "<init>", "(Lj7/g;ZZ)V", "value", "Le7/E;", "H0", "(Ljava/lang/Object;)V", "", "cause", "handled", "G0", "(Ljava/lang/Throwable;Z)V", "", "B", "()Ljava/lang/String;", "", "state", "m0", "Le7/o;", "result", "resumeWith", "F0", "exception", "U", "(Ljava/lang/Throwable;)V", "g0", "R", "LP8/I;", "start", "receiver", "Lkotlin/Function2;", "block", "I0", "(LP8/I;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "j", "Lj7/g;", "getContext", "()Lj7/g;", "getContext$annotations", "()V", CoreConstants.CONTEXT_SCOPE_VALUE, "getCoroutineContext", "coroutineContext", "f", "()Z", "isActive", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class AbstractCoroutine<T> extends C1777u0 implements Job3, Continuation<T>, CoroutineScope {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    public AbstractCoroutine(CoroutineContext4 coroutineContext4, boolean z9, boolean z10) {
        super(z10);
        if (z9) {
            m10049V((Job3) coroutineContext4.get(Job3.INSTANCE));
        }
        this.context = coroutineContext4.plus(this);
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: B */
    public String mo9924B() {
        return DebugStrings.m9852a(this) + " was cancelled";
    }

    /* JADX INFO: renamed from: F0 */
    public void mo9855F0(Object state) {
        mo9873u(state);
    }

    /* JADX INFO: renamed from: I0 */
    public final <R> void m9927I0(CoroutineStart start, R receiver, Function2<? super R, ? super Continuation<? super T>, ? extends Object> block) throws Throwable {
        start.invoke(block, receiver, this);
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: U */
    public final void mo9928U(Throwable exception) {
        CoroutineExceptionHandler2.m9837a(this.context, exception);
    }

    @Override // p159P8.C1777u0, p159P8.Job3
    /* JADX INFO: renamed from: f */
    public boolean mo9929f() {
        return super.mo9929f();
    }

    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: g0 */
    public String mo9930g0() {
        String strM9823b = CoroutineContext.m9823b(this.context);
        if (strM9823b == null) {
            return super.mo9930g0();
        }
        return '\"' + strM9823b + "\":" + super.mo9930g0();
    }

    @Override // p378j7.Continuation
    public final CoroutineContext4 getContext() {
        return this.context;
    }

    @Override // p159P8.CoroutineScope
    public CoroutineContext4 getCoroutineContext() {
        return this.context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p159P8.C1777u0
    /* JADX INFO: renamed from: m0 */
    public final void mo9931m0(Object state) {
        if (!(state instanceof CompletionState3)) {
            mo9926H0(state);
        } else {
            CompletionState3 completionState3 = (CompletionState3) state;
            mo9925G0(completionState3.cause, completionState3.m10101a());
        }
    }

    @Override // p378j7.Continuation
    public final void resumeWith(Object result) {
        Object objM10055d0 = m10055d0(CompletionState.m9818d(result, null, 1, null));
        if (objM10055d0 == C1779v0.f8548b) {
            return;
        }
        mo9855F0(objM10055d0);
    }

    /* JADX INFO: renamed from: H0 */
    public void mo9926H0(T value) {
    }

    /* JADX INFO: renamed from: G0 */
    public void mo9925G0(Throwable cause, boolean handled) {
    }
}
