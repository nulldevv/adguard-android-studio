package p080I7;

import p007A6.JvmPlatformAnnotations;
import p169S6.Annotations3;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.u, reason: use source file name */
/* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DisjointKeysUnionTypeSubstitution extends TypeSubstitution3 {

    /* JADX INFO: renamed from: e */
    public static final a f2341e = new a(null);

    /* JADX INFO: renamed from: c */
    public final TypeSubstitution3 f2342c;

    /* JADX INFO: renamed from: d */
    public final TypeSubstitution3 f2343d;

    /* JADX INFO: renamed from: I7.u$a */
    /* JADX INFO: compiled from: DisjointKeysUnionTypeSubstitution.kt */
    public static final class a {
        public a() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final TypeSubstitution3 m2822a(TypeSubstitution3 first, TypeSubstitution3 second) {
            Intrinsics.m19859f(first, "first");
            Intrinsics.m19859f(second, "second");
            if (first.mo2509f()) {
                return second;
            }
            return second.mo2509f() ? first : new DisjointKeysUnionTypeSubstitution(first, second, null);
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
    public static final TypeSubstitution3 m2821i(TypeSubstitution3 typeSubstitution3, TypeSubstitution3 typeSubstitution4) {
        return f2341e.m2822a(typeSubstitution3, typeSubstitution4);
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: a */
    public boolean mo2721a() {
        return this.f2342c.mo2721a() || this.f2343d.mo2721a();
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: b */
    public boolean mo2507b() {
        return this.f2342c.mo2507b() || this.f2343d.mo2507b();
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: d */
    public Annotations3 mo2745d(Annotations3 annotations) {
        Intrinsics.m19859f(annotations, "annotations");
        return this.f2343d.mo2745d(this.f2342c.mo2745d(annotations));
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: e */
    public TypeProjection mo2508e(KotlinType2 key) {
        Intrinsics.m19859f(key, "key");
        TypeProjection typeProjectionMo2508e = this.f2342c.mo2508e(key);
        return typeProjectionMo2508e == null ? this.f2343d.mo2508e(key) : typeProjectionMo2508e;
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: f */
    public boolean mo2509f() {
        return false;
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: g */
    public KotlinType2 mo2746g(KotlinType2 topLevelType, Variance position) {
        Intrinsics.m19859f(topLevelType, "topLevelType");
        Intrinsics.m19859f(position, "position");
        return this.f2343d.mo2746g(this.f2342c.mo2746g(topLevelType, position), position);
    }

    public DisjointKeysUnionTypeSubstitution(TypeSubstitution3 typeSubstitution3, TypeSubstitution3 typeSubstitution4) {
        this.f2342c = typeSubstitution3;
        this.f2343d = typeSubstitution4;
    }
}
