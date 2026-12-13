package p009A8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.TypeParameterDescriptor;
import p334f7.Iterables2;
import p334f7._Collections;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.W, reason: use source file name */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StarProjectionImpl3 {

    /* JADX INFO: renamed from: A8.W$a */
    /* JADX INFO: compiled from: StarProjectionImpl.kt */
    public static final class a extends TypeSubstitution2 {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ List<TypeConstructor> f318d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends TypeConstructor> list) {
            this.f318d = list;
        }

        @Override // p009A8.TypeSubstitution2
        /* JADX INFO: renamed from: k */
        public TypeProjection mo352k(TypeConstructor key) {
            Intrinsics3.m34267g(key, "key");
            if (!this.f318d.contains(key)) {
                return null;
            }
            ClassifierDescriptor classifierDescriptorMo290r = key.mo290r();
            Intrinsics3.m34265e(classifierDescriptorMo290r, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            return TypeUtils.m587s((TypeParameterDescriptor) classifierDescriptorMo290r);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final KotlinType2 m350a(List<? extends TypeConstructor> list, List<? extends KotlinType2> list2, KotlinBuiltIns kotlinBuiltIns) {
        KotlinType2 kotlinType2M549p = TypeSubstitutor.m540g(new a(list)).m549p((KotlinType2) _Collections.m28214l0(list2), Variance.OUT_VARIANCE);
        if (kotlinType2M549p == null) {
            kotlinType2M549p = kotlinBuiltIns.m4001y();
        }
        Intrinsics3.m34264d(kotlinType2M549p);
        return kotlinType2M549p;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType2 m351b(TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics3.m34267g(typeParameterDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo1427b = typeParameterDescriptor.mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
        if (declarationDescriptorMo1427b instanceof ClassifierDescriptorWithTypeParameters) {
            List<TypeParameterDescriptor> parameters = ((ClassifierDescriptorWithTypeParameters) declarationDescriptorMo1427b).mo4437h().getParameters();
            Intrinsics3.m34266f(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                TypeConstructor typeConstructorMo4437h = ((TypeParameterDescriptor) it.next()).mo4437h();
                Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
                arrayList.add(typeConstructorMo4437h);
            }
            List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
            return m350a(arrayList, upperBounds, DescriptorUtils2.m37637j(typeParameterDescriptor));
        }
        if (!(declarationDescriptorMo1427b instanceof FunctionDescriptor)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<TypeParameterDescriptor> typeParameters = ((FunctionDescriptor) declarationDescriptorMo1427b).getTypeParameters();
        Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(typeParameters, 10));
        Iterator<T> it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            TypeConstructor typeConstructorMo4437h2 = ((TypeParameterDescriptor) it2.next()).mo4437h();
            Intrinsics3.m34266f(typeConstructorMo4437h2, "getTypeConstructor(...)");
            arrayList2.add(typeConstructorMo4437h2);
        }
        List<KotlinType2> upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics3.m34266f(upperBounds2, "getUpperBounds(...)");
        return m350a(arrayList2, upperBounds2, DescriptorUtils2.m37637j(typeParameterDescriptor));
    }
}
