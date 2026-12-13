package p089J7;

import p080I7.TypeConstructor;

/* JADX INFO: renamed from: J7.t, reason: use source file name */
/* JADX INFO: compiled from: TypeCheckerProcedureCallbacksImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeCheckerProcedureCallbacksImpl implements TypeCheckingProcedureCallbacks {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m3155b(int i9) {
        Object[] objArr = new Object[3];
        switch (i9) {
            case 1:
            case 4:
                objArr[0] = "b";
                break;
            case 2:
            case 7:
                objArr[0] = "typeCheckingProcedure";
                break;
            case 3:
            default:
                objArr[0] = "a";
                break;
            case 5:
            case 10:
                objArr[0] = "subtype";
                break;
            case 6:
            case 11:
                objArr[0] = "supertype";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 9:
                objArr[0] = "typeProjection";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl";
        switch (i9) {
            case 3:
            case 4:
                objArr[2] = "assertEqualTypeConstructors";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "assertSubtype";
                break;
            case 8:
            case 9:
                objArr[2] = "capture";
                break;
            case 10:
            case 11:
                objArr[2] = "noCorrespondingSupertype";
                break;
            default:
                objArr[2] = "assertEqualTypes";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p089J7.TypeCheckingProcedureCallbacks
    /* JADX INFO: renamed from: a */
    public boolean mo3156a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
        if (typeConstructor == null) {
            m3155b(3);
        }
        if (typeConstructor2 == null) {
            m3155b(4);
        }
        return typeConstructor.equals(typeConstructor2);
    }
}
