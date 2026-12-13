package p423n8;

import java.util.ArrayList;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.SpecialTypes;
import p009A8.TypeProjection;
import p009A8.TypeProjectionImpl;
import p009A8.TypeSubstitution;
import p009A8.TypeSubstitution3;
import p009A8.TypeSubstitution5;
import p009A8.Variance;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p323e7.Tuples;
import p334f7.Iterables2;
import p334f7._Arrays;
import p488t7.InterfaceC10177a;
import p553z8.LockBasedStorageManager;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: n8.d, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeConstructor4 {

    /* JADX INFO: renamed from: n8.d$a */
    /* JADX INFO: compiled from: CapturedTypeConstructor.kt */
    public static final class a extends Lambda implements InterfaceC10177a<KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TypeProjection f37644e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TypeProjection typeProjection) {
            super(0);
            this.f37644e = typeProjection;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            KotlinType2 type = this.f37644e.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            return type;
        }
    }

    /* JADX INFO: renamed from: n8.d$b */
    /* JADX INFO: compiled from: CapturedTypeConstructor.kt */
    public static final class b extends TypeSubstitution5 {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f37645d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TypeSubstitution3 typeSubstitution3, boolean z9) {
            super(typeSubstitution3);
            this.f37645d = z9;
        }

        @Override // p009A8.TypeSubstitution5, p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: b */
        public boolean mo275b() {
            return this.f37645d;
        }

        @Override // p009A8.TypeSubstitution5, p009A8.TypeSubstitution3
        /* JADX INFO: renamed from: e */
        public TypeProjection mo276e(KotlinType2 key) {
            Intrinsics3.m34267g(key, "key");
            TypeProjection typeProjectionMo276e = super.mo276e(key);
            if (typeProjectionMo276e == null) {
                return null;
            }
            ClassifierDescriptor classifierDescriptorMo290r = key.mo253J0().mo290r();
            return CapturedTypeConstructor4.m35451b(typeProjectionMo276e, classifierDescriptorMo290r instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo290r : null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final TypeProjection m35451b(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null || typeProjection.mo344a() == Variance.INVARIANT) {
            return typeProjection;
        }
        if (typeParameterDescriptor.mo6911n() != typeProjection.mo344a()) {
            return new TypeProjectionImpl(m35452c(typeProjection));
        }
        if (!typeProjection.mo345b()) {
            return new TypeProjectionImpl(typeProjection.getType());
        }
        StorageManager NO_LOCKS = LockBasedStorageManager.f42524e;
        Intrinsics3.m34266f(NO_LOCKS, "NO_LOCKS");
        return new TypeProjectionImpl(new SpecialTypes(NO_LOCKS, new a(typeProjection)));
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType2 m35452c(TypeProjection typeProjection) {
        Intrinsics3.m34267g(typeProjection, "typeProjection");
        return new CapturedTypeConstructor(typeProjection, null, false, null, 14, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m35453d(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        return kotlinType2.mo253J0() instanceof CapturedTypeConstructor2;
    }

    /* JADX INFO: renamed from: e */
    public static final TypeSubstitution3 m35454e(TypeSubstitution3 typeSubstitution3, boolean z9) {
        Intrinsics3.m34267g(typeSubstitution3, "<this>");
        if (!(typeSubstitution3 instanceof TypeSubstitution)) {
            return new b(typeSubstitution3, z9);
        }
        TypeSubstitution typeSubstitution = (TypeSubstitution) typeSubstitution3;
        TypeParameterDescriptor[] typeParameterDescriptorArrM279j = typeSubstitution.m279j();
        List<Tuples> listM28481O0 = _Arrays.m28481O0(typeSubstitution.m278i(), typeSubstitution.m279j());
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28481O0, 10));
        for (Tuples tuples : listM28481O0) {
            arrayList.add(m35451b((TypeProjection) tuples.m27666c(), (TypeParameterDescriptor) tuples.m27667d()));
        }
        return new TypeSubstitution(typeParameterDescriptorArrM279j, (TypeProjection[]) arrayList.toArray(new TypeProjection[0]), z9);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ TypeSubstitution3 m35455f(TypeSubstitution3 typeSubstitution3, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = true;
        }
        return m35454e(typeSubstitution3, z9);
    }
}
