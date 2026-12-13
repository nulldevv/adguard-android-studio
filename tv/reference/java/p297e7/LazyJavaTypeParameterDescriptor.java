package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeUsage;
import p080I7.Variance;
import p160R6.DeclarationDescriptor;
import p160R6.SourceElement;
import p187U6.AbstractLazyTypeParameterDescriptor;
import p287d7.LazyJavaAnnotations;
import p287d7.context6;
import p307f7.JavaTypeAttributes2;
import p327h7.InterfaceC5548y;
import p327h7.javaTypes4;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e7.n, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* JADX INFO: renamed from: r */
    public final context6 f13073r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC5548y f13074s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaTypeParameterDescriptor(context6 c9, InterfaceC5548y javaTypeParameter, int i9, DeclarationDescriptor containingDeclaration) {
        super(c9.m14416e(), containingDeclaration, new LazyJavaAnnotations(c9, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), Variance.INVARIANT, false, i9, SourceElement.f5097a, c9.m14412a().m14397v());
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(javaTypeParameter, "javaTypeParameter");
        Intrinsics.m19859f(containingDeclaration, "containingDeclaration");
        this.f13073r = c9;
        this.f13074s = javaTypeParameter;
    }

    @Override // p187U6.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: G0 */
    public List<KotlinType2> mo6711G0(List<? extends KotlinType2> bounds) {
        Intrinsics.m19859f(bounds, "bounds");
        return this.f13073r.m14412a().m14393r().m15748i(this, bounds, this.f13073r);
    }

    @Override // p187U6.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: H0 */
    public void mo1938H0(KotlinType2 type) {
        Intrinsics.m19859f(type, "type");
    }

    @Override // p187U6.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: I0 */
    public List<KotlinType2> mo1939I0() {
        return m14728J0();
    }

    /* JADX INFO: renamed from: J0 */
    public final List<KotlinType2> m14728J0() {
        Collection<javaTypes4> upperBounds = this.f13074s.getUpperBounds();
        if (upperBounds.isEmpty()) {
            KotlinType4 kotlinType4M4926i = this.f13073r.m14415d().mo3424n().m4926i();
            Intrinsics.m19858e(kotlinType4M4926i, "getAnyType(...)");
            KotlinType4 kotlinType4M4908I = this.f13073r.m14415d().mo3424n().m4908I();
            Intrinsics.m19858e(kotlinType4M4908I, "getNullableAnyType(...)");
            return CollectionsJVM.m22317e(KotlinTypeFactory.m2529d(kotlinType4M4926i, kotlinType4M4908I));
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f13073r.m14418g().m14959o((javaTypes4) it.next(), JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }
}
