package p080I7;

import p169S6.Annotations3;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.o0, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TypeSubstitution3 {

    /* JADX INFO: renamed from: a */
    public static final b f2325a = new b(null);

    /* JADX INFO: renamed from: b */
    public static final TypeSubstitution3 f2326b = new a();

    /* JADX INFO: renamed from: I7.o0$a */
    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a extends TypeSubstitution3 {
        @Override // p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ TypeProjection mo2508e(KotlinType2 kotlinType2) {
            return (TypeProjection) m2748i(kotlinType2);
        }

        @Override // p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: f */
        public boolean mo2509f() {
            return true;
        }

        /* JADX INFO: renamed from: i */
        public Void m2748i(KotlinType2 key) {
            Intrinsics.m19859f(key, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    /* JADX INFO: renamed from: I7.o0$b */
    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I7.o0$c */
    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class c extends TypeSubstitution3 {
        public c() {
        }

        @Override // p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: a */
        public boolean mo2721a() {
            return false;
        }

        @Override // p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: b */
        public boolean mo2507b() {
            return false;
        }

        @Override // p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: d */
        public Annotations3 mo2745d(Annotations3 annotations) {
            Intrinsics.m19859f(annotations, "annotations");
            return TypeSubstitution3.this.mo2745d(annotations);
        }

        @Override // p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: e */
        public TypeProjection mo2508e(KotlinType2 key) {
            Intrinsics.m19859f(key, "key");
            return TypeSubstitution3.this.mo2508e(key);
        }

        @Override // p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: f */
        public boolean mo2509f() {
            return TypeSubstitution3.this.mo2509f();
        }

        @Override // p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: g */
        public KotlinType2 mo2746g(KotlinType2 topLevelType, Variance position) {
            Intrinsics.m19859f(topLevelType, "topLevelType");
            Intrinsics.m19859f(position, "position");
            return TypeSubstitution3.this.mo2746g(topLevelType, position);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo2721a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo2507b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final TypeSubstitutor m2744c() {
        TypeSubstitutor typeSubstitutorM2767g = TypeSubstitutor.m2767g(this);
        Intrinsics.m19858e(typeSubstitutorM2767g, "create(...)");
        return typeSubstitutorM2767g;
    }

    /* JADX INFO: renamed from: d */
    public Annotations3 mo2745d(Annotations3 annotations) {
        Intrinsics.m19859f(annotations, "annotations");
        return annotations;
    }

    /* JADX INFO: renamed from: e */
    public abstract TypeProjection mo2508e(KotlinType2 kotlinType2);

    /* JADX INFO: renamed from: f */
    public boolean mo2509f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public KotlinType2 mo2746g(KotlinType2 topLevelType, Variance position) {
        Intrinsics.m19859f(topLevelType, "topLevelType");
        Intrinsics.m19859f(position, "position");
        return topLevelType;
    }

    /* JADX INFO: renamed from: h */
    public final TypeSubstitution3 m2747h() {
        return new c();
    }
}
