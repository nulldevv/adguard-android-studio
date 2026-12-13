package p089J7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p079I6.KDeclarationContainer;
import p080I7.AbstractTypePreparator;
import p080I7.IntersectionTypeConstructor;
import p080I7.KotlinType;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinTypeFactory;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeUtils;
import p080I7.TypeWithEnhancement4;
import p080I7.Variance;
import p116M7.EnumC0993b;
import p116M7.InterfaceC1000i;
import p125N7.TypeUtils2;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6.Iterables2;
import p467v7.CapturedTypeConstructor3;
import p477w7.IntegerValueTypeConstructor;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J7.f, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypePreparator.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinTypePreparator extends AbstractTypePreparator {

    /* JADX INFO: renamed from: J7.f$a */
    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    public static final class a extends KotlinTypePreparator {

        /* JADX INFO: renamed from: a */
        public static final a f2459a = new a();
    }

    /* JADX INFO: renamed from: J7.f$b */
    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    public /* synthetic */ class b extends FunctionReference implements Function1<InterfaceC1000i, KotlinType5> {
        public b(Object obj) {
            super(1, obj);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "prepareType";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(KotlinTypePreparator.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final KotlinType5 invoke(InterfaceC1000i p9) {
            Intrinsics.m19859f(p9, "p0");
            return ((KotlinTypePreparator) this.receiver).mo2712a(p9);
        }
    }

    @Override // p080I7.AbstractTypePreparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public KotlinType5 mo2712a(InterfaceC1000i type) {
        KotlinType5 kotlinType5M2529d;
        Intrinsics.m19859f(type, "type");
        if (!(type instanceof KotlinType2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        KotlinType5 kotlinType5Mo2526M0 = ((KotlinType2) type).mo2526M0();
        if (kotlinType5Mo2526M0 instanceof KotlinType4) {
            kotlinType5M2529d = m3048c((KotlinType4) kotlinType5Mo2526M0);
        } else {
            if (!(kotlinType5Mo2526M0 instanceof KotlinType)) {
                throw new NoWhenBranchMatchedException();
            }
            KotlinType kotlinType = (KotlinType) kotlinType5Mo2526M0;
            KotlinType4 kotlinType4M3048c = m3048c(kotlinType.m2488R0());
            KotlinType4 kotlinType4M3048c2 = m3048c(kotlinType.m2489S0());
            kotlinType5M2529d = (kotlinType4M3048c == kotlinType.m2488R0() && kotlinType4M3048c2 == kotlinType.m2489S0()) ? kotlinType5Mo2526M0 : KotlinTypeFactory.m2529d(kotlinType4M3048c, kotlinType4M3048c2);
        }
        return TypeWithEnhancement4.m2828c(kotlinType5M2529d, kotlinType5Mo2526M0, new b(this));
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType4 m3048c(KotlinType4 kotlinType4) {
        KotlinType2 type;
        TypeConstructor typeConstructorMo2485J0 = kotlinType4.mo2485J0();
        IntersectionTypeConstructor intersectionTypeConstructorM2518i = null;
        kotlinType5Mo2526M0 = null;
        KotlinType5 kotlinType5Mo2526M0 = null;
        if (typeConstructorMo2485J0 instanceof CapturedTypeConstructor3) {
            CapturedTypeConstructor3 capturedTypeConstructor3 = (CapturedTypeConstructor3) typeConstructorMo2485J0;
            TypeProjection typeProjectionMo3067b = capturedTypeConstructor3.mo3067b();
            if (typeProjectionMo3067b.mo2574a() != Variance.IN_VARIANCE) {
                typeProjectionMo3067b = null;
            }
            if (typeProjectionMo3067b != null && (type = typeProjectionMo3067b.getType()) != null) {
                kotlinType5Mo2526M0 = type.mo2526M0();
            }
            KotlinType5 kotlinType5 = kotlinType5Mo2526M0;
            if (capturedTypeConstructor3.m25472d() == null) {
                TypeProjection typeProjectionMo3067b2 = capturedTypeConstructor3.mo3067b();
                Collection<KotlinType2> collectionMo2520o = capturedTypeConstructor3.mo2520o();
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo2520o, 10));
                Iterator<T> it = collectionMo2520o.iterator();
                while (it.hasNext()) {
                    arrayList.add(((KotlinType2) it.next()).mo2526M0());
                }
                capturedTypeConstructor3.m25474f(new NewCapturedType2(typeProjectionMo3067b2, arrayList, null, 4, null));
            }
            EnumC0993b enumC0993b = EnumC0993b.FOR_SUBTYPING;
            NewCapturedType2 newCapturedType2M25472d = capturedTypeConstructor3.m25472d();
            Intrinsics.m19856c(newCapturedType2M25472d);
            return new NewCapturedType(enumC0993b, newCapturedType2M25472d, kotlinType5, kotlinType4.mo2484I0(), kotlinType4.mo2486K0(), false, 32, null);
        }
        boolean z9 = false;
        if (typeConstructorMo2485J0 instanceof IntegerValueTypeConstructor) {
            Collection<KotlinType2> collectionMo2520o2 = ((IntegerValueTypeConstructor) typeConstructorMo2485J0).mo2520o();
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(collectionMo2520o2, 10));
            Iterator<T> it2 = collectionMo2520o2.iterator();
            while (it2.hasNext()) {
                KotlinType2 kotlinType2M2811p = TypeUtils.m2811p((KotlinType2) it2.next(), kotlinType4.mo2486K0());
                Intrinsics.m19858e(kotlinType2M2811p, "makeNullableAsSpecified(...)");
                arrayList2.add(kotlinType2M2811p);
            }
            return KotlinTypeFactory.m2535k(kotlinType4.mo2484I0(), new IntersectionTypeConstructor(arrayList2), Collections5.m22325m(), false, kotlinType4.mo2491o());
        }
        if (!(typeConstructorMo2485J0 instanceof IntersectionTypeConstructor) || !kotlinType4.mo2486K0()) {
            return kotlinType4;
        }
        IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorMo2485J0;
        Collection<KotlinType2> collectionMo2520o3 = intersectionTypeConstructor.mo2520o();
        ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(collectionMo2520o3, 10));
        Iterator<T> it3 = collectionMo2520o3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(TypeUtils2.m4687w((KotlinType2) it3.next()));
            z9 = true;
        }
        if (z9) {
            KotlinType2 kotlinType2M2515e = intersectionTypeConstructor.m2515e();
            intersectionTypeConstructorM2518i = new IntersectionTypeConstructor(arrayList3).m2518i(kotlinType2M2515e != null ? TypeUtils2.m4687w(kotlinType2M2515e) : null);
        }
        if (intersectionTypeConstructorM2518i != null) {
            intersectionTypeConstructor = intersectionTypeConstructorM2518i;
        }
        return intersectionTypeConstructor.m2514d();
    }
}
