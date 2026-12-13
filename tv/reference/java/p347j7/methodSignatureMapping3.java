package p347j7;

import p133O6.PrimitiveType;
import p197V7.Strings2;
import p376m6.NoWhenBranchMatchedException;
import p507z7.JvmClassName;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.q, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class methodSignatureMapping3 implements typeSignatureMapping3<methodSignatureMapping2> {

    /* JADX INFO: renamed from: a */
    public static final methodSignatureMapping3 f16390a = new methodSignatureMapping3();

    /* JADX INFO: renamed from: j7.q$a */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16391a;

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
            f16391a = iArr;
        }
    }

    @Override // p347j7.typeSignatureMapping3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo19004e(methodSignatureMapping2 possiblyPrimitiveType) {
        Intrinsics.m19859f(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!(possiblyPrimitiveType instanceof methodSignatureMapping2.d)) {
            return possiblyPrimitiveType;
        }
        methodSignatureMapping2.d dVar = (methodSignatureMapping2.d) possiblyPrimitiveType;
        if (dVar.m18999i() == null) {
            return possiblyPrimitiveType;
        }
        String strM26405f = JvmClassName.m26402c(dVar.m18999i().getWrapperFqName()).m26405f();
        Intrinsics.m19858e(strM26405f, "getInternalName(...)");
        return mo19003d(strM26405f);
    }

    @Override // p347j7.typeSignatureMapping3
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo19002c(String representation) {
        JvmPrimitiveType jvmPrimitiveType;
        methodSignatureMapping2 cVar;
        Intrinsics.m19859f(representation, "representation");
        representation.length();
        char cCharAt = representation.charAt(0);
        JvmPrimitiveType[] jvmPrimitiveTypeArrValues = JvmPrimitiveType.values();
        int length = jvmPrimitiveTypeArrValues.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                jvmPrimitiveType = null;
                break;
            }
            jvmPrimitiveType = jvmPrimitiveTypeArrValues[i9];
            if (jvmPrimitiveType.getDesc().charAt(0) == cCharAt) {
                break;
            }
            i9++;
        }
        if (jvmPrimitiveType != null) {
            return new methodSignatureMapping2.d(jvmPrimitiveType);
        }
        if (cCharAt == 'V') {
            return new methodSignatureMapping2.d(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            Intrinsics.m19858e(strSubstring, "substring(...)");
            cVar = new methodSignatureMapping2.a(mo19002c(strSubstring));
        } else {
            if (cCharAt == 'L') {
                Strings2.m7170S(representation, ';', false, 2, null);
            }
            String strSubstring2 = representation.substring(1, representation.length() - 1);
            Intrinsics.m19858e(strSubstring2, "substring(...)");
            cVar = new methodSignatureMapping2.c(strSubstring2);
        }
        return cVar;
    }

    @Override // p347j7.typeSignatureMapping3
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2.c mo19003d(String internalName) {
        Intrinsics.m19859f(internalName, "internalName");
        return new methodSignatureMapping2.c(internalName);
    }

    @Override // p347j7.typeSignatureMapping3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo19001b(PrimitiveType primitiveType) {
        Intrinsics.m19859f(primitiveType, "primitiveType");
        switch (a.f16391a[primitiveType.ordinal()]) {
            case 1:
                return methodSignatureMapping2.f16378a.m18990a();
            case 2:
                return methodSignatureMapping2.f16378a.m18992c();
            case 3:
                return methodSignatureMapping2.f16378a.m18991b();
            case 4:
                return methodSignatureMapping2.f16378a.m18997h();
            case 5:
                return methodSignatureMapping2.f16378a.m18995f();
            case 6:
                return methodSignatureMapping2.f16378a.m18994e();
            case 7:
                return methodSignatureMapping2.f16378a.m18996g();
            case 8:
                return methodSignatureMapping2.f16378a.m18993d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // p347j7.typeSignatureMapping3
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public methodSignatureMapping2 mo19005f() {
        return mo19003d("java/lang/Class");
    }

    @Override // p347j7.typeSignatureMapping3
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String mo19000a(methodSignatureMapping2 type) {
        String desc;
        Intrinsics.m19859f(type, "type");
        if (type instanceof methodSignatureMapping2.a) {
            return '[' + mo19000a(((methodSignatureMapping2.a) type).m18989i());
        }
        if (type instanceof methodSignatureMapping2.d) {
            JvmPrimitiveType jvmPrimitiveTypeM18999i = ((methodSignatureMapping2.d) type).m18999i();
            return (jvmPrimitiveTypeM18999i == null || (desc = jvmPrimitiveTypeM18999i.getDesc()) == null) ? "V" : desc;
        }
        if (!(type instanceof methodSignatureMapping2.c)) {
            throw new NoWhenBranchMatchedException();
        }
        return 'L' + ((methodSignatureMapping2.c) type).m18998i() + ';';
    }
}
