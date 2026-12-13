package p029C8;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p059F8.TypeUtils2;
import p098J7.DeclarationDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.PropertyDescriptor2;
import p334f7.Collections4;
import p334f7.SetsJVM;
import p368i8.Name2;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C8.k, reason: use source file name */
/* JADX INFO: compiled from: ErrorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorUtils {

    /* JADX INFO: renamed from: a */
    public static final ErrorUtils f890a = new ErrorUtils();

    /* JADX INFO: renamed from: b */
    public static final ModuleDescriptor f891b = ErrorModuleDescriptor.f870e;

    /* JADX INFO: renamed from: c */
    public static final ErrorClassDescriptor f892c;

    /* JADX INFO: renamed from: d */
    public static final KotlinType2 f893d;

    /* JADX INFO: renamed from: e */
    public static final KotlinType2 f894e;

    /* JADX INFO: renamed from: f */
    public static final PropertyDescriptor2 f895f;

    /* JADX INFO: renamed from: g */
    public static final Set<PropertyDescriptor2> f896g;

    static {
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        Intrinsics3.m34266f(str, "format(...)");
        Name2 name2M29899m = Name2.m29899m(str);
        Intrinsics3.m34266f(name2M29899m, "special(...)");
        f892c = new ErrorClassDescriptor(name2M29899m);
        f893d = m1470d(ErrorTypeKind.CYCLIC_SUPERTYPES, new String[0]);
        f894e = m1470d(ErrorTypeKind.ERROR_PROPERTY_TYPE, new String[0]);
        ErrorPropertyDescriptor errorPropertyDescriptor = new ErrorPropertyDescriptor();
        f895f = errorPropertyDescriptor;
        f896g = SetsJVM.m28320c(errorPropertyDescriptor);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final ErrorScope m1468a(ErrorScopeKind kind, boolean z9, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(formatParams, "formatParams");
        return z9 ? new ThrowingScope(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new ErrorScope(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final ErrorScope m1469b(ErrorScopeKind kind, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(formatParams, "formatParams");
        return m1468a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final ErrorType m1470d(ErrorTypeKind kind, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(formatParams, "formatParams");
        return f890a.m1476g(kind, Collections4.m28624m(), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: m */
    public static final boolean m1471m(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor != null) {
            ErrorUtils errorUtils = f890a;
            if (errorUtils.m1482n(declarationDescriptor) || errorUtils.m1482n(declarationDescriptor.mo1427b()) || declarationDescriptor == f891b) {
                return true;
            }
        }
        return false;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: o */
    public static final boolean m1472o(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            return false;
        }
        TypeConstructor typeConstructorMo253J0 = kotlinType2.mo253J0();
        return (typeConstructorMo253J0 instanceof ErrorTypeConstructor) && ((ErrorTypeConstructor) typeConstructorMo253J0).m1466c() == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE;
    }

    /* JADX INFO: renamed from: c */
    public final ErrorType m1473c(ErrorTypeKind kind, TypeConstructor typeConstructor, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(typeConstructor, "typeConstructor");
        Intrinsics3.m34267g(formatParams, "formatParams");
        return m1475f(kind, Collections4.m28624m(), typeConstructor, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: e */
    public final ErrorTypeConstructor m1474e(ErrorTypeKind kind, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(formatParams, "formatParams");
        return new ErrorTypeConstructor(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: f */
    public final ErrorType m1475f(ErrorTypeKind kind, List<? extends TypeProjection> arguments, TypeConstructor typeConstructor, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(arguments, "arguments");
        Intrinsics3.m34267g(typeConstructor, "typeConstructor");
        Intrinsics3.m34267g(formatParams, "formatParams");
        return new ErrorType(typeConstructor, m1469b(ErrorScopeKind.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: g */
    public final ErrorType m1476g(ErrorTypeKind kind, List<? extends TypeProjection> arguments, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(arguments, "arguments");
        Intrinsics3.m34267g(formatParams, "formatParams");
        return m1475f(kind, arguments, m1474e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: h */
    public final ErrorClassDescriptor m1477h() {
        return f892c;
    }

    /* JADX INFO: renamed from: i */
    public final ModuleDescriptor m1478i() {
        return f891b;
    }

    /* JADX INFO: renamed from: j */
    public final Set<PropertyDescriptor2> m1479j() {
        return f896g;
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType2 m1480k() {
        return f894e;
    }

    /* JADX INFO: renamed from: l */
    public final KotlinType2 m1481l() {
        return f893d;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m1482n(DeclarationDescriptor declarationDescriptor) {
        return declarationDescriptor instanceof ErrorClassDescriptor;
    }

    /* JADX INFO: renamed from: p */
    public final String m1483p(KotlinType2 type) {
        Intrinsics3.m34267g(type, "type");
        TypeUtils2.m3314u(type);
        TypeConstructor typeConstructorMo253J0 = type.mo253J0();
        Intrinsics3.m34265e(typeConstructorMo253J0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((ErrorTypeConstructor) typeConstructorMo253J0).m1467d(0);
    }
}
