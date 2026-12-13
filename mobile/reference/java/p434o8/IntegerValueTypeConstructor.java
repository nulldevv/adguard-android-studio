package p434o8;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p019B8.KotlinTypeRefiner;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.TypeParameterDescriptor;
import p334f7.Collections4;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.p, reason: use source file name */
/* JADX INFO: compiled from: IntegerValueTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntegerValueTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a */
    public final long f38861a;

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor f38862b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<KotlinType2> f38863c;

    /* JADX INFO: renamed from: c */
    public Void m36826c() {
        return null;
    }

    @Override // p009A8.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections4.m28624m();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo287o() {
        return this.f38862b.mo1431o();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: p */
    public Collection<KotlinType2> mo288p() {
        return this.f38863c;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: q */
    public TypeConstructor mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: r */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo290r() {
        return (ClassifierDescriptor) m36826c();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: s */
    public boolean mo291s() {
        return false;
    }

    public String toString() {
        return "IntegerValueType(" + this.f38861a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
