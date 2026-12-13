package p080I7;

import p169S6.Annotations3;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.q, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public class TypeSubstitution5 extends TypeSubstitution3 {

    /* JADX INFO: renamed from: c */
    public final TypeSubstitution3 f2331c;

    public TypeSubstitution5(TypeSubstitution3 substitution) {
        Intrinsics.m19859f(substitution, "substitution");
        this.f2331c = substitution;
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: a */
    public boolean mo2721a() {
        return this.f2331c.mo2721a();
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: b */
    public boolean mo2507b() {
        return this.f2331c.mo2507b();
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: d */
    public Annotations3 mo2745d(Annotations3 annotations) {
        Intrinsics.m19859f(annotations, "annotations");
        return this.f2331c.mo2745d(annotations);
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: e */
    public TypeProjection mo2508e(KotlinType2 key) {
        Intrinsics.m19859f(key, "key");
        return this.f2331c.mo2508e(key);
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: f */
    public boolean mo2509f() {
        return this.f2331c.mo2509f();
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: g */
    public KotlinType2 mo2746g(KotlinType2 topLevelType, Variance position) {
        Intrinsics.m19859f(topLevelType, "topLevelType");
        Intrinsics.m19859f(position, "position");
        return this.f2331c.mo2746g(topLevelType, position);
    }
}
