package p009A8;

import p108K7.Annotations3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.q, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public class TypeSubstitution5 extends TypeSubstitution3 {

    /* JADX INFO: renamed from: c */
    public final TypeSubstitution3 f414c;

    public TypeSubstitution5(TypeSubstitution3 substitution) {
        Intrinsics3.m34267g(substitution, "substitution");
        this.f414c = substitution;
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: a */
    public boolean mo494a() {
        return this.f414c.mo494a();
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: b */
    public boolean mo275b() {
        return this.f414c.mo275b();
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: d */
    public Annotations3 mo518d(Annotations3 annotations) {
        Intrinsics3.m34267g(annotations, "annotations");
        return this.f414c.mo518d(annotations);
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: e */
    public TypeProjection mo276e(KotlinType2 key) {
        Intrinsics3.m34267g(key, "key");
        return this.f414c.mo276e(key);
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: f */
    public boolean mo277f() {
        return this.f414c.mo277f();
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: g */
    public KotlinType2 mo519g(KotlinType2 topLevelType, Variance position) {
        Intrinsics3.m34267g(topLevelType, "topLevelType");
        Intrinsics3.m34267g(position, "position");
        return this.f414c.mo519g(topLevelType, position);
    }
}
