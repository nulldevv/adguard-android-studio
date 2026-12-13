package p477w7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p089J7.KotlinTypeRefiner;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.TypeParameterDescriptor;
import p386n6.Collections5;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.p, reason: use source file name */
/* JADX INFO: compiled from: IntegerValueTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntegerValueTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a */
    public final long f21309a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f21310b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<KotlinType2> f21311c;

    /* JADX INFO: renamed from: c */
    public Void m25683c() {
        return null;
    }

    @Override // p080I7.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections5.m22325m();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo2519n() {
        return this.f21310b.mo3424n();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: o */
    public Collection<KotlinType2> mo2520o() {
        return this.f21311c;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: p */
    public TypeConstructor mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo1839w() {
        return (ClassifierDescriptor) m25683c();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: r */
    public boolean mo1838r() {
        return false;
    }

    public String toString() {
        return "IntegerValueType(" + this.f21309a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
