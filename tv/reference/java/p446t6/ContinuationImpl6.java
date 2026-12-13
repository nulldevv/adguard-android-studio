package p446t6;

import p426r6.Continuation;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.FunctionBase;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t6.l, reason: use source file name */
/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b!\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lt6/l;", "Lt6/d;", "Lkotlin/jvm/internal/l;", "", "", "arity", "Lr6/d;", "completion", "<init>", "(ILr6/d;)V", "(I)V", "", "toString", "()Ljava/lang/String;", "I", "getArity", "()I", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class ContinuationImpl6 extends ContinuationImpl3 implements FunctionBase<Object> {
    private final int arity;

    public ContinuationImpl6(int i9, Continuation<Object> continuation) {
        super(continuation);
        this.arity = i9;
    }

    @Override // p522kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    @Override // p446t6.ContinuationImpl
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strM19816i = Reflection.m19816i(this);
        Intrinsics.m19858e(strM19816i, "renderLambdaToString(...)");
        return strM19816i;
    }

    public ContinuationImpl6(int i9) {
        this(i9, null);
    }
}
