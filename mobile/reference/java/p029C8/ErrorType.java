package p029C8;

import java.util.Arrays;
import java.util.List;
import p009A8.KotlinType4;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p019B8.KotlinTypeRefiner;
import p334f7.Collections4;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.PrimitiveCompanionObjects;

/* JADX INFO: renamed from: C8.h, reason: use source file name */
/* JADX INFO: compiled from: ErrorType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorType extends KotlinType4 {

    /* JADX INFO: renamed from: i */
    public final TypeConstructor f880i;

    /* JADX INFO: renamed from: j */
    public final MemberScope3 f881j;

    /* JADX INFO: renamed from: k */
    public final ErrorTypeKind f882k;

    /* JADX INFO: renamed from: l */
    public final List<TypeProjection> f883l;

    /* JADX INFO: renamed from: m */
    public final boolean f884m;

    /* JADX INFO: renamed from: n */
    public final String[] f885n;

    /* JADX INFO: renamed from: o */
    public final String f886o;

    public /* synthetic */ ErrorType(TypeConstructor typeConstructor, MemberScope3 memberScope3, ErrorTypeKind errorTypeKind, List list, boolean z9, String[] strArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeConstructor, memberScope3, errorTypeKind, (i10 & 8) != 0 ? Collections4.m28624m() : list, (i10 & 16) != 0 ? false : z9, strArr);
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo251H0() {
        return this.f883l;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return TypeAttributes2.f335i.m411i();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo253J0() {
        return this.f880i;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return this.f884m;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo262N0(boolean z9) {
        TypeConstructor typeConstructorMo253J0 = mo253J0();
        MemberScope3 memberScope3Mo259p = mo259p();
        ErrorTypeKind errorTypeKind = this.f882k;
        List<TypeProjection> listMo251H0 = mo251H0();
        String[] strArr = this.f885n;
        return new ErrorType(typeConstructorMo253J0, memberScope3Mo259p, errorTypeKind, listMo251H0, z9, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return this;
    }

    /* JADX INFO: renamed from: S0 */
    public final String m1462S0() {
        return this.f886o;
    }

    /* JADX INFO: renamed from: T0 */
    public final ErrorTypeKind m1463T0() {
        return this.f882k;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public ErrorType mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    /* JADX INFO: renamed from: V0 */
    public final ErrorType m1465V0(List<? extends TypeProjection> newArguments) {
        Intrinsics3.m34267g(newArguments, "newArguments");
        TypeConstructor typeConstructorMo253J0 = mo253J0();
        MemberScope3 memberScope3Mo259p = mo259p();
        ErrorTypeKind errorTypeKind = this.f882k;
        boolean zMo254K0 = mo254K0();
        String[] strArr = this.f885n;
        return new ErrorType(typeConstructorMo253J0, memberScope3Mo259p, errorTypeKind, newArguments, zMo254K0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return this.f881j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ErrorType(TypeConstructor constructor, MemberScope3 memberScope, ErrorTypeKind kind, List<? extends TypeProjection> arguments, boolean z9, String... formatParams) {
        Intrinsics3.m34267g(constructor, "constructor");
        Intrinsics3.m34267g(memberScope, "memberScope");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(arguments, "arguments");
        Intrinsics3.m34267g(formatParams, "formatParams");
        this.f880i = constructor;
        this.f881j = memberScope;
        this.f882k = kind;
        this.f883l = arguments;
        this.f884m = z9;
        this.f885n = formatParams;
        PrimitiveCompanionObjects primitiveCompanionObjects = PrimitiveCompanionObjects.f36711a;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics3.m34266f(str, "format(...)");
        this.f886o = str;
    }
}
