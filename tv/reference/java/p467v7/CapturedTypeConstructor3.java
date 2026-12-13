package p467v7;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeProjection;
import p080I7.Variance;
import p089J7.KotlinTypeRefiner;
import p089J7.NewCapturedType2;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v7.c, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeConstructor3 implements CapturedTypeConstructor2 {

    /* JADX INFO: renamed from: a */
    public final TypeProjection f21162a;

    /* JADX INFO: renamed from: b */
    public NewCapturedType2 f21163b;

    public CapturedTypeConstructor3(TypeProjection projection) {
        Intrinsics.m19859f(projection, "projection");
        this.f21162a = projection;
        mo3067b().mo2574a();
        Variance variance = Variance.INVARIANT;
    }

    @Override // p467v7.CapturedTypeConstructor2
    /* JADX INFO: renamed from: b */
    public TypeProjection mo3067b() {
        return this.f21162a;
    }

    /* JADX INFO: renamed from: c */
    public Void m25471c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final NewCapturedType2 m25472d() {
        return this.f21163b;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor3 mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo2576p = mo3067b().mo2576p(kotlinTypeRefiner);
        Intrinsics.m19858e(typeProjectionMo2576p, "refine(...)");
        return new CapturedTypeConstructor3(typeProjectionMo2576p);
    }

    /* JADX INFO: renamed from: f */
    public final void m25474f(NewCapturedType2 newCapturedType2) {
        this.f21163b = newCapturedType2;
    }

    @Override // p080I7.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections5.m22325m();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo2519n() {
        KotlinBuiltIns kotlinBuiltInsMo2519n = mo3067b().getType().mo2485J0().mo2519n();
        Intrinsics.m19858e(kotlinBuiltInsMo2519n, "getBuiltIns(...)");
        return kotlinBuiltInsMo2519n;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: o */
    public Collection<KotlinType2> mo2520o() {
        KotlinType2 type = mo3067b().mo2574a() == Variance.OUT_VARIANCE ? mo3067b().getType() : mo2519n().m4908I();
        Intrinsics.m19856c(type);
        return CollectionsJVM.m22317e(type);
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo1839w() {
        return (ClassifierDescriptor) m25471c();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: r */
    public boolean mo1838r() {
        return false;
    }

    public String toString() {
        return "CapturedTypeConstructor(" + mo3067b() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
