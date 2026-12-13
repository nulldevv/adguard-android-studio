package p009A8;

import java.util.List;
import p019B8.KotlinTypeRefiner;
import p029C8.ErrorScope;
import p029C8.ThrowingScope;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.P, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypeFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinTypeFactory4 extends KotlinType4 {

    /* JADX INFO: renamed from: i */
    public final TypeConstructor f306i;

    /* JADX INFO: renamed from: j */
    public final List<TypeProjection> f307j;

    /* JADX INFO: renamed from: k */
    public final boolean f308k;

    /* JADX INFO: renamed from: l */
    public final MemberScope3 f309l;

    /* JADX INFO: renamed from: m */
    public final Function1<KotlinTypeRefiner, KotlinType4> f310m;

    /* JADX WARN: Multi-variable type inference failed */
    public KotlinTypeFactory4(TypeConstructor constructor, List<? extends TypeProjection> arguments, boolean z9, MemberScope3 memberScope, Function1<? super KotlinTypeRefiner, ? extends KotlinType4> refinedTypeFactory) {
        Intrinsics3.m34267g(constructor, "constructor");
        Intrinsics3.m34267g(arguments, "arguments");
        Intrinsics3.m34267g(memberScope, "memberScope");
        Intrinsics3.m34267g(refinedTypeFactory, "refinedTypeFactory");
        this.f306i = constructor;
        this.f307j = arguments;
        this.f308k = z9;
        this.f309l = memberScope;
        this.f310m = refinedTypeFactory;
        if (!(mo259p() instanceof ErrorScope) || (mo259p() instanceof ThrowingScope)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + mo259p() + '\n' + mo253J0());
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: H0 */
    public List<TypeProjection> mo251H0() {
        return this.f307j;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: I0 */
    public TypeAttributes2 mo252I0() {
        return TypeAttributes2.f335i.m411i();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: J0 */
    public TypeConstructor mo253J0() {
        return this.f306i;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: K0 */
    public boolean mo254K0() {
        return this.f308k;
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: Q0 */
    public KotlinType4 mo262N0(boolean z9) {
        if (z9 == mo254K0()) {
            return this;
        }
        return z9 ? new KotlinTypeFactory3(this) : new KotlinTypeFactory2(this);
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: R0 */
    public KotlinType4 mo264P0(TypeAttributes2 newAttributes) {
        Intrinsics3.m34267g(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new KotlinTypeFactory5(this, newAttributes);
    }

    @Override // p009A8.KotlinType5
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public KotlinType4 mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        KotlinType4 kotlinType4Invoke = this.f310m.invoke(kotlinTypeRefiner);
        return kotlinType4Invoke == null ? this : kotlinType4Invoke;
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo259p() {
        return this.f309l;
    }
}
