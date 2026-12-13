package p423n8;

import ch.qos.logback.core.CoreConstants;
import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeProjection;
import p009A8.Variance;
import p019B8.KotlinTypeRefiner;
import p019B8.NewCapturedType2;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: n8.c, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeConstructor3 implements CapturedTypeConstructor2 {

    /* JADX INFO: renamed from: a */
    public final TypeProjection f37642a;

    /* JADX INFO: renamed from: b */
    public NewCapturedType2 f37643b;

    public CapturedTypeConstructor3(TypeProjection projection) {
        Intrinsics3.m34267g(projection, "projection");
        this.f37642a = projection;
        mo881b().mo344a();
        Variance variance = Variance.INVARIANT;
    }

    @Override // p423n8.CapturedTypeConstructor2
    /* JADX INFO: renamed from: b */
    public TypeProjection mo881b() {
        return this.f37642a;
    }

    /* JADX INFO: renamed from: c */
    public Void m35446c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final NewCapturedType2 m35447d() {
        return this.f37643b;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public CapturedTypeConstructor3 mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo346q = mo881b().mo346q(kotlinTypeRefiner);
        Intrinsics3.m34266f(typeProjectionMo346q, "refine(...)");
        return new CapturedTypeConstructor3(typeProjectionMo346q);
    }

    /* JADX INFO: renamed from: f */
    public final void m35449f(NewCapturedType2 newCapturedType2) {
        this.f37643b = newCapturedType2;
    }

    @Override // p009A8.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections4.m28624m();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo287o() {
        KotlinBuiltIns kotlinBuiltInsMo287o = mo881b().getType().mo253J0().mo287o();
        Intrinsics3.m34266f(kotlinBuiltInsMo287o, "getBuiltIns(...)");
        return kotlinBuiltInsMo287o;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: p */
    public Collection<KotlinType2> mo288p() {
        KotlinType2 type = mo881b().mo344a() == Variance.OUT_VARIANCE ? mo881b().getType() : mo287o().m3967I();
        Intrinsics3.m34264d(type);
        return CollectionsJVM.m28616e(type);
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: r */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo290r() {
        return (ClassifierDescriptor) m35446c();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: s */
    public boolean mo291s() {
        return false;
    }

    public String toString() {
        return "CapturedTypeConstructor(" + mo881b() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
