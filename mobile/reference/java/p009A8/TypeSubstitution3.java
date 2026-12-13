package p009A8;

import p108K7.Annotations3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.o0, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TypeSubstitution3 {

    /* JADX INFO: renamed from: a */
    public static final b f408a = new b(null);

    /* JADX INFO: renamed from: b */
    public static final TypeSubstitution3 f409b = new a();

    /* JADX INFO: renamed from: A8.o0$a */
    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a extends TypeSubstitution3 {
        @Override // p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ TypeProjection mo276e(KotlinType2 kotlinType2) {
            return (TypeProjection) m521i(kotlinType2);
        }

        @Override // p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: f */
        public boolean mo277f() {
            return true;
        }

        /* JADX INFO: renamed from: i */
        public Void m521i(KotlinType2 key) {
            Intrinsics3.m34267g(key, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    /* JADX INFO: renamed from: A8.o0$b */
    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: A8.o0$c */
    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class c extends TypeSubstitution3 {
        public c() {
        }

        @Override // p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: a */
        public boolean mo494a() {
            return false;
        }

        @Override // p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: b */
        public boolean mo275b() {
            return false;
        }

        @Override // p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: d */
        public Annotations3 mo518d(Annotations3 annotations) {
            Intrinsics3.m34267g(annotations, "annotations");
            return TypeSubstitution3.this.mo518d(annotations);
        }

        @Override // p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: e */
        public TypeProjection mo276e(KotlinType2 key) {
            Intrinsics3.m34267g(key, "key");
            return TypeSubstitution3.this.mo276e(key);
        }

        @Override // p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: f */
        public boolean mo277f() {
            return TypeSubstitution3.this.mo277f();
        }

        @Override // p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: g */
        public KotlinType2 mo519g(KotlinType2 topLevelType, Variance position) {
            Intrinsics3.m34267g(topLevelType, "topLevelType");
            Intrinsics3.m34267g(position, "position");
            return TypeSubstitution3.this.mo519g(topLevelType, position);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo494a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo275b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final TypeSubstitutor m517c() {
        TypeSubstitutor typeSubstitutorM540g = TypeSubstitutor.m540g(this);
        Intrinsics3.m34266f(typeSubstitutorM540g, "create(...)");
        return typeSubstitutorM540g;
    }

    /* JADX INFO: renamed from: d */
    public Annotations3 mo518d(Annotations3 annotations) {
        Intrinsics3.m34267g(annotations, "annotations");
        return annotations;
    }

    /* JADX INFO: renamed from: e */
    public abstract TypeProjection mo276e(KotlinType2 kotlinType2);

    /* JADX INFO: renamed from: f */
    public boolean mo277f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public KotlinType2 mo519g(KotlinType2 topLevelType, Variance position) {
        Intrinsics3.m34267g(topLevelType, "topLevelType");
        Intrinsics3.m34267g(position, "position");
        return topLevelType;
    }

    /* JADX INFO: renamed from: h */
    public final TypeSubstitution3 m520h() {
        return new c();
    }
}
