package p568kotlin.jvm.internal;

import p008A7.KCallable;
import p008A7.KFunction;

/* JADX INFO: renamed from: kotlin.jvm.internal.m, reason: use source file name */
/* JADX INFO: compiled from: FunctionReference.java */
/* JADX INFO: loaded from: classes3.dex */
public class FunctionReference extends CallableReference implements FunctionBase, KFunction {
    private final int arity;
    private final int flags;

    public FunctionReference(int i10) {
        this(i10, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    @Override // p568kotlin.jvm.internal.CallableReference
    public KCallable computeReflected() {
        return Reflection.m34215a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && Intrinsics3.m34262b(getBoundReceiver(), functionReference.getBoundReceiver()) && Intrinsics3.m34262b(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof KFunction) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // p568kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // p008A7.KFunction
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p008A7.KFunction
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p008A7.KFunction
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p008A7.KFunction
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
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

    public FunctionReference(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    @Override // p568kotlin.jvm.internal.CallableReference
    public KFunction getReflected() {
        return (KFunction) super.getReflected();
    }

    public FunctionReference(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }
}
