package p467v7;

import java.util.ArrayList;
import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.LockBasedStorageManager;
import p071H7.StorageManager;
import p080I7.KotlinType2;
import p080I7.SpecialTypes;
import p080I7.TypeProjection;
import p080I7.TypeProjectionImpl;
import p080I7.TypeSubstitution;
import p080I7.TypeSubstitution3;
import p080I7.TypeSubstitution5;
import p080I7.Variance;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p376m6.Tuples;
import p386n6.Iterables2;
import p386n6._Arrays;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v7.d, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeConstructor4 {

    /* JADX INFO: renamed from: v7.d$a */
    /* JADX INFO: compiled from: CapturedTypeConstructor.kt */
    public static final class a extends Lambda implements InterfaceC0107a<KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeProjection f21164e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TypeProjection typeProjection) {
            super(0);
            this.f21164e = typeProjection;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            KotlinType2 type = this.f21164e.getType();
            Intrinsics.m19858e(type, "getType(...)");
            return type;
        }
    }

    /* JADX INFO: renamed from: v7.d$b */
    /* JADX INFO: compiled from: CapturedTypeConstructor.kt */
    public static final class b extends TypeSubstitution5 {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f21165d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TypeSubstitution3 typeSubstitution3, boolean z9) {
            super(typeSubstitution3);
            this.f21165d = z9;
        }

        @Override // p080I7.TypeSubstitution5, p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: b */
        public boolean mo2507b() {
            return this.f21165d;
        }

        @Override // p080I7.TypeSubstitution5, p080I7.TypeSubstitution3
        /* JADX INFO: renamed from: e */
        public TypeProjection mo2508e(KotlinType2 key) {
            Intrinsics.m19859f(key, "key");
            TypeProjection typeProjectionMo2508e = super.mo2508e(key);
            if (typeProjectionMo2508e == null) {
                return null;
            }
            ClassifierDescriptor classifierDescriptorMo1837q = key.mo2485J0().mo1839w();
            return CapturedTypeConstructor4.m25476b(typeProjectionMo2508e, classifierDescriptorMo1837q instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo1837q : null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final TypeProjection m25476b(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null || typeProjection.mo2574a() == Variance.INVARIANT) {
            return typeProjection;
        }
        if (typeParameterDescriptor.mo5795m() != typeProjection.mo2574a()) {
            return new TypeProjectionImpl(m25477c(typeProjection));
        }
        if (!typeProjection.mo2575b()) {
            return new TypeProjectionImpl(typeProjection.getType());
        }
        StorageManager NO_LOCKS = LockBasedStorageManager.f1949e;
        Intrinsics.m19858e(NO_LOCKS, "NO_LOCKS");
        return new TypeProjectionImpl(new SpecialTypes(NO_LOCKS, new a(typeProjection)));
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType2 m25477c(TypeProjection typeProjection) {
        Intrinsics.m19859f(typeProjection, "typeProjection");
        return new CapturedTypeConstructor(typeProjection, null, false, null, 14, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25478d(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        return kotlinType2.mo2485J0() instanceof CapturedTypeConstructor2;
    }

    /* JADX INFO: renamed from: e */
    public static final TypeSubstitution3 m25479e(TypeSubstitution3 typeSubstitution3, boolean z9) {
        Intrinsics.m19859f(typeSubstitution3, "<this>");
        if (!(typeSubstitution3 instanceof TypeSubstitution)) {
            return new b(typeSubstitution3, z9);
        }
        TypeSubstitution typeSubstitution = (TypeSubstitution) typeSubstitution3;
        TypeParameterDescriptor[] typeParameterDescriptorArrM2511j = typeSubstitution.m2511j();
        List<Tuples> listM22177J0 = _Arrays.m22177J0(typeSubstitution.m2510i(), typeSubstitution.m2511j());
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22177J0, 10));
        for (Tuples tuples : listM22177J0) {
            arrayList.add(m25476b((TypeProjection) tuples.m21610c(), (TypeParameterDescriptor) tuples.m21611d()));
        }
        return new TypeSubstitution(typeParameterDescriptorArrM2511j, (TypeProjection[]) arrayList.toArray(new TypeProjection[0]), z9);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ TypeSubstitution3 m25480f(TypeSubstitution3 typeSubstitution3, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = true;
        }
        return m25479e(typeSubstitution3, z9);
    }
}
