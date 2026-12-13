package p080I7;

import p016B6.InterfaceC0107a;
import p089J7.KotlinTypeRefiner;
import p160R6.TypeParameterDescriptor;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I7.V, reason: use source file name */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StarProjectionImpl2 extends TypeProjectionBase {

    /* JADX INFO: renamed from: a */
    public final TypeParameterDescriptor f2232a;

    /* JADX INFO: renamed from: b */
    public final Lazy5 f2233b;

    /* JADX INFO: renamed from: I7.V$a */
    /* JADX INFO: compiled from: StarProjectionImpl.kt */
    public static final class a extends Lambda implements InterfaceC0107a<KotlinType2> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            return StarProjectionImpl3.m2581b(StarProjectionImpl2.this.f2232a);
        }
    }

    public StarProjectionImpl2(TypeParameterDescriptor typeParameter) {
        Intrinsics.m19859f(typeParameter, "typeParameter");
        this.f2232a = typeParameter;
        this.f2233b = LazyJVM.m21606b(Lazy7.PUBLICATION, new a());
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: a */
    public Variance mo2574a() {
        return Variance.OUT_VARIANCE;
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: b */
    public boolean mo2575b() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType2 m2578d() {
        return (KotlinType2) this.f2233b.getValue();
    }

    @Override // p080I7.TypeProjection
    public KotlinType2 getType() {
        return m2578d();
    }

    @Override // p080I7.TypeProjection
    /* JADX INFO: renamed from: p */
    public TypeProjection mo2576p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
