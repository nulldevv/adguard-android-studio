package p400l7;

import ch.qos.logback.core.CoreConstants;
import p378j7.Continuation;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: l7.c, reason: use source file name */
/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"Ll7/c;", "Lj7/d;", "", "<init>", "()V", "Le7/o;", "result", "Le7/E;", "resumeWith", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "Lj7/g;", "getContext", "()Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ContinuationImpl2 implements Continuation<Object> {

    /* JADX INFO: renamed from: e */
    public static final ContinuationImpl2 f37010e = new ContinuationImpl2();

    @Override // p378j7.Continuation
    public CoroutineContext4 getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // p378j7.Continuation
    public void resumeWith(Object result) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
