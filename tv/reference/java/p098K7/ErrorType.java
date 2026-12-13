package p098K7;

import java.util.Arrays;
import java.util.List;
import p017B7.MemberScope3;
import p080I7.KotlinType4;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p089J7.KotlinTypeRefiner;
import p386n6.Collections5;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.PrimitiveCompanionObjects;

/* JADX INFO: renamed from: K7.h, reason: use source file name */
/* JADX INFO: compiled from: ErrorType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorType extends KotlinType4 {

    /* JADX INFO: renamed from: i */
    public final TypeConstructor f2793i;

    /* JADX INFO: renamed from: j */
    public final MemberScope3 f2794j;

    /* JADX INFO: renamed from: k */
    public final ErrorTypeKind f2795k;

    /* JADX INFO: renamed from: l */
    public final List<TypeProjection> f2796l;

    /* JADX INFO: renamed from: m */
    public final boolean f2797m;

    /* JADX INFO: renamed from: n */
    public final String[] f2798n;

    /* JADX INFO: renamed from: o */
    public final String f2799o;

    public /* synthetic */ ErrorType(TypeConstructor typeConstructor, MemberScope3 memberScope3, ErrorTypeKind errorTypeKind, List list, boolean z9, String[] strArr, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeConstructor, memberScope3, errorTypeKind, (i9 & 8) != 0 ? Collections5.m22325m() : list, (i9 & 16) != 0 ? false : z9, strArr);
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo2483H0() {
        return this.f2796l;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return TypeAttributes2.f2252i.m2640i();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo2485J0() {
        return this.f2793i;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return this.f2797m;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2493N0(boolean z9) {
        TypeConstructor typeConstructorMo2485J0 = mo2485J0();
        MemberScope3 memberScope3Mo2491o = mo2491o();
        ErrorTypeKind errorTypeKind = this.f2795k;
        List<TypeProjection> listMo2483H0 = mo2483H0();
        String[] strArr = this.f2798n;
        return new ErrorType(typeConstructorMo2485J0, memberScope3Mo2491o, errorTypeKind, listMo2483H0, z9, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return this;
    }

    /* JADX INFO: renamed from: S0 */
    public final String m3447S0() {
        return this.f2799o;
    }

    /* JADX INFO: renamed from: T0 */
    public final ErrorTypeKind m3448T0() {
        return this.f2795k;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public ErrorType mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    /* JADX INFO: renamed from: V0 */
    public final ErrorType m3450V0(List<? extends TypeProjection> newArguments) {
        Intrinsics.m19859f(newArguments, "newArguments");
        TypeConstructor typeConstructorMo2485J0 = mo2485J0();
        MemberScope3 memberScope3Mo2491o = mo2491o();
        ErrorTypeKind errorTypeKind = this.f2795k;
        boolean zMo2486K0 = mo2486K0();
        String[] strArr = this.f2798n;
        return new ErrorType(typeConstructorMo2485J0, memberScope3Mo2491o, errorTypeKind, newArguments, zMo2486K0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return this.f2794j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ErrorType(TypeConstructor constructor, MemberScope3 memberScope, ErrorTypeKind kind, List<? extends TypeProjection> arguments, boolean z9, String... formatParams) {
        Intrinsics.m19859f(constructor, "constructor");
        Intrinsics.m19859f(memberScope, "memberScope");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(arguments, "arguments");
        Intrinsics.m19859f(formatParams, "formatParams");
        this.f2793i = constructor;
        this.f2794j = memberScope;
        this.f2795k = kind;
        this.f2796l = arguments;
        this.f2797m = z9;
        this.f2798n = formatParams;
        PrimitiveCompanionObjects primitiveCompanionObjects = PrimitiveCompanionObjects.f16749a;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m19858e(str, "format(...)");
        this.f2799o = str;
    }
}
