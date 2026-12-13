package p018B7;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import p008A7.KClassifier;
import p008A7.KType;
import p008A7.KTypeProjection;
import p008A7.KVariance;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.StarProjectionImpl2;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.TypeProjectionImpl;
import p009A8.Variance;
import p038D7.KClassifierImpl;
import p038D7.KTypeImpl;
import p038D7.KotlinReflectionInternalError;
import p049E8.InterfaceC0514l;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Iterables2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B7.e, reason: use source file name */
/* JADX INFO: compiled from: KClassifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\b*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LA7/d;", "", "LA7/p;", "arguments", "", "nullable", "", "annotations", "LA7/n;", "b", "(LA7/d;Ljava/util/List;ZLjava/util/List;)LA7/n;", "LA8/d0;", "attributes", "LA8/h0;", "typeConstructor", "LA8/O;", "a", "(LA8/d0;LA8/h0;Ljava/util/List;Z)LA8/O;", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KClassifiers {

    /* JADX INFO: renamed from: B7.e$a */
    /* JADX INFO: compiled from: KClassifiers.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f557a;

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
            f557a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final KotlinType4 m773a(TypeAttributes2 typeAttributes2, TypeConstructor typeConstructor, List<KTypeProjection> list, boolean z9) {
        InterfaceC0514l starProjectionImpl2;
        List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
        Intrinsics3.m34266f(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            KTypeProjection kTypeProjection = (KTypeProjection) obj;
            KTypeImpl kTypeImpl = (KTypeImpl) kTypeProjection.m233c();
            KotlinType2 type = kTypeImpl != null ? kTypeImpl.getType() : null;
            KVariance kVarianceM234d = kTypeProjection.m234d();
            int i12 = kVarianceM234d == null ? -1 : a.f557a[kVarianceM234d.ordinal()];
            if (i12 == -1) {
                TypeParameterDescriptor typeParameterDescriptor = parameters.get(i10);
                Intrinsics3.m34266f(typeParameterDescriptor, "get(...)");
                starProjectionImpl2 = new StarProjectionImpl2(typeParameterDescriptor);
            } else if (i12 == 1) {
                Variance variance = Variance.INVARIANT;
                Intrinsics3.m34264d(type);
                starProjectionImpl2 = new TypeProjectionImpl(variance, type);
            } else if (i12 == 2) {
                Variance variance2 = Variance.IN_VARIANCE;
                Intrinsics3.m34264d(type);
                starProjectionImpl2 = new TypeProjectionImpl(variance2, type);
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Variance variance3 = Variance.OUT_VARIANCE;
                Intrinsics3.m34264d(type);
                starProjectionImpl2 = new TypeProjectionImpl(variance3, type);
            }
            arrayList.add(starProjectionImpl2);
            i10 = i11;
        }
        return KotlinTypeFactory.m304j(typeAttributes2, typeConstructor, arrayList, z9, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final KType m774b(KClassifier kClassifier, List<KTypeProjection> arguments, boolean z9, List<? extends Annotation> annotations) {
        ClassifierDescriptor classifierDescriptorMo1876b;
        Intrinsics3.m34267g(kClassifier, "<this>");
        Intrinsics3.m34267g(arguments, "arguments");
        Intrinsics3.m34267g(annotations, "annotations");
        InterfaceC10177a interfaceC10177a = null;
        Object[] objArr = 0;
        KClassifierImpl kClassifierImpl = kClassifier instanceof KClassifierImpl ? (KClassifierImpl) kClassifier : null;
        if (kClassifierImpl == null || (classifierDescriptorMo1876b = kClassifierImpl.mo1876b()) == null) {
            throw new KotlinReflectionInternalError("Cannot create type for an unsupported classifier: " + kClassifier + " (" + kClassifier.getClass() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        TypeConstructor typeConstructorMo4437h = classifierDescriptorMo1876b.mo4437h();
        Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
        List<TypeParameterDescriptor> parameters = typeConstructorMo4437h.getParameters();
        Intrinsics3.m34266f(parameters, "getParameters(...)");
        if (parameters.size() == arguments.size()) {
            return new KTypeImpl(m773a(annotations.isEmpty() ? TypeAttributes2.f335i.m411i() : TypeAttributes2.f335i.m411i(), typeConstructorMo4437h, arguments, z9), interfaceC10177a, 2, objArr == true ? 1 : 0);
        }
        throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ KType m775c(KClassifier kClassifier, List list, boolean z9, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = Collections4.m28624m();
        }
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        if ((i10 & 4) != 0) {
            list2 = Collections4.m28624m();
        }
        return m774b(kClassifier, list, z9, list2);
    }
}
