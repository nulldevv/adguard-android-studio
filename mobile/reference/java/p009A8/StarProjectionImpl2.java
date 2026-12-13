package p009A8;

import p019B8.KotlinTypeRefiner;
import p098J7.TypeParameterDescriptor;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A8.V, reason: use source file name */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StarProjectionImpl2 extends TypeProjectionBase {

    /* JADX INFO: renamed from: a */
    public final TypeParameterDescriptor f315a;

    /* JADX INFO: renamed from: b */
    public final Lazy5 f316b;

    /* JADX INFO: renamed from: A8.V$a */
    /* JADX INFO: compiled from: StarProjectionImpl.kt */
    public static final class a extends Lambda implements InterfaceC10177a<KotlinType2> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            return StarProjectionImpl3.m351b(StarProjectionImpl2.this.f315a);
        }
    }

    public StarProjectionImpl2(TypeParameterDescriptor typeParameter) {
        Intrinsics3.m34267g(typeParameter, "typeParameter");
        this.f315a = typeParameter;
        this.f316b = LazyJVM.m27661a(Lazy7.PUBLICATION, new a());
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: a */
    public Variance mo344a() {
        return Variance.OUT_VARIANCE;
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: b */
    public boolean mo345b() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinType2 m348d() {
        return (KotlinType2) this.f316b.getValue();
    }

    @Override // p009A8.TypeProjection
    public KotlinType2 getType() {
        return m348d();
    }

    @Override // p009A8.TypeProjection
    /* JADX INFO: renamed from: q */
    public TypeProjection mo346q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
