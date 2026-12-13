package p080I7;

import java.util.List;
import p017B7.MemberScope3;
import p089J7.KotlinTypeRefiner;
import p098K7.ErrorScope;
import p098K7.ThrowingScope;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.P, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory4 extends KotlinType4 {

    /* JADX INFO: renamed from: i */
    public final TypeConstructor f2223i;

    /* JADX INFO: renamed from: j */
    public final List<TypeProjection> f2224j;

    /* JADX INFO: renamed from: k */
    public final boolean f2225k;

    /* JADX INFO: renamed from: l */
    public final MemberScope3 f2226l;

    /* JADX INFO: renamed from: m */
    public final Function1<KotlinTypeRefiner, KotlinType4> f2227m;

    /* JADX WARN: Multi-variable type inference failed */
    public KotlinTypeFactory4(TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9, MemberScope3 memberScope, Function1<? super KotlinTypeRefiner, ? extends KotlinType4> refinedTypeFactory) {
        Intrinsics.m19859f(constructor, "constructor");
        Intrinsics.m19859f(arguments, "arguments");
        Intrinsics.m19859f(memberScope, "memberScope");
        Intrinsics.m19859f(refinedTypeFactory, "refinedTypeFactory");
        this.f2223i = constructor;
        this.f2224j = arguments;
        this.f2225k = z9;
        this.f2226l = memberScope;
        this.f2227m = refinedTypeFactory;
        if (!(mo2491o() instanceof ErrorScope) || (mo2491o() instanceof ThrowingScope)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + mo2491o() + '\n' + mo2485J0());
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo2483H0() {
        return this.f2224j;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo2484I0() {
        return TypeAttributes2.f2252i.m2640i();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo2485J0() {
        return this.f2223i;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo2486K0() {
        return this.f2225k;
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo2493N0(boolean z9) {
        if (z9 == mo2486K0()) {
            return this;
        }
        return z9 ? new KotlinTypeFactory3(this) : new KotlinTypeFactory2(this);
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo2495P0(TypeAttributes2 newAttributes) {
        Intrinsics.m19859f(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new KotlinTypeFactory5(this, newAttributes);
    }

    @Override // p080I7.KotlinType5
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType4 kotlinType4Invoke = this.f2227m.invoke(kotlinTypeRefiner);
        return kotlinType4Invoke == null ? this : kotlinType4Invoke;
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo2491o() {
        return this.f2226l;
    }
}
