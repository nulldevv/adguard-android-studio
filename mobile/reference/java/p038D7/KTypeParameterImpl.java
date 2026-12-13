package p038D7;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008A7.KProperty4;
import p008A7.KType;
import p008A7.KTypeParameter;
import p008A7.KVariance;
import p009A8.KotlinType2;
import p009A8.Variance;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.TypeParameterDescriptor;
import p148O7.ReflectKotlinClass2;
import p284b8.JvmPackagePartSource;
import p284b8.KotlinJvmBinaryClass;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p477s7.JvmClassMapping;
import p488t7.InterfaceC10177a;
import p543y8.DeserializedContainerSource2;
import p543y8.DeserializedMemberDescriptor3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.TypeParameterReference;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: D7.D, reason: use source file name */
/* JADX INFO: compiled from: KTypeParameterImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR!\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0013R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m34209d2 = {"LD7/D;", "LA7/o;", "LD7/l;", "LD7/E;", "container", "LJ7/g0;", "descriptor", "<init>", "(LD7/E;Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "LJ7/e;", "LD7/k;", "h", "(LJ7/e;)LD7/k;", "Ly8/g;", "Ljava/lang/Class;", "e", "(Ly8/g;)Ljava/lang/Class;", "LJ7/g0;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;", "", "LA7/n;", IntegerTokenConverter.CONVERTER_KEY, "LD7/H$a;", "getUpperBounds", "()Ljava/util/List;", "upperBounds", "j", "LD7/E;", "getName", Action.NAME_ATTRIBUTE, "LA7/q;", "n", "()LA7/q;", "variance", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class KTypeParameterImpl implements KTypeParameter, KClassifierImpl {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ KProperty4<Object>[] f1171k = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(KTypeParameterImpl.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TypeParameterDescriptor descriptor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ReflectProperties.a upperBounds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final KTypeParameterOwnerImpl container;

    /* JADX INFO: renamed from: D7.D$a */
    /* JADX INFO: compiled from: KTypeParameterImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1175a;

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
            f1175a = iArr;
        }
    }

    /* JADX INFO: renamed from: D7.D$b */
    /* JADX INFO: compiled from: KTypeParameterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LD7/C;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends KTypeImpl>> {
        public b() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p488t7.InterfaceC10177a
        public final List<? extends KTypeImpl> invoke() {
            List<KotlinType2> upperBounds = KTypeParameterImpl.this.mo1876b().getUpperBounds();
            Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(upperBounds, 10));
            Iterator<T> it = upperBounds.iterator();
            while (it.hasNext()) {
                arrayList.add(new KTypeImpl((KotlinType2) it.next(), null, 2, 0 == true ? 1 : 0));
            }
            return arrayList;
        }
    }

    public KTypeParameterImpl(KTypeParameterOwnerImpl kTypeParameterOwnerImpl, TypeParameterDescriptor descriptor) {
        KClassImpl<?> kClassImplM1879h;
        Object objMo1432p0;
        Intrinsics3.m34267g(descriptor, "descriptor");
        this.descriptor = descriptor;
        this.upperBounds = ReflectProperties.m1883c(new b());
        if (kTypeParameterOwnerImpl == null) {
            DeclarationDescriptor declarationDescriptorMo1427b = mo1876b().mo1427b();
            Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
            if (declarationDescriptorMo1427b instanceof ClassDescriptor) {
                objMo1432p0 = m1879h((ClassDescriptor) declarationDescriptorMo1427b);
            } else {
                if (!(declarationDescriptorMo1427b instanceof CallableMemberDescriptor)) {
                    throw new KotlinReflectionInternalError("Unknown type parameter container: " + declarationDescriptorMo1427b);
                }
                DeclarationDescriptor declarationDescriptorMo1427b2 = ((CallableMemberDescriptor) declarationDescriptorMo1427b).mo1427b();
                Intrinsics3.m34266f(declarationDescriptorMo1427b2, "getContainingDeclaration(...)");
                if (declarationDescriptorMo1427b2 instanceof ClassDescriptor) {
                    kClassImplM1879h = m1879h((ClassDescriptor) declarationDescriptorMo1427b2);
                } else {
                    DeserializedMemberDescriptor3 deserializedMemberDescriptor3 = declarationDescriptorMo1427b instanceof DeserializedMemberDescriptor3 ? (DeserializedMemberDescriptor3) declarationDescriptorMo1427b : null;
                    if (deserializedMemberDescriptor3 == null) {
                        throw new KotlinReflectionInternalError("Non-class callable descriptor must be deserialized: " + declarationDescriptorMo1427b);
                    }
                    KClass kClassM37986e = JvmClassMapping.m37986e(m1877e(deserializedMemberDescriptor3));
                    Intrinsics3.m34265e(kClassM37986e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    kClassImplM1879h = (KClassImpl) kClassM37986e;
                }
                objMo1432p0 = declarationDescriptorMo1427b.mo1432p0(new util2(kClassImplM1879h), Unit.f31232a);
            }
            Intrinsics3.m34264d(objMo1432p0);
            kTypeParameterOwnerImpl = (KTypeParameterOwnerImpl) objMo1432p0;
        }
        this.container = kTypeParameterOwnerImpl;
    }

    /* JADX INFO: renamed from: e */
    public final Class<?> m1877e(DeserializedMemberDescriptor3 deserializedMemberDescriptor3) {
        Class<?> clsM9308d;
        DeserializedContainerSource2 deserializedContainerSource2Mo40454X = deserializedMemberDescriptor3.mo40454X();
        JvmPackagePartSource jvmPackagePartSource = deserializedContainerSource2Mo40454X instanceof JvmPackagePartSource ? (JvmPackagePartSource) deserializedContainerSource2Mo40454X : null;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM15822g = jvmPackagePartSource != null ? jvmPackagePartSource.m15822g() : null;
        ReflectKotlinClass2 reflectKotlinClass2 = kotlinJvmBinaryClassM15822g instanceof ReflectKotlinClass2 ? (ReflectKotlinClass2) kotlinJvmBinaryClassM15822g : null;
        if (reflectKotlinClass2 != null && (clsM9308d = reflectKotlinClass2.m9308d()) != null) {
            return clsM9308d;
        }
        throw new KotlinReflectionInternalError("Container of deserialized member is not resolved: " + deserializedMemberDescriptor3);
    }

    public boolean equals(Object other) {
        if (other instanceof KTypeParameterImpl) {
            KTypeParameterImpl kTypeParameterImpl = (KTypeParameterImpl) other;
            if (Intrinsics3.m34262b(this.container, kTypeParameterImpl.container) && Intrinsics3.m34262b(getName(), kTypeParameterImpl.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // p038D7.KClassifierImpl
    /* JADX INFO: renamed from: f, reason: from getter and merged with bridge method [inline-methods] */
    public TypeParameterDescriptor mo1876b() {
        return this.descriptor;
    }

    @Override // p008A7.KTypeParameter
    public String getName() {
        String strM29900d = mo1876b().getName().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        return strM29900d;
    }

    @Override // p008A7.KTypeParameter
    public List<KType> getUpperBounds() {
        T tM1886b = this.upperBounds.m1886b(this, f1171k[0]);
        Intrinsics3.m34266f(tM1886b, "getValue(...)");
        return (List) tM1886b;
    }

    /* JADX INFO: renamed from: h */
    public final KClassImpl<?> m1879h(ClassDescriptor classDescriptor) {
        Class<?> clsM1937s = C11746N.m1937s(classDescriptor);
        KClassImpl<?> kClassImpl = (KClassImpl) (clsM1937s != null ? JvmClassMapping.m37986e(clsM1937s) : null);
        if (kClassImpl != null) {
            return kClassImpl;
        }
        throw new KotlinReflectionInternalError("Type parameter container is not resolved: " + classDescriptor.mo1427b());
    }

    public int hashCode() {
        return (this.container.hashCode() * 31) + getName().hashCode();
    }

    @Override // p008A7.KTypeParameter
    /* JADX INFO: renamed from: n */
    public KVariance mo230n() {
        int i10 = a.f1175a[mo1876b().mo6911n().ordinal()];
        if (i10 == 1) {
            return KVariance.INVARIANT;
        }
        if (i10 == 2) {
            return KVariance.IN;
        }
        if (i10 == 3) {
            return KVariance.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public String toString() {
        return TypeParameterReference.INSTANCE.m34248a(this);
    }
}
