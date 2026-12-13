package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeUsage;
import p009A8.Variance;
import p098J7.DeclarationDescriptor;
import p098J7.SourceElement;
import p128M7.AbstractLazyTypeParameterDescriptor;
import p218V7.LazyJavaAnnotations;
import p218V7.context4;
import p238X7.JavaTypeAttributes2;
import p258Z7.InterfaceC2699y;
import p258Z7.javaTypes4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W7.n, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* JADX INFO: renamed from: r */
    public final context4 f11971r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2699y f11972s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaTypeParameterDescriptor(context4 c10, InterfaceC2699y javaTypeParameter, int i10, DeclarationDescriptor containingDeclaration) {
        super(c10.m12756e(), containingDeclaration, new LazyJavaAnnotations(c10, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), Variance.INVARIANT, false, i10, SourceElement.f5860a, c10.m12752a().m12737v());
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(javaTypeParameter, "javaTypeParameter");
        Intrinsics3.m34267g(containingDeclaration, "containingDeclaration");
        this.f11971r = c10;
        this.f11972s = javaTypeParameter;
    }

    @Override // p128M7.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: G0 */
    public List<KotlinType2> mo8016G0(List<? extends KotlinType2> bounds) {
        Intrinsics3.m34267g(bounds, "bounds");
        return this.f11971r.m12752a().m12733r().m14513i(this, bounds, this.f11971r);
    }

    @Override // p128M7.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: H0 */
    public void mo7978H0(KotlinType2 type) {
        Intrinsics3.m34267g(type, "type");
    }

    @Override // p128M7.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: I0 */
    public List<KotlinType2> mo7979I0() {
        return m13320J0();
    }

    /* JADX INFO: renamed from: J0 */
    public final List<KotlinType2> m13320J0() {
        Collection<javaTypes4> upperBounds = this.f11972s.getUpperBounds();
        if (upperBounds.isEmpty()) {
            KotlinType4 kotlinType4M3985i = this.f11971r.m12755d().mo1431o().m3985i();
            Intrinsics3.m34266f(kotlinType4M3985i, "getAnyType(...)");
            KotlinType4 kotlinType4M3967I = this.f11971r.m12755d().mo1431o().m3967I();
            Intrinsics3.m34266f(kotlinType4M3967I, "getNullableAnyType(...)");
            return CollectionsJVM.m28616e(KotlinTypeFactory.m299d(kotlinType4M3985i, kotlinType4M3967I));
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f11971r.m12758g().m13600o((javaTypes4) it.next(), JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }
}
