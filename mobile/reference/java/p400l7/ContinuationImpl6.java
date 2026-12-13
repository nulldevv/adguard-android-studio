package p400l7;

import p378j7.Continuation;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.FunctionBase;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l7.l, reason: use source file name */
/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b!\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Ll7/l;", "Ll7/d;", "Lkotlin/jvm/internal/l;", "", "", "arity", "Lj7/d;", "completion", "<init>", "(ILj7/d;)V", "(I)V", "", "toString", "()Ljava/lang/String;", "I", "getArity", "()I", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ContinuationImpl6 extends ContinuationImpl3 implements FunctionBase<Object> {
    private final int arity;

    public ContinuationImpl6(int i10, Continuation<Object> continuation) {
        super(continuation);
        this.arity = i10;
    }

    @Override // p568kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    @Override // p400l7.ContinuationImpl
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strM34223i = Reflection.m34223i(this);
        Intrinsics3.m34266f(strM34223i, "renderLambdaToString(...)");
        return strM34223i;
    }

    public ContinuationImpl6(int i10) {
        this(i10, null);
    }
}
