package p019B8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p008A7.KDeclarationContainer;
import p009A8.AbstractTypePreparator;
import p009A8.IntersectionTypeConstructor;
import p009A8.KotlinType;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinTypeFactory;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeUtils;
import p009A8.TypeWithEnhancement4;
import p009A8.Variance;
import p049E8.EnumC0504b;
import p049E8.InterfaceC0511i;
import p059F8.TypeUtils2;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Iterables2;
import p423n8.CapturedTypeConstructor3;
import p434o8.IntegerValueTypeConstructor;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B8.f, reason: use source file name */
/* JADX INFO: compiled from: KotlinTypePreparator.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinTypePreparator extends AbstractTypePreparator {

    /* JADX INFO: renamed from: B8.f$a */
    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    public static final class a extends KotlinTypePreparator {

        /* JADX INFO: renamed from: a */
        public static final a f561a = new a();
    }

    /* JADX INFO: renamed from: B8.f$b */
    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    public /* synthetic */ class b extends FunctionReference implements Function1<InterfaceC0511i, KotlinType5> {
        public b(Object obj) {
            super(1, obj);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final KotlinType5 invoke(InterfaceC0511i p10) {
            Intrinsics3.m34267g(p10, "p0");
            return ((KotlinTypePreparator) this.receiver).mo485a(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "prepareType";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(KotlinTypePreparator.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
        }
    }

    @Override // p009A8.AbstractTypePreparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public KotlinType5 mo485a(InterfaceC0511i type) {
        KotlinType5 kotlinType5M299d;
        Intrinsics3.m34267g(type, "type");
        if (!(type instanceof KotlinType2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        KotlinType5 kotlinType5Mo296M0 = ((KotlinType2) type).mo296M0();
        if (kotlinType5Mo296M0 instanceof KotlinType4) {
            kotlinType5M299d = m862c((KotlinType4) kotlinType5Mo296M0);
        } else {
            if (!(kotlinType5Mo296M0 instanceof KotlinType)) {
                throw new NoWhenBranchMatchedException();
            }
            KotlinType kotlinType = (KotlinType) kotlinType5Mo296M0;
            KotlinType4 kotlinType4M862c = m862c(kotlinType.m256R0());
            KotlinType4 kotlinType4M862c2 = m862c(kotlinType.m257S0());
            kotlinType5M299d = (kotlinType4M862c == kotlinType.m256R0() && kotlinType4M862c2 == kotlinType.m257S0()) ? kotlinType5Mo296M0 : KotlinTypeFactory.m299d(kotlinType4M862c, kotlinType4M862c2);
        }
        return TypeWithEnhancement4.m601c(kotlinType5M299d, kotlinType5Mo296M0, new b(this));
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType4 m862c(KotlinType4 kotlinType4) {
        KotlinType2 type;
        TypeConstructor typeConstructorMo253J0 = kotlinType4.mo253J0();
        IntersectionTypeConstructor intersectionTypeConstructorM286i = null;
        kotlinType5Mo296M0 = null;
        KotlinType5 kotlinType5Mo296M0 = null;
        if (typeConstructorMo253J0 instanceof CapturedTypeConstructor3) {
            CapturedTypeConstructor3 capturedTypeConstructor3 = (CapturedTypeConstructor3) typeConstructorMo253J0;
            TypeProjection typeProjectionMo881b = capturedTypeConstructor3.mo881b();
            if (typeProjectionMo881b.mo344a() != Variance.IN_VARIANCE) {
                typeProjectionMo881b = null;
            }
            if (typeProjectionMo881b != null && (type = typeProjectionMo881b.getType()) != null) {
                kotlinType5Mo296M0 = type.mo296M0();
            }
            KotlinType5 kotlinType5 = kotlinType5Mo296M0;
            if (capturedTypeConstructor3.m35447d() == null) {
                TypeProjection typeProjectionMo881b2 = capturedTypeConstructor3.mo881b();
                Collection<KotlinType2> collectionMo288p = capturedTypeConstructor3.mo288p();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo288p, 10));
                Iterator<T> it = collectionMo288p.iterator();
                while (it.hasNext()) {
                    arrayList.add(((KotlinType2) it.next()).mo296M0());
                }
                capturedTypeConstructor3.m35449f(new NewCapturedType2(typeProjectionMo881b2, arrayList, null, 4, null));
            }
            EnumC0504b enumC0504b = EnumC0504b.FOR_SUBTYPING;
            NewCapturedType2 newCapturedType2M35447d = capturedTypeConstructor3.m35447d();
            Intrinsics3.m34264d(newCapturedType2M35447d);
            return new NewCapturedType(enumC0504b, newCapturedType2M35447d, kotlinType5, kotlinType4.mo252I0(), kotlinType4.mo254K0(), false, 32, null);
        }
        boolean z9 = false;
        if (typeConstructorMo253J0 instanceof IntegerValueTypeConstructor) {
            Collection<KotlinType2> collectionMo288p2 = ((IntegerValueTypeConstructor) typeConstructorMo253J0).mo288p();
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(collectionMo288p2, 10));
            Iterator<T> it2 = collectionMo288p2.iterator();
            while (it2.hasNext()) {
                KotlinType2 kotlinType2M584p = TypeUtils.m584p((KotlinType2) it2.next(), kotlinType4.mo254K0());
                Intrinsics3.m34266f(kotlinType2M584p, "makeNullableAsSpecified(...)");
                arrayList2.add(kotlinType2M584p);
            }
            return KotlinTypeFactory.m305k(kotlinType4.mo252I0(), new IntersectionTypeConstructor(arrayList2), Collections4.m28624m(), false, kotlinType4.mo259p());
        }
        if (!(typeConstructorMo253J0 instanceof IntersectionTypeConstructor) || !kotlinType4.mo254K0()) {
            return kotlinType4;
        }
        IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorMo253J0;
        Collection<KotlinType2> collectionMo288p3 = intersectionTypeConstructor.mo288p();
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(collectionMo288p3, 10));
        Iterator<T> it3 = collectionMo288p3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(TypeUtils2.m3316w((KotlinType2) it3.next()));
            z9 = true;
        }
        if (z9) {
            KotlinType2 kotlinType2M283e = intersectionTypeConstructor.m283e();
            intersectionTypeConstructorM286i = new IntersectionTypeConstructor(arrayList3).m286i(kotlinType2M283e != null ? TypeUtils2.m3316w(kotlinType2M283e) : null);
        }
        if (intersectionTypeConstructorM286i != null) {
            intersectionTypeConstructor = intersectionTypeConstructorM286i;
        }
        return intersectionTypeConstructor.m282d();
    }
}
