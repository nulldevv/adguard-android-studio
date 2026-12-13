package p089J7;

import p080I7.KotlinType2;

/* JADX INFO: renamed from: J7.u, reason: use source file name */
/* JADX INFO: compiled from: TypeCheckingProcedure.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeCheckingProcedure {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3157a(int i9) {
        String str = (i9 == 7 || i9 == 10) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 7 || i9 == 10) ? 2 : 3];
        switch (i9) {
            case 1:
            case 3:
            case 18:
            case 20:
                objArr[0] = "supertype";
                break;
            case 2:
            case 17:
            case 19:
            default:
                objArr[0] = "subtype";
                break;
            case 4:
                objArr[0] = "typeCheckingProcedureCallbacks";
                break;
            case 5:
            case 8:
            case 23:
                objArr[0] = "parameter";
                break;
            case 6:
            case 9:
                objArr[0] = "argument";
                break;
            case 7:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            case 11:
                objArr[0] = "type1";
                break;
            case 12:
                objArr[0] = "type2";
                break;
            case 13:
                objArr[0] = "typeParameter";
                break;
            case 14:
                objArr[0] = "typeArgument";
                break;
            case 15:
                objArr[0] = "typeParameterVariance";
                break;
            case 16:
                objArr[0] = "typeArgumentVariance";
                break;
            case 21:
                objArr[0] = "subtypeArgumentProjection";
                break;
            case 22:
                objArr[0] = "supertypeArgumentProjection";
                break;
        }
        if (i9 == 7) {
            objArr[1] = "getOutType";
        } else if (i9 != 10) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
        } else {
            objArr[1] = "getInType";
        }
        switch (i9) {
            case 5:
            case 6:
                objArr[2] = "getOutType";
                break;
            case 7:
            case 10:
                break;
            case 8:
            case 9:
                objArr[2] = "getInType";
                break;
            case 11:
            case 12:
                objArr[2] = "equalTypes";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "getEffectiveProjectionKind";
                break;
            case 17:
            case 18:
                objArr[2] = "isSubtypeOf";
                break;
            case 19:
            case 20:
                objArr[2] = "checkSubtypeForTheSameConstructor";
                break;
            case 21:
            case 22:
            case 23:
                objArr[2] = "capture";
                break;
            default:
                objArr[2] = "findCorrespondingSupertype";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 7 && i9 != 10) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static KotlinType2 m3158b(KotlinType2 kotlinType2, KotlinType2 kotlinType3) {
        if (kotlinType2 == null) {
            m3157a(0);
        }
        if (kotlinType3 == null) {
            m3157a(1);
        }
        return m3159c(kotlinType2, kotlinType3, new TypeCheckerProcedureCallbacksImpl());
    }

    /* JADX INFO: renamed from: c */
    public static KotlinType2 m3159c(KotlinType2 kotlinType2, KotlinType2 kotlinType3, TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        if (kotlinType2 == null) {
            m3157a(2);
        }
        if (kotlinType3 == null) {
            m3157a(3);
        }
        if (typeCheckingProcedureCallbacks == null) {
            m3157a(4);
        }
        return utils3.m3173d(kotlinType2, kotlinType3, typeCheckingProcedureCallbacks);
    }
}
