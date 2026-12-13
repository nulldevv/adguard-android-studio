package p215X7;

import ch.qos.logback.core.CoreConstants;
import p426r6.Continuation;
import p426r6.CoroutineContext4;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: X7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u0010J\u001e\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0011H\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0016H\u0010¢\u0006\u0004\b#\u0010\u0018JJ\u0010*\u001a\u00020\u000e\"\u0004\b\u0001\u0010$2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u00012\"\u0010)\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190(ø\u0001\u0000¢\u0006\u0004\b*\u0010+R\u001d\u00102\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u00101\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010/R\u0014\u00107\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, m19802d2 = {"LX7/a;", "T", "LX7/u0;", "LX7/n0;", "Lr6/d;", "LX7/G;", "Lr6/g;", "parentContext", "", "initParentJob", "active", "<init>", "(Lr6/g;ZZ)V", "value", "Lm6/E;", "H0", "(Ljava/lang/Object;)V", "", "cause", "handled", "G0", "(Ljava/lang/Throwable;Z)V", "", "C", "()Ljava/lang/String;", "", "state", "m0", "Lm6/o;", "result", "resumeWith", "F0", "exception", "V", "(Ljava/lang/Throwable;)V", "h0", "R", "LX7/I;", "start", "receiver", "Lkotlin/Function2;", "block", "I0", "(LX7/I;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "j", "Lr6/g;", "getContext", "()Lr6/g;", "getContext$annotations", "()V", CoreConstants.CONTEXT_SCOPE_VALUE, "getCoroutineContext", "coroutineContext", "f", "()Z", "isActive", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class AbstractCoroutine<T> extends C1852u0 implements Job3, Continuation<T>, CoroutineScope {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    public AbstractCoroutine(CoroutineContext4 coroutineContext4, boolean z9, boolean z10) {
        super(z10);
        if (z9) {
            m8038X((Job3) coroutineContext4.get(Job3.INSTANCE));
        }
        this.context = coroutineContext4.plus(this);
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: C */
    public String mo7913C() {
        return DebugStrings.m7841a(this) + " was cancelled";
    }

    /* JADX INFO: renamed from: F0 */
    public void mo7844F0(Object state) {
        mo7862v(state);
    }

    /* JADX INFO: renamed from: I0 */
    public final <R> void m7916I0(CoroutineStart start, R receiver, Function2<? super R, ? super Continuation<? super T>, ? extends Object> block) throws Throwable {
        start.invoke(block, receiver, this);
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: V */
    public final void mo7917V(Throwable exception) {
        CoroutineExceptionHandler2.m7826a(this.context, exception);
    }

    @Override // p215X7.C1852u0, p215X7.Job3
    /* JADX INFO: renamed from: f */
    public boolean mo7918f() {
        return super.mo7918f();
    }

    @Override // p426r6.Continuation
    public final CoroutineContext4 getContext() {
        return this.context;
    }

    @Override // p215X7.CoroutineScope
    public CoroutineContext4 getCoroutineContext() {
        return this.context;
    }

    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: h0 */
    public String mo7919h0() {
        String strM7812b = CoroutineContext.m7812b(this.context);
        if (strM7812b == null) {
            return super.mo7919h0();
        }
        return '\"' + strM7812b + "\":" + super.mo7919h0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p215X7.C1852u0
    /* JADX INFO: renamed from: m0 */
    public final void mo7920m0(Object state) {
        if (!(state instanceof CompletionState3)) {
            mo7915H0(state);
        } else {
            CompletionState3 completionState3 = (CompletionState3) state;
            mo7914G0(completionState3.cause, completionState3.m8090a());
        }
    }

    @Override // p426r6.Continuation
    public final void resumeWith(Object result) {
        Object objM8044e0 = m8044e0(CompletionState.m7807d(result, null, 1, null));
        if (objM8044e0 == C1854v0.f6495b) {
            return;
        }
        mo7844F0(objM8044e0);
    }

    /* JADX INFO: renamed from: H0 */
    public void mo7915H0(T value) {
    }

    /* JADX INFO: renamed from: G0 */
    public void mo7914G0(Throwable cause, boolean handled) {
    }
}
