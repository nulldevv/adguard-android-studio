package p284b8;

import p068G7.PrimitiveType;
import p139N8.Strings2;
import p323e7.NoWhenBranchMatchedException;
import p467r8.JvmClassName;
import p467r8.JvmPrimitiveType;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.q, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class methodSignatureMapping3 implements typeSignatureMapping3<methodSignatureMapping2> {

    /* JADX INFO: renamed from: a */
    public static final methodSignatureMapping3 f14425a = new methodSignatureMapping3();

    /* JADX INFO: renamed from: b8.q$a */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14426a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f14426a = iArr;
        }
    }

    @Override // p284b8.typeSignatureMapping3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo15847e(methodSignatureMapping2 possiblyPrimitiveType) {
        Intrinsics3.m34267g(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!(possiblyPrimitiveType instanceof methodSignatureMapping2.d)) {
            return possiblyPrimitiveType;
        }
        methodSignatureMapping2.d dVar = (methodSignatureMapping2.d) possiblyPrimitiveType;
        if (dVar.m15842i() == null) {
            return possiblyPrimitiveType;
        }
        String strM37800f = JvmClassName.m37797c(dVar.m15842i().getWrapperFqName()).m37800f();
        Intrinsics3.m34266f(strM37800f, "getInternalName(...)");
        return mo15846d(strM37800f);
    }

    @Override // p284b8.typeSignatureMapping3
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo15845c(String representation) {
        JvmPrimitiveType jvmPrimitiveType;
        methodSignatureMapping2 cVar;
        Intrinsics3.m34267g(representation, "representation");
        representation.length();
        char cCharAt = representation.charAt(0);
        JvmPrimitiveType[] jvmPrimitiveTypeArrValues = JvmPrimitiveType.values();
        int length = jvmPrimitiveTypeArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                jvmPrimitiveType = null;
                break;
            }
            jvmPrimitiveType = jvmPrimitiveTypeArrValues[i10];
            if (jvmPrimitiveType.getDesc().charAt(0) == cCharAt) {
                break;
            }
            i10++;
        }
        if (jvmPrimitiveType != null) {
            return new methodSignatureMapping2.d(jvmPrimitiveType);
        }
        if (cCharAt == 'V') {
            return new methodSignatureMapping2.d(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            cVar = new methodSignatureMapping2.a(mo15845c(strSubstring));
        } else {
            if (cCharAt == 'L') {
                Strings2.m9024S(representation, ';', false, 2, null);
            }
            String strSubstring2 = representation.substring(1, representation.length() - 1);
            Intrinsics3.m34266f(strSubstring2, "substring(...)");
            cVar = new methodSignatureMapping2.c(strSubstring2);
        }
        return cVar;
    }

    @Override // p284b8.typeSignatureMapping3
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2.c mo15846d(String internalName) {
        Intrinsics3.m34267g(internalName, "internalName");
        return new methodSignatureMapping2.c(internalName);
    }

    @Override // p284b8.typeSignatureMapping3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo15844b(PrimitiveType primitiveType) {
        Intrinsics3.m34267g(primitiveType, "primitiveType");
        switch (a.f14426a[primitiveType.ordinal()]) {
            case 1:
                return methodSignatureMapping2.f14413a.m15833a();
            case 2:
                return methodSignatureMapping2.f14413a.m15835c();
            case 3:
                return methodSignatureMapping2.f14413a.m15834b();
            case 4:
                return methodSignatureMapping2.f14413a.m15840h();
            case 5:
                return methodSignatureMapping2.f14413a.m15838f();
            case 6:
                return methodSignatureMapping2.f14413a.m15837e();
            case 7:
                return methodSignatureMapping2.f14413a.m15839g();
            case 8:
                return methodSignatureMapping2.f14413a.m15836d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // p284b8.typeSignatureMapping3
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo15848f() {
        return mo15846d("java/lang/Class");
    }

    @Override // p284b8.typeSignatureMapping3
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String mo15843a(methodSignatureMapping2 type) {
        String desc;
        Intrinsics3.m34267g(type, "type");
        if (type instanceof methodSignatureMapping2.a) {
            return '[' + mo15843a(((methodSignatureMapping2.a) type).m15832i());
        }
        if (type instanceof methodSignatureMapping2.d) {
            JvmPrimitiveType jvmPrimitiveTypeM15842i = ((methodSignatureMapping2.d) type).m15842i();
            return (jvmPrimitiveTypeM15842i == null || (desc = jvmPrimitiveTypeM15842i.getDesc()) == null) ? "V" : desc;
        }
        if (!(type instanceof methodSignatureMapping2.c)) {
            throw new NoWhenBranchMatchedException();
        }
        return 'L' + ((methodSignatureMapping2.c) type).m15841i() + ';';
    }
}
