package p522kotlin.jvm.internal;

import p079I6.KDeclarationContainer;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: kotlin.jvm.internal.n, reason: use source file name */
/* JADX INFO: compiled from: FunctionReferenceImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i9, KDeclarationContainer kDeclarationContainer, String str, String str2) {
        super(i9, CallableReference.NO_RECEIVER, ((ClassBasedDeclarationContainer) kDeclarationContainer).mo3804i(), str, str2, !(kDeclarationContainer instanceof KClass) ? 1 : 0);
    }

    public FunctionReferenceImpl(int i9, Class cls, String str, String str2, int i10) {
        super(i9, CallableReference.NO_RECEIVER, cls, str, str2, i10);
    }

    public FunctionReferenceImpl(int i9, Object obj, Class cls, String str, String str2, int i10) {
        super(i9, obj, cls, str, str2, i10);
    }
}
