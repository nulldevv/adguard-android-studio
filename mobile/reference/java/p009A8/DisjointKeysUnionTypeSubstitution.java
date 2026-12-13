package p009A8;

import p108K7.Annotations3;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.u, reason: use source file name */
/* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DisjointKeysUnionTypeSubstitution extends TypeSubstitution3 {

    /* JADX INFO: renamed from: e */
    public static final a f424e = new a(null);

    /* JADX INFO: renamed from: c */
    public final TypeSubstitution3 f425c;

    /* JADX INFO: renamed from: d */
    public final TypeSubstitution3 f426d;

    /* JADX INFO: renamed from: A8.u$a */
    /* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
    public static final class a {
        public a() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final TypeSubstitution3 m595a(TypeSubstitution3 first, TypeSubstitution3 second) {
            Intrinsics3.m34267g(first, "first");
            Intrinsics3.m34267g(second, "second");
            if (first.mo277f()) {
                return second;
            }
            return second.mo277f() ? first : new DisjointKeysUnionTypeSubstitution(first, second, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ DisjointKeysUnionTypeSubstitution(TypeSubstitution3 typeSubstitution3, TypeSubstitution3 typeSubstitution4, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeSubstitution3, typeSubstitution4);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final TypeSubstitution3 m594i(TypeSubstitution3 typeSubstitution3, TypeSubstitution3 typeSubstitution4) {
        return f424e.m595a(typeSubstitution3, typeSubstitution4);
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: a */
    public boolean mo494a() {
        return this.f425c.mo494a() || this.f426d.mo494a();
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: b */
    public boolean mo275b() {
        return this.f425c.mo275b() || this.f426d.mo275b();
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: d */
    public Annotations3 mo518d(Annotations3 annotations) {
        Intrinsics3.m34267g(annotations, "annotations");
        return this.f426d.mo518d(this.f425c.mo518d(annotations));
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: e */
    public TypeProjection mo276e(KotlinType2 key) {
        Intrinsics3.m34267g(key, "key");
        TypeProjection typeProjectionMo276e = this.f425c.mo276e(key);
        return typeProjectionMo276e == null ? this.f426d.mo276e(key) : typeProjectionMo276e;
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: f */
    public boolean mo277f() {
        return false;
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: g */
    public KotlinType2 mo519g(KotlinType2 topLevelType, Variance position) {
        Intrinsics3.m34267g(topLevelType, "topLevelType");
        Intrinsics3.m34267g(position, "position");
        return this.f426d.mo519g(this.f425c.mo519g(topLevelType, position), position);
    }

    public DisjointKeysUnionTypeSubstitution(TypeSubstitution3 typeSubstitution3, TypeSubstitution3 typeSubstitution4) {
        this.f425c = typeSubstitution3;
        this.f426d = typeSubstitution4;
    }
}
