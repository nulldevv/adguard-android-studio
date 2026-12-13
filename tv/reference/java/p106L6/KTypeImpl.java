package p106L6;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import p007A6.JvmClassMapping;
import p016B6.InterfaceC0107a;
import p079I6.KClassifier;
import p079I6.KProperty4;
import p079I6.KTypeProjection;
import p080I7.KotlinType2;
import p080I7.TypeProjection;
import p080I7.TypeUtils;
import p080I7.Variance;
import p097K6.KTypesJvm;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p214X6.reflectClassUtil;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Standard;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Arrays;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.KTypeBase;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L6.C, reason: use source file name */
/* JADX INFO: compiled from: KTypeImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010 \u001a\u0004\u0018\u00010\u00148VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0017\u0010\u001fR!\u0010&\u001a\b\u0012\u0004\u0012\u00020\"0!8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010%R\u0016\u0010)\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010*¨\u0006-²\u0006\u0012\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050!8\nX\u008a\u0084\u0002"}, m19802d2 = {"LL6/C;", "Lkotlin/jvm/internal/q;", "LI7/G;", "type", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;LB6/a;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "LI6/d;", "m", "(LI7/G;)LI6/d;", "e", "LI7/G;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "LL6/H$a;", IntegerTokenConverter.CONVERTER_KEY, "LL6/H$a;", "j", "()LI6/d;", "classifier", "", "LI6/p;", "k", "getArguments", "()Ljava/util/List;", "arguments", "q", "()Ljava/lang/reflect/Type;", "javaType", "()Z", "isMarkedNullable", "parameterizedTypeArguments", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KTypeImpl implements KTypeBase {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ KProperty4<Object>[] f3046l = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(KTypeImpl.class), "arguments", "getArguments()Ljava/util/List;"))};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final KotlinType2 type;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ReflectProperties.a<Type> computeJavaType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ReflectProperties.a classifier;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ReflectProperties.a arguments;

    /* JADX INFO: renamed from: L6.C$a */
    /* JADX INFO: compiled from: KTypeImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LI6/p;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends KTypeProjection>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC0107a<Type> f3052i;

        /* JADX INFO: renamed from: L6.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KTypeImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7693a extends Lambda implements InterfaceC0107a<Type> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KTypeImpl f3053e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f3054i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Lazy5<List<Type>> f3055j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7693a(KTypeImpl kTypeImpl, int i9, Lazy5<? extends List<? extends Type>> lazy5) {
                super(0);
                this.f3053e = kTypeImpl;
                this.f3054i = i9;
                this.f3055j = lazy5;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Type invoke() {
                Type typeMo3715q = this.f3053e.mo3715q();
                if (typeMo3715q instanceof Class) {
                    Class cls = (Class) typeMo3715q;
                    Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                    Intrinsics.m19856c(componentType);
                    return componentType;
                }
                if (typeMo3715q instanceof GenericArrayType) {
                    if (this.f3054i == 0) {
                        Type genericComponentType = ((GenericArrayType) typeMo3715q).getGenericComponentType();
                        Intrinsics.m19856c(genericComponentType);
                        return genericComponentType;
                    }
                    throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + this.f3053e);
                }
                if (!(typeMo3715q instanceof ParameterizedType)) {
                    throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + this.f3053e);
                }
                Type type = (Type) a.m3717b(this.f3055j).get(this.f3054i);
                if (type instanceof WildcardType) {
                    WildcardType wildcardType = (WildcardType) type;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Intrinsics.m19858e(lowerBounds, "getLowerBounds(...)");
                    Type type2 = (Type) _Arrays.m22176J(lowerBounds);
                    if (type2 == null) {
                        Type[] upperBounds = wildcardType.getUpperBounds();
                        Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
                        type = (Type) _Arrays.m22174I(upperBounds);
                    } else {
                        type = type2;
                    }
                }
                Intrinsics.m19856c(type);
                return type;
            }
        }

        /* JADX INFO: renamed from: L6.C$a$b */
        /* JADX INFO: compiled from: KTypeImpl.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3056a;

            static {
                int[] iArr = new int[Variance.values().length];
                try {
                    iArr[Variance.INVARIANT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Variance.IN_VARIANCE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f3056a = iArr;
            }
        }

        /* JADX INFO: renamed from: L6.C$a$c */
        /* JADX INFO: compiled from: KTypeImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "Ljava/lang/reflect/Type;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class c extends Lambda implements InterfaceC0107a<List<? extends Type>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KTypeImpl f3057e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(KTypeImpl kTypeImpl) {
                super(0);
                this.f3057e = kTypeImpl;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends Type> invoke() {
                Type typeMo3715q = this.f3057e.mo3715q();
                Intrinsics.m19856c(typeMo3715q);
                return reflectClassUtil.m7721c(typeMo3715q);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC0107a<? extends Type> interfaceC0107a) {
            super(0);
            this.f3052i = interfaceC0107a;
        }

        /* JADX INFO: renamed from: b */
        public static final List<Type> m3717b(Lazy5<? extends List<? extends Type>> lazy5) {
            return (List) lazy5.getValue();
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends KTypeProjection> invoke() {
            KTypeProjection kTypeProjectionM2470d;
            List<TypeProjection> listMo2483H0 = KTypeImpl.this.getType().mo2483H0();
            if (listMo2483H0.isEmpty()) {
                return Collections5.m22325m();
            }
            Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.PUBLICATION, new c(KTypeImpl.this));
            InterfaceC0107a<Type> interfaceC0107a = this.f3052i;
            KTypeImpl kTypeImpl = KTypeImpl.this;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo2483H0, 10));
            int i9 = 0;
            for (Object obj : listMo2483H0) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    Collections5.m22335w();
                }
                TypeProjection typeProjection = (TypeProjection) obj;
                if (typeProjection.mo2575b()) {
                    kTypeProjectionM2470d = KTypeProjection.INSTANCE.m2469c();
                } else {
                    KotlinType2 type = typeProjection.getType();
                    Intrinsics.m19858e(type, "getType(...)");
                    KTypeImpl kTypeImpl2 = new KTypeImpl(type, interfaceC0107a == null ? null : new C7693a(kTypeImpl, i9, lazy5M21606b));
                    int i11 = b.f3056a[typeProjection.mo2574a().ordinal()];
                    if (i11 == 1) {
                        kTypeProjectionM2470d = KTypeProjection.INSTANCE.m2470d(kTypeImpl2);
                    } else if (i11 == 2) {
                        kTypeProjectionM2470d = KTypeProjection.INSTANCE.m2467a(kTypeImpl2);
                    } else {
                        if (i11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        kTypeProjectionM2470d = KTypeProjection.INSTANCE.m2468b(kTypeImpl2);
                    }
                }
                arrayList.add(kTypeProjectionM2470d);
                i9 = i10;
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: L6.C$b */
    /* JADX INFO: compiled from: KTypeImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LI6/d;", "a", "()LI6/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<KClassifier> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KClassifier invoke() {
            KTypeImpl kTypeImpl = KTypeImpl.this;
            return kTypeImpl.m3713m(kTypeImpl.getType());
        }
    }

    public KTypeImpl(KotlinType2 type, InterfaceC0107a<? extends Type> interfaceC0107a) {
        Intrinsics.m19859f(type, "type");
        this.type = type;
        ReflectProperties.a<Type> aVarM3726b = null;
        ReflectProperties.a<Type> aVar = interfaceC0107a instanceof ReflectProperties.a ? (ReflectProperties.a) interfaceC0107a : null;
        if (aVar != null) {
            aVarM3726b = aVar;
        } else if (interfaceC0107a != null) {
            aVarM3726b = ReflectProperties.m3726b(interfaceC0107a);
        }
        this.computeJavaType = aVarM3726b;
        this.classifier = ReflectProperties.m3726b(new b());
        this.arguments = ReflectProperties.m3726b(new a(interfaceC0107a));
    }

    @Override // p079I6.KType
    /* JADX INFO: renamed from: e */
    public KClassifier mo2460e() {
        return (KClassifier) this.classifier.m3730b(this, f3046l[0]);
    }

    public boolean equals(Object other) {
        if (other instanceof KTypeImpl) {
            KTypeImpl kTypeImpl = (KTypeImpl) other;
            if (Intrinsics.m19854a(this.type, kTypeImpl.type) && Intrinsics.m19854a(mo2460e(), kTypeImpl.mo2460e()) && Intrinsics.m19854a(getArguments(), kTypeImpl.getArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // p079I6.KType
    public List<KTypeProjection> getArguments() {
        T tM3730b = this.arguments.m3730b(this, f3046l[1]);
        Intrinsics.m19858e(tM3730b, "getValue(...)");
        return (List) tM3730b;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        KClassifier kClassifierMo2460e = mo2460e();
        return ((iHashCode + (kClassifierMo2460e != null ? kClassifierMo2460e.hashCode() : 0)) * 31) + getArguments().hashCode();
    }

    @Override // p079I6.KType
    /* JADX INFO: renamed from: k */
    public boolean mo2461k() {
        return this.type.mo2486K0();
    }

    /* JADX INFO: renamed from: m */
    public final KClassifier m3713m(KotlinType2 type) {
        KotlinType2 type2;
        ClassifierDescriptor classifierDescriptorMo1837q = type.mo2485J0().mo1839w();
        if (!(classifierDescriptorMo1837q instanceof ClassDescriptor)) {
            if (classifierDescriptorMo1837q instanceof TypeParameterDescriptor) {
                return new KTypeParameterImpl(null, (TypeParameterDescriptor) classifierDescriptorMo1837q);
            }
            if (!(classifierDescriptorMo1837q instanceof TypeAliasDescriptor)) {
                return null;
            }
            throw new Standard("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class<?> clsM3781s = C7932N.m3781s((ClassDescriptor) classifierDescriptorMo1837q);
        if (clsM3781s == null) {
            return null;
        }
        if (!clsM3781s.isArray()) {
            if (TypeUtils.m2807l(type)) {
                return new KClassImpl(clsM3781s);
            }
            Class<?> clsM7722d = reflectClassUtil.m7722d(clsM3781s);
            if (clsM7722d != null) {
                clsM3781s = clsM7722d;
            }
            return new KClassImpl(clsM3781s);
        }
        TypeProjection typeProjection = (TypeProjection) _Collections.m21889O0(type.mo2483H0());
        if (typeProjection == null || (type2 = typeProjection.getType()) == null) {
            return new KClassImpl(clsM3781s);
        }
        KClassifier kClassifierM3713m = m3713m(type2);
        if (kClassifierM3713m != null) {
            return new KClassImpl(C7932N.m3768f(JvmClassMapping.m219b(KTypesJvm.m3375a(kClassifierM3713m))));
        }
        throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final KotlinType2 getType() {
        return this.type;
    }

    @Override // p522kotlin.jvm.internal.KTypeBase
    /* JADX INFO: renamed from: q */
    public Type mo3715q() {
        ReflectProperties.a<Type> aVar = this.computeJavaType;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public String toString() {
        return ReflectionObjectRenderer.f3069a.m3749h(this.type);
    }

    public /* synthetic */ KTypeImpl(KotlinType2 kotlinType2, InterfaceC0107a interfaceC0107a, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinType2, (i9 & 2) != 0 ? null : interfaceC0107a);
    }
}
