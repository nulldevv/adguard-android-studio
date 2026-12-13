package p106L6;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p007A6.JvmClassMapping;
import p016B6.InterfaceC0107a;
import p062G7.DeserializedContainerSource2;
import p062G7.DeserializedMemberDescriptor3;
import p079I6.KProperty4;
import p079I6.KType;
import p079I6.KTypeParameter;
import p079I6.KVariance;
import p080I7.KotlinType2;
import p080I7.Variance;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.TypeParameterDescriptor;
import p205W6.ReflectKotlinClass2;
import p347j7.JvmPackagePartSource;
import p347j7.KotlinJvmBinaryClass;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Iterables2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.jvm.internal.TypeParameterReference;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: L6.D, reason: use source file name */
/* JADX INFO: compiled from: KTypeParameterImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR!\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0013R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m19802d2 = {"LL6/D;", "LI6/o;", "LL6/l;", "LL6/E;", "container", "LR6/g0;", "descriptor", "<init>", "(LL6/E;Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "LR6/e;", "LL6/k;", "h", "(LR6/e;)LL6/k;", "LG7/g;", "Ljava/lang/Class;", "e", "(LG7/g;)Ljava/lang/Class;", "LR6/g0;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;", "", "LI6/n;", IntegerTokenConverter.CONVERTER_KEY, "LL6/H$a;", "getUpperBounds", "()Ljava/util/List;", "upperBounds", "j", "LL6/E;", "getName", Action.NAME_ATTRIBUTE, "LI6/q;", "m", "()LI6/q;", "variance", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KTypeParameterImpl implements KTypeParameter, KClassifierImpl {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ KProperty4<Object>[] f3059k = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(KTypeParameterImpl.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TypeParameterDescriptor descriptor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ReflectProperties.a upperBounds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final KTypeParameterOwnerImpl container;

    /* JADX INFO: renamed from: L6.D$a */
    /* JADX INFO: compiled from: KTypeParameterImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3063a;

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
            f3063a = iArr;
        }
    }

    /* JADX INFO: renamed from: L6.D$b */
    /* JADX INFO: compiled from: KTypeParameterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LL6/C;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends KTypeImpl>> {
        public b() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p016B6.InterfaceC0107a
        public final List<? extends KTypeImpl> invoke() {
            List<KotlinType2> upperBounds = KTypeParameterImpl.this.mo3723n().getUpperBounds();
            Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(upperBounds, 10));
            Iterator<T> it = upperBounds.iterator();
            while (it.hasNext()) {
                arrayList.add(new KTypeImpl((KotlinType2) it.next(), null, 2, 0 == true ? 1 : 0));
            }
            return arrayList;
        }
    }

    public KTypeParameterImpl(KTypeParameterOwnerImpl kTypeParameterOwnerImpl, TypeParameterDescriptor descriptor) {
        KClassImpl<?> kClassImplM3722h;
        Object objMo3422N;
        Intrinsics.m19859f(descriptor, "descriptor");
        this.descriptor = descriptor;
        this.upperBounds = ReflectProperties.m3726b(new b());
        if (kTypeParameterOwnerImpl == null) {
            DeclarationDescriptor declarationDescriptorMo1806b = mo3723n().mo1806b();
            Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
            if (declarationDescriptorMo1806b instanceof ClassDescriptor) {
                objMo3422N = m3722h((ClassDescriptor) declarationDescriptorMo1806b);
            } else {
                if (!(declarationDescriptorMo1806b instanceof CallableMemberDescriptor)) {
                    throw new KotlinReflectionInternalError("Unknown type parameter container: " + declarationDescriptorMo1806b);
                }
                DeclarationDescriptor declarationDescriptorMo1806b2 = ((CallableMemberDescriptor) declarationDescriptorMo1806b).mo1806b();
                Intrinsics.m19858e(declarationDescriptorMo1806b2, "getContainingDeclaration(...)");
                if (declarationDescriptorMo1806b2 instanceof ClassDescriptor) {
                    kClassImplM3722h = m3722h((ClassDescriptor) declarationDescriptorMo1806b2);
                } else {
                    DeserializedMemberDescriptor3 deserializedMemberDescriptor3 = declarationDescriptorMo1806b instanceof DeserializedMemberDescriptor3 ? (DeserializedMemberDescriptor3) declarationDescriptorMo1806b : null;
                    if (deserializedMemberDescriptor3 == null) {
                        throw new KotlinReflectionInternalError("Non-class callable descriptor must be deserialized: " + declarationDescriptorMo1806b);
                    }
                    KClass kClassM222e = JvmClassMapping.m222e(m3720e(deserializedMemberDescriptor3));
                    Intrinsics.m19857d(kClassM222e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                    kClassImplM3722h = (KClassImpl) kClassM222e;
                }
                objMo3422N = declarationDescriptorMo1806b.mo3422N(new util2(kClassImplM3722h), Unit.f18551a);
            }
            Intrinsics.m19856c(objMo3422N);
            kTypeParameterOwnerImpl = (KTypeParameterOwnerImpl) objMo3422N;
        }
        this.container = kTypeParameterOwnerImpl;
    }

    /* JADX INFO: renamed from: e */
    public final Class<?> m3720e(DeserializedMemberDescriptor3 deserializedMemberDescriptor3) {
        Class<?> clsM7377d;
        DeserializedContainerSource2 deserializedContainerSource2Mo1772Z = deserializedMemberDescriptor3.mo1772Z();
        JvmPackagePartSource jvmPackagePartSource = deserializedContainerSource2Mo1772Z instanceof JvmPackagePartSource ? (JvmPackagePartSource) deserializedContainerSource2Mo1772Z : null;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM18979g = jvmPackagePartSource != null ? jvmPackagePartSource.m18979g() : null;
        ReflectKotlinClass2 reflectKotlinClass2 = kotlinJvmBinaryClassM18979g instanceof ReflectKotlinClass2 ? (ReflectKotlinClass2) kotlinJvmBinaryClassM18979g : null;
        if (reflectKotlinClass2 != null && (clsM7377d = reflectKotlinClass2.m7377d()) != null) {
            return clsM7377d;
        }
        throw new KotlinReflectionInternalError("Container of deserialized member is not resolved: " + deserializedMemberDescriptor3);
    }

    public boolean equals(Object other) {
        if (other instanceof KTypeParameterImpl) {
            KTypeParameterImpl kTypeParameterImpl = (KTypeParameterImpl) other;
            if (Intrinsics.m19854a(this.container, kTypeParameterImpl.container) && Intrinsics.m19854a(getName(), kTypeParameterImpl.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // p106L6.KClassifierImpl
    /* JADX INFO: renamed from: f, reason: from getter and merged with bridge method [inline-methods] */
    public TypeParameterDescriptor mo3723n() {
        return this.descriptor;
    }

    @Override // p079I6.KTypeParameter
    public String getName() {
        String strM23597e = mo3723n().getName().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        return strM23597e;
    }

    @Override // p079I6.KTypeParameter
    public List<KType> getUpperBounds() {
        T tM3730b = this.upperBounds.m3730b(this, f3059k[0]);
        Intrinsics.m19858e(tM3730b, "getValue(...)");
        return (List) tM3730b;
    }

    /* JADX INFO: renamed from: h */
    public final KClassImpl<?> m3722h(ClassDescriptor classDescriptor) {
        Class<?> clsM3781s = C7932N.m3781s(classDescriptor);
        KClassImpl<?> kClassImpl = (KClassImpl) (clsM3781s != null ? JvmClassMapping.m222e(clsM3781s) : null);
        if (kClassImpl != null) {
            return kClassImpl;
        }
        throw new KotlinReflectionInternalError("Type parameter container is not resolved: " + classDescriptor.mo1806b());
    }

    public int hashCode() {
        return (this.container.hashCode() * 31) + getName().hashCode();
    }

    @Override // p079I6.KTypeParameter
    /* JADX INFO: renamed from: m */
    public KVariance mo2462m() {
        int i9 = a.f3063a[mo3723n().mo5795m().ordinal()];
        if (i9 == 1) {
            return KVariance.INVARIANT;
        }
        if (i9 == 2) {
            return KVariance.IN;
        }
        if (i9 == 3) {
            return KVariance.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public String toString() {
        return TypeParameterReference.INSTANCE.m19841a(this);
    }
}
