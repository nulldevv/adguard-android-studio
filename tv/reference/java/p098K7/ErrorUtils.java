package p098K7;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import p007A6.JvmPlatformAnnotations;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p125N7.TypeUtils2;
import p160R6.DeclarationDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.PropertyDescriptor2;
import p386n6.Collections5;
import p386n6.SetsJVM;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K7.k, reason: use source file name */
/* JADX INFO: compiled from: ErrorUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorUtils {

    /* JADX INFO: renamed from: a */
    public static final ErrorUtils f2803a = new ErrorUtils();

    /* JADX INFO: renamed from: b */
    public static final ModuleDescriptor f2804b = ErrorModuleDescriptor.f2783e;

    /* JADX INFO: renamed from: c */
    public static final ErrorClassDescriptor f2805c;

    /* JADX INFO: renamed from: d */
    public static final KotlinType2 f2806d;

    /* JADX INFO: renamed from: e */
    public static final KotlinType2 f2807e;

    /* JADX INFO: renamed from: f */
    public static final PropertyDescriptor2 f2808f;

    /* JADX INFO: renamed from: g */
    public static final Set<PropertyDescriptor2> f2809g;

    static {
        String str = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        Intrinsics.m19858e(str, "format(...)");
        Name2 name2M23596m = Name2.m23596m(str);
        Intrinsics.m19858e(name2M23596m, "special(...)");
        f2805c = new ErrorClassDescriptor(name2M23596m);
        f2806d = m3455d(ErrorTypeKind.CYCLIC_SUPERTYPES, new String[0]);
        f2807e = m3455d(ErrorTypeKind.ERROR_PROPERTY_TYPE, new String[0]);
        ErrorPropertyDescriptor errorPropertyDescriptor = new ErrorPropertyDescriptor();
        f2808f = errorPropertyDescriptor;
        f2809g = SetsJVM.m22028c(errorPropertyDescriptor);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final ErrorScope m3453a(ErrorScopeKind kind, boolean z9, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(formatParams, "formatParams");
        return z9 ? new ThrowingScope(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)) : new ErrorScope(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final ErrorScope m3454b(ErrorScopeKind kind, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(formatParams, "formatParams");
        return m3453a(kind, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: d */
    public static final ErrorType m3455d(ErrorTypeKind kind, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(formatParams, "formatParams");
        return f2803a.m3461g(kind, Collections5.m22325m(), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: m */
    public static final boolean m3456m(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor != null) {
            ErrorUtils errorUtils = f2803a;
            if (errorUtils.m3467n(declarationDescriptor) || errorUtils.m3467n(declarationDescriptor.mo1806b()) || declarationDescriptor == f2804b) {
                return true;
            }
        }
        return false;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: o */
    public static final boolean m3457o(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            return false;
        }
        TypeConstructor typeConstructorMo2485J0 = kotlinType2.mo2485J0();
        return (typeConstructorMo2485J0 instanceof ErrorTypeConstructor) && ((ErrorTypeConstructor) typeConstructorMo2485J0).m3451c() == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE;
    }

    /* JADX INFO: renamed from: c */
    public final ErrorType m3458c(ErrorTypeKind kind, TypeConstructor typeConstructor, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(typeConstructor, "typeConstructor");
        Intrinsics.m19859f(formatParams, "formatParams");
        return m3460f(kind, Collections5.m22325m(), typeConstructor, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: e */
    public final ErrorTypeConstructor m3459e(ErrorTypeKind kind, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(formatParams, "formatParams");
        return new ErrorTypeConstructor(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: f */
    public final ErrorType m3460f(ErrorTypeKind kind, List<? extends TypeProjection> arguments, TypeConstructor typeConstructor, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(arguments, "arguments");
        Intrinsics.m19859f(typeConstructor, "typeConstructor");
        Intrinsics.m19859f(formatParams, "formatParams");
        return new ErrorType(typeConstructor, m3454b(ErrorScopeKind.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: g */
    public final ErrorType m3461g(ErrorTypeKind kind, List<? extends TypeProjection> arguments, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(arguments, "arguments");
        Intrinsics.m19859f(formatParams, "formatParams");
        return m3460f(kind, arguments, m3459e(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    /* JADX INFO: renamed from: h */
    public final ErrorClassDescriptor m3462h() {
        return f2805c;
    }

    /* JADX INFO: renamed from: i */
    public final ModuleDescriptor m3463i() {
        return f2804b;
    }

    /* JADX INFO: renamed from: j */
    public final Set<PropertyDescriptor2> m3464j() {
        return f2809g;
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType2 m3465k() {
        return f2807e;
    }

    /* JADX INFO: renamed from: l */
    public final KotlinType2 m3466l() {
        return f2806d;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m3467n(DeclarationDescriptor declarationDescriptor) {
        return declarationDescriptor instanceof ErrorClassDescriptor;
    }

    /* JADX INFO: renamed from: p */
    public final String m3468p(KotlinType2 type) {
        Intrinsics.m19859f(type, "type");
        TypeUtils2.m4685u(type);
        TypeConstructor typeConstructorMo2485J0 = type.mo2485J0();
        Intrinsics.m19857d(typeConstructorMo2485J0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((ErrorTypeConstructor) typeConstructorMo2485J0).m3452d(0);
    }
}
