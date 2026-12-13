package p080I7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.TypeParameterDescriptor;
import p386n6.Iterables2;
import p386n6._Collections;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.W, reason: use source file name */
/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class StarProjectionImpl3 {

    /* JADX INFO: renamed from: I7.W$a */
    /* JADX INFO: compiled from: StarProjectionImpl.kt */
    public static final class a extends TypeSubstitution2 {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ List<TypeConstructor> f2235d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends TypeConstructor> list) {
            this.f2235d = list;
        }

        @Override // p080I7.TypeSubstitution2
        /* JADX INFO: renamed from: k */
        public TypeProjection mo2582k(TypeConstructor key) {
            Intrinsics.m19859f(key, "key");
            if (!this.f2235d.contains(key)) {
                return null;
            }
            ClassifierDescriptor classifierDescriptorMo1837q = key.mo1837q();
            Intrinsics.m19857d(classifierDescriptorMo1837q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            return TypeUtils.m2814s((TypeParameterDescriptor) classifierDescriptorMo1837q);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final KotlinType2 m2580a(List<? extends TypeConstructor> list, List<? extends KotlinType2> list2, KotlinBuiltIns kotlinBuiltIns) {
        KotlinType2 kotlinType2M2776p = TypeSubstitutor.m2767g(new a(list)).m2776p((KotlinType2) _Collections.m21923m0(list2), Variance.OUT_VARIANCE);
        if (kotlinType2M2776p == null) {
            kotlinType2M2776p = kotlinBuiltIns.m4942y();
        }
        Intrinsics.m19856c(kotlinType2M2776p);
        return kotlinType2M2776p;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinType2 m2581b(TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.m19859f(typeParameterDescriptor, "<this>");
        DeclarationDescriptor declarationDescriptorMo1806b = typeParameterDescriptor.mo1806b();
        Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
        if (declarationDescriptorMo1806b instanceof ClassifierDescriptorWithTypeParameters) {
            List<TypeParameterDescriptor> parameters = ((ClassifierDescriptorWithTypeParameters) declarationDescriptorMo1806b).mo1811h().getParameters();
            Intrinsics.m19858e(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                TypeConstructor typeConstructorMo1811h = ((TypeParameterDescriptor) it.next()).mo1811h();
                Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
                arrayList.add(typeConstructorMo1811h);
            }
            List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
            return m2580a(arrayList, upperBounds, DescriptorUtils2.m26262j(typeParameterDescriptor));
        }
        if (!(declarationDescriptorMo1806b instanceof FunctionDescriptor)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<TypeParameterDescriptor> typeParameters = ((FunctionDescriptor) declarationDescriptorMo1806b).getTypeParameters();
        Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(typeParameters, 10));
        Iterator<T> it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            TypeConstructor typeConstructorMo1811h2 = ((TypeParameterDescriptor) it2.next()).mo1811h();
            Intrinsics.m19858e(typeConstructorMo1811h2, "getTypeConstructor(...)");
            arrayList2.add(typeConstructorMo1811h2);
        }
        List<KotlinType2> upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m19858e(upperBounds2, "getUpperBounds(...)");
        return m2580a(arrayList2, upperBounds2, DescriptorUtils2.m26262j(typeParameterDescriptor));
    }
}
