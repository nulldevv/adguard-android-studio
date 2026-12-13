package p038D7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import p008A7.KClassifier;
import p008A7.KProperty4;
import p008A7.KTypeProjection;
import p009A8.KotlinType2;
import p009A8.TypeProjection;
import p009A8.TypeUtils;
import p009A8.Variance;
import p028C7.KTypesJvm;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p158P7.reflectClassUtil;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Standard;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Arrays;
import p334f7._Collections;
import p477s7.JvmClassMapping;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.KTypeBase;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D7.C, reason: use source file name */
/* JADX INFO: compiled from: KTypeImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010 \u001a\u0004\u0018\u00010\u00148VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0017\u0010\u001fR!\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-²\u0006\u0012\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050!8\nX\u008a\u0084\u0002"}, m34209d2 = {"LD7/C;", "Lkotlin/jvm/internal/q;", "LA8/G;", "type", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Lt7/a;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "LA7/d;", "k", "(LA8/G;)LA7/d;", "e", "LA8/G;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "LD7/H$a;", IntegerTokenConverter.CONVERTER_KEY, "LD7/H$a;", "j", "()LA7/d;", "classifier", "", "LA7/p;", "getArguments", "()Ljava/util/List;", "arguments", "q", "()Ljava/lang/reflect/Type;", "javaType", "l", "()Z", "isMarkedNullable", "parameterizedTypeArguments", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class KTypeImpl implements KTypeBase {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ KProperty4<Object>[] f1158l = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(KTypeImpl.class), "arguments", "getArguments()Ljava/util/List;"))};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final KotlinType2 type;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ReflectProperties.a<Type> computeJavaType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ReflectProperties.a classifier;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ReflectProperties.a arguments;

    /* JADX INFO: renamed from: D7.C$a */
    /* JADX INFO: compiled from: KTypeImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LA7/p;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends KTypeProjection>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Type> f1164i;

        /* JADX INFO: renamed from: D7.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KTypeImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10848a extends Lambda implements InterfaceC10177a<Type> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KTypeImpl f1165e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f1166i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Lazy5<List<Type>> f1167j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C10848a(KTypeImpl kTypeImpl, int i10, Lazy5<? extends List<? extends Type>> lazy5) {
                super(0);
                this.f1165e = kTypeImpl;
                this.f1166i = i10;
                this.f1167j = lazy5;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Type invoke() {
                Type typeMo1871q = this.f1165e.mo1871q();
                if (typeMo1871q instanceof Class) {
                    Class cls = (Class) typeMo1871q;
                    Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                    Intrinsics3.m34264d(componentType);
                    return componentType;
                }
                if (typeMo1871q instanceof GenericArrayType) {
                    if (this.f1166i == 0) {
                        Type genericComponentType = ((GenericArrayType) typeMo1871q).getGenericComponentType();
                        Intrinsics3.m34264d(genericComponentType);
                        return genericComponentType;
                    }
                    throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + this.f1165e);
                }
                if (!(typeMo1871q instanceof ParameterizedType)) {
                    throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + this.f1165e);
                }
                Type type = (Type) a.m1873b(this.f1167j).get(this.f1166i);
                if (type instanceof WildcardType) {
                    WildcardType wildcardType = (WildcardType) type;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Intrinsics3.m34266f(lowerBounds, "getLowerBounds(...)");
                    Type type2 = (Type) _Arrays.m28470J(lowerBounds);
                    if (type2 == null) {
                        Type[] upperBounds = wildcardType.getUpperBounds();
                        Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
                        type = (Type) _Arrays.m28468I(upperBounds);
                    } else {
                        type = type2;
                    }
                }
                Intrinsics3.m34264d(type);
                return type;
            }
        }

        /* JADX INFO: renamed from: D7.C$a$b */
        /* JADX INFO: compiled from: KTypeImpl.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f1168a;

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
                f1168a = iArr;
            }
        }

        /* JADX INFO: renamed from: D7.C$a$c */
        /* JADX INFO: compiled from: KTypeImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "Ljava/lang/reflect/Type;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends Type>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KTypeImpl f1169e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(KTypeImpl kTypeImpl) {
                super(0);
                this.f1169e = kTypeImpl;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends Type> invoke() {
                Type typeMo1871q = this.f1169e.mo1871q();
                Intrinsics3.m34264d(typeMo1871q);
                return reflectClassUtil.m9732c(typeMo1871q);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC10177a<? extends Type> interfaceC10177a) {
            super(0);
            this.f1164i = interfaceC10177a;
        }

        /* JADX INFO: renamed from: b */
        public static final List<Type> m1873b(Lazy5<? extends List<? extends Type>> lazy5) {
            return (List) lazy5.getValue();
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends KTypeProjection> invoke() {
            KTypeProjection kTypeProjectionM238d;
            List<TypeProjection> listMo251H0 = KTypeImpl.this.getType().mo251H0();
            if (listMo251H0.isEmpty()) {
                return Collections4.m28624m();
            }
            Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.PUBLICATION, new c(KTypeImpl.this));
            InterfaceC10177a<Type> interfaceC10177a = this.f1164i;
            KTypeImpl kTypeImpl = KTypeImpl.this;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo251H0, 10));
            int i10 = 0;
            for (Object obj : listMo251H0) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Collections4.m28634w();
                }
                TypeProjection typeProjection = (TypeProjection) obj;
                if (typeProjection.mo345b()) {
                    kTypeProjectionM238d = KTypeProjection.INSTANCE.m237c();
                } else {
                    KotlinType2 type = typeProjection.getType();
                    Intrinsics3.m34266f(type, "getType(...)");
                    KTypeImpl kTypeImpl2 = new KTypeImpl(type, interfaceC10177a == null ? null : new C10848a(kTypeImpl, i10, lazy5M27661a));
                    int i12 = b.f1168a[typeProjection.mo344a().ordinal()];
                    if (i12 == 1) {
                        kTypeProjectionM238d = KTypeProjection.INSTANCE.m238d(kTypeImpl2);
                    } else if (i12 == 2) {
                        kTypeProjectionM238d = KTypeProjection.INSTANCE.m235a(kTypeImpl2);
                    } else {
                        if (i12 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        kTypeProjectionM238d = KTypeProjection.INSTANCE.m236b(kTypeImpl2);
                    }
                }
                arrayList.add(kTypeProjectionM238d);
                i10 = i11;
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: D7.C$b */
    /* JADX INFO: compiled from: KTypeImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LA7/d;", "a", "()LA7/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<KClassifier> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KClassifier invoke() {
            KTypeImpl kTypeImpl = KTypeImpl.this;
            return kTypeImpl.m1869k(kTypeImpl.getType());
        }
    }

    public KTypeImpl(KotlinType2 type, InterfaceC10177a<? extends Type> interfaceC10177a) {
        Intrinsics3.m34267g(type, "type");
        this.type = type;
        ReflectProperties.a<Type> aVarM1883c = null;
        ReflectProperties.a<Type> aVar = interfaceC10177a instanceof ReflectProperties.a ? (ReflectProperties.a) interfaceC10177a : null;
        if (aVar != null) {
            aVarM1883c = aVar;
        } else if (interfaceC10177a != null) {
            aVarM1883c = ReflectProperties.m1883c(interfaceC10177a);
        }
        this.computeJavaType = aVarM1883c;
        this.classifier = ReflectProperties.m1883c(new b());
        this.arguments = ReflectProperties.m1883c(new a(interfaceC10177a));
    }

    @Override // p008A7.KType
    /* JADX INFO: renamed from: e */
    public KClassifier mo228e() {
        return (KClassifier) this.classifier.m1886b(this, f1158l[0]);
    }

    public boolean equals(Object other) {
        if (other instanceof KTypeImpl) {
            KTypeImpl kTypeImpl = (KTypeImpl) other;
            if (Intrinsics3.m34262b(this.type, kTypeImpl.type) && Intrinsics3.m34262b(mo228e(), kTypeImpl.mo228e()) && Intrinsics3.m34262b(getArguments(), kTypeImpl.getArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // p008A7.KType
    public List<KTypeProjection> getArguments() {
        T tM1886b = this.arguments.m1886b(this, f1158l[1]);
        Intrinsics3.m34266f(tM1886b, "getValue(...)");
        return (List) tM1886b;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        KClassifier kClassifierMo228e = mo228e();
        return ((iHashCode + (kClassifierMo228e != null ? kClassifierMo228e.hashCode() : 0)) * 31) + getArguments().hashCode();
    }

    /* JADX INFO: renamed from: k */
    public final KClassifier m1869k(KotlinType2 type) {
        KotlinType2 type2;
        ClassifierDescriptor classifierDescriptorMo290r = type.mo253J0().mo290r();
        if (!(classifierDescriptorMo290r instanceof ClassDescriptor)) {
            if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
                return new KTypeParameterImpl(null, (TypeParameterDescriptor) classifierDescriptorMo290r);
            }
            if (!(classifierDescriptorMo290r instanceof TypeAliasDescriptor)) {
                return null;
            }
            throw new Standard("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class<?> clsM1937s = C11746N.m1937s((ClassDescriptor) classifierDescriptorMo290r);
        if (clsM1937s == null) {
            return null;
        }
        if (!clsM1937s.isArray()) {
            if (TypeUtils.m580l(type)) {
                return new KClassImpl(clsM1937s);
            }
            Class<?> clsM9733d = reflectClassUtil.m9733d(clsM1937s);
            if (clsM9733d != null) {
                clsM1937s = clsM9733d;
            }
            return new KClassImpl(clsM1937s);
        }
        TypeProjection typeProjection = (TypeProjection) _Collections.m28181O0(type.mo251H0());
        if (typeProjection == null || (type2 = typeProjection.getType()) == null) {
            return new KClassImpl(clsM1937s);
        }
        KClassifier kClassifierM1869k = m1869k(type2);
        if (kClassifierM1869k != null) {
            return new KClassImpl(C11746N.m1924f(JvmClassMapping.m37983b(KTypesJvm.m1377a(kClassifierM1869k))));
        }
        throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
    }

    @Override // p008A7.KType
    /* JADX INFO: renamed from: l */
    public boolean mo229l() {
        return this.type.mo254K0();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final KotlinType2 getType() {
        return this.type;
    }

    @Override // p568kotlin.jvm.internal.KTypeBase
    /* JADX INFO: renamed from: q */
    public Type mo1871q() {
        ReflectProperties.a<Type> aVar = this.computeJavaType;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public String toString() {
        return ReflectionObjectRenderer.f1181a.m1905h(this.type);
    }

    public /* synthetic */ KTypeImpl(KotlinType2 kotlinType2, InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinType2, (i10 & 2) != 0 ? null : interfaceC10177a);
    }
}
