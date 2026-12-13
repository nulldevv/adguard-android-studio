package p088J6;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import p016B6.InterfaceC0107a;
import p079I6.KClassifier;
import p079I6.KType;
import p079I6.KTypeProjection;
import p079I6.KVariance;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.StarProjectionImpl2;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.TypeProjectionImpl;
import p080I7.Variance;
import p106L6.KClassifierImpl;
import p106L6.KTypeImpl;
import p106L6.KotlinReflectionInternalError;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6.Iterables2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J6.e, reason: use source file name */
/* JADX INFO: compiled from: KClassifiers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\b*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"LI6/d;", "", "LI6/p;", "arguments", "", "nullable", "", "annotations", "LI6/n;", "b", "(LI6/d;Ljava/util/List;ZLjava/util/List;)LI6/n;", "LI7/d0;", "attributes", "LI7/h0;", "typeConstructor", "LI7/O;", "a", "(LI7/d0;LI7/h0;Ljava/util/List;Z)LI7/O;", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KClassifiers {

    /* JADX INFO: renamed from: J6.e$a */
    /* JADX INFO: compiled from: KClassifiers.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2455a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2455a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final KotlinType4 m2959a(TypeAttributes2 typeAttributes2, TypeConstructor typeConstructor, List<KTypeProjection> list, boolean z9) {
        Object starProjectionImpl2;
        List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics.m19858e(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        int i9 = 0;
        for (Object obj : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            KTypeProjection kTypeProjection = (KTypeProjection) obj;
            KTypeImpl kTypeImpl = (KTypeImpl) kTypeProjection.m2465c();
            KotlinType2 type = kTypeImpl != null ? kTypeImpl.getType() : null;
            KVariance kVarianceM2466d = kTypeProjection.m2466d();
            int i11 = kVarianceM2466d == null ? -1 : a.f2455a[kVarianceM2466d.ordinal()];
            if (i11 == -1) {
                TypeParameterDescriptor typeParameterDescriptor = parameters.get(i9);
                Intrinsics.m19858e(typeParameterDescriptor, "get(...)");
                starProjectionImpl2 = new StarProjectionImpl2(typeParameterDescriptor);
            } else if (i11 == 1) {
                Variance variance = Variance.INVARIANT;
                Intrinsics.m19856c(type);
                starProjectionImpl2 = new TypeProjectionImpl(variance, type);
            } else if (i11 == 2) {
                Variance variance2 = Variance.IN_VARIANCE;
                Intrinsics.m19856c(type);
                starProjectionImpl2 = new TypeProjectionImpl(variance2, type);
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Variance variance3 = Variance.OUT_VARIANCE;
                Intrinsics.m19856c(type);
                starProjectionImpl2 = new TypeProjectionImpl(variance3, type);
            }
            arrayList.add(starProjectionImpl2);
            i9 = i10;
        }
        return KotlinTypeFactory.m2534j(typeAttributes2, typeConstructor, arrayList, z9, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final KType m2960b(KClassifier kClassifier, List<KTypeProjection> arguments, boolean z9, List<? extends Annotation> annotations) {
        ClassifierDescriptor classifierDescriptorMo3723n;
        Intrinsics.m19859f(kClassifier, "<this>");
        Intrinsics.m19859f(arguments, "arguments");
        Intrinsics.m19859f(annotations, "annotations");
        InterfaceC0107a interfaceC0107a = null;
        Object[] objArr = 0;
        KClassifierImpl kClassifierImpl = kClassifier instanceof KClassifierImpl ? (KClassifierImpl) kClassifier : null;
        if (kClassifierImpl == null || (classifierDescriptorMo3723n = kClassifierImpl.mo3723n()) == null) {
            throw new KotlinReflectionInternalError("Cannot create type for an unsupported classifier: " + kClassifier + " (" + kClassifier.getClass() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        TypeConstructor typeConstructorMo1811h = classifierDescriptorMo3723n.mo1811h();
        Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
        List<TypeParameterDescriptor> parameters = typeConstructorMo1811h.getParameters();
        Intrinsics.m19858e(parameters, "getParameters(...)");
        if (parameters.size() == arguments.size()) {
            return new KTypeImpl(m2959a(annotations.isEmpty() ? TypeAttributes2.f2252i.m2640i() : TypeAttributes2.f2252i.m2640i(), typeConstructorMo1811h, arguments, z9), interfaceC0107a, 2, objArr == true ? 1 : 0);
        }
        throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ KType m2961c(KClassifier kClassifier, List list, boolean z9, List list2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            list = Collections5.m22325m();
        }
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        if ((i9 & 4) != 0) {
            list2 = Collections5.m22325m();
        }
        return m2960b(kClassifier, list, z9, list2);
    }
}
