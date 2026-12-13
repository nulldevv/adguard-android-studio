package p522kotlin.jvm.internal;

import p079I6.KCallable;
import p079I6.KFunction;

/* JADX INFO: renamed from: kotlin.jvm.internal.m, reason: use source file name */
/* JADX INFO: compiled from: FunctionReference.java */
/* JADX INFO: loaded from: classes2.dex */
public class FunctionReference extends CallableReference implements FunctionBase, KFunction {
    private final int arity;
    private final int flags;

    public FunctionReference(int i9) {
        this(i9, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    @Override // p522kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m19808a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && Intrinsics.m19854a(getBoundReceiver(), functionReference.getBoundReceiver()) && Intrinsics.m19854a(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof KFunction) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p522kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // p079I6.KFunction
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p079I6.KFunction
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p079I6.KFunction
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p079I6.KFunction
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        KCallable kCallableCompute = compute();
        if (kCallableCompute != this) {
            return kCallableCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public FunctionReference(int i9, Object obj) {
        this(i9, obj, null, null, null, 0);
    }

    @Override // p522kotlin.jvm.internal.CallableReference
    public KFunction getReflected() {
        return (KFunction) super.getReflected();
    }

    public FunctionReference(int i9, Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.arity = i9;
        this.flags = i10 >> 1;
    }
}
