package p038D7;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import p008A7.KParameter;
import p008A7.KProperty4;
import p008A7.KType;
import p009A8.KotlinType2;
import p048E7.Caller2;
import p048E7.ValueClassAwareCaller;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.ParameterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p334f7._Arrays;
import p334f7._Collections;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p477s7.KotlinReflectionNotSupportedError;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D7.u, reason: use source file name */
/* JADX INFO: compiled from: KParameterImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0001<B1\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00182\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001b\u0010*\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R!\u00100\u001a\b\u0012\u0004\u0012\u00020,0+8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0016R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00108¨\u0006="}, m34209d2 = {"LD7/u;", "LA7/j;", "LD7/j;", "callable", "", "index", "LA7/j$a;", "kind", "Lkotlin/Function0;", "LJ7/S;", "computeDescriptor", "<init>", "(LD7/j;ILA7/j$a;Lt7/a;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "Ljava/lang/reflect/Type;", "types", "n", "([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;", "e", "LD7/j;", "s", "()LD7/j;", IntegerTokenConverter.CONVERTER_KEY, "I", "f", "j", "LA7/j$a;", "()LA7/j$a;", "k", "LD7/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor", "", "", "l", "getAnnotations", "()Ljava/util/List;", "annotations", "getName", Action.NAME_ATTRIBUTE, "LA7/n;", "getType", "()LA7/n;", "type", "t", "()Z", "isOptional", "h", "isVararg", "a", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class KParameterImpl implements KParameter {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ KProperty4<Object>[] f1346m = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final KCallableImpl<?> callable;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int index;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final KParameter.a kind;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ReflectProperties.a descriptor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ReflectProperties.a annotations;

    /* JADX INFO: renamed from: D7.u$a */
    /* JADX INFO: compiled from: KParameterImpl.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bR\u001f\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LD7/u$a;", "Ljava/lang/reflect/Type;", "", "types", "<init>", "([Ljava/lang/reflect/Type;)V", "", "getTypeName", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "e", "[Ljava/lang/reflect/Type;", "getTypes", "()[Ljava/lang/reflect/Type;", IntegerTokenConverter.CONVERTER_KEY, "I", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements Type {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Type[] types;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int hashCode;

        public a(Type[] types) {
            Intrinsics3.m34267g(types, "types");
            this.types = types;
            this.hashCode = Arrays.hashCode(types);
        }

        public boolean equals(Object other) {
            return (other instanceof a) && Arrays.equals(this.types, ((a) other).types);
        }

        @Override // java.lang.reflect.Type
        public String getTypeName() {
            return _Arrays.m28497e0(this.types, ", ", "[", "]", 0, null, null, 56, null);
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public int getHashCode() {
            return this.hashCode;
        }

        public String toString() {
            return getTypeName();
        }
    }

    /* JADX INFO: renamed from: D7.u$b */
    /* JADX INFO: compiled from: KParameterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends Annotation>> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends Annotation> invoke() {
            return C11746N.m1923e(KParameterImpl.this.m2123u());
        }
    }

    /* JADX INFO: renamed from: D7.u$c */
    /* JADX INFO: compiled from: KParameterImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Type> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Type invoke() {
            ParameterDescriptor parameterDescriptorM2123u = KParameterImpl.this.m2123u();
            if ((parameterDescriptorM2123u instanceof ReceiverParameterDescriptor) && Intrinsics3.m34262b(C11746N.m1929k(KParameterImpl.this.m2122s().mo1851J()), parameterDescriptorM2123u) && KParameterImpl.this.m2122s().mo1851J().mo1446j() == CallableMemberDescriptor.a.FAKE_OVERRIDE) {
                DeclarationDescriptor declarationDescriptorMo1427b = KParameterImpl.this.m2122s().mo1851J().mo1427b();
                Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class<?> clsM1937s = C11746N.m1937s((ClassDescriptor) declarationDescriptorMo1427b);
                if (clsM1937s != null) {
                    return clsM1937s;
                }
                throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + parameterDescriptorM2123u);
            }
            Caller2<?> caller2Mo1839C = KParameterImpl.this.m2122s().mo1839C();
            if (caller2Mo1839C instanceof ValueClassAwareCaller) {
                List listM28182P0 = _Collections.m28182P0(caller2Mo1839C.mo2998a(), ((ValueClassAwareCaller) caller2Mo1839C).m3028c(KParameterImpl.this.getIndex()));
                KParameterImpl kParameterImpl = KParameterImpl.this;
                Type[] typeArr = (Type[]) listM28182P0.toArray(new Type[0]);
                return kParameterImpl.m2121n((Type[]) Arrays.copyOf(typeArr, typeArr.length));
            }
            if (!(caller2Mo1839C instanceof ValueClassAwareCaller.b)) {
                return caller2Mo1839C.mo2998a().get(KParameterImpl.this.getIndex());
            }
            KParameterImpl kParameterImpl2 = KParameterImpl.this;
            Class[] clsArr = (Class[]) ((ValueClassAwareCaller.b) caller2Mo1839C).m3033c().get(KParameterImpl.this.getIndex()).toArray(new Class[0]);
            return kParameterImpl2.m2121n((Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
    }

    public KParameterImpl(KCallableImpl<?> callable, int i10, KParameter.a kind, InterfaceC10177a<? extends ParameterDescriptor> computeDescriptor) {
        Intrinsics3.m34267g(callable, "callable");
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(computeDescriptor, "computeDescriptor");
        this.callable = callable;
        this.index = i10;
        this.kind = kind;
        this.descriptor = ReflectProperties.m1883c(computeDescriptor);
        this.annotations = ReflectProperties.m1883c(new b());
    }

    public boolean equals(Object other) {
        if (other instanceof KParameterImpl) {
            KParameterImpl kParameterImpl = (KParameterImpl) other;
            if (Intrinsics3.m34262b(this.callable, kParameterImpl.callable) && getIndex() == kParameterImpl.getIndex()) {
                return true;
            }
        }
        return false;
    }

    @Override // p008A7.KParameter
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getIndex() {
        return this.index;
    }

    @Override // p008A7.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        T tM1886b = this.annotations.m1886b(this, f1346m[1]);
        Intrinsics3.m34266f(tM1886b, "getValue(...)");
        return (List) tM1886b;
    }

    @Override // p008A7.KParameter
    public String getName() {
        ParameterDescriptor parameterDescriptorM2123u = m2123u();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorM2123u instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorM2123u : null;
        if (valueParameterDescriptor == null || valueParameterDescriptor.mo1427b().mo1435E()) {
            return null;
        }
        Name2 name = valueParameterDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        if (name.m29903k()) {
            return null;
        }
        return name.m29900d();
    }

    @Override // p008A7.KParameter
    public KType getType() {
        KotlinType2 type = m2123u().getType();
        Intrinsics3.m34266f(type, "getType(...)");
        return new KTypeImpl(type, new c());
    }

    @Override // p008A7.KParameter
    /* JADX INFO: renamed from: h */
    public boolean mo224h() {
        ParameterDescriptor parameterDescriptorM2123u = m2123u();
        return (parameterDescriptorM2123u instanceof ValueParameterDescriptor) && ((ValueParameterDescriptor) parameterDescriptorM2123u).mo6935d0() != null;
    }

    public int hashCode() {
        return (this.callable.hashCode() * 31) + Integer.hashCode(getIndex());
    }

    @Override // p008A7.KParameter
    /* JADX INFO: renamed from: j, reason: from getter */
    public KParameter.a getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: n */
    public final Type m2121n(Type... types) {
        int length = types.length;
        if (length != 0) {
            return length != 1 ? new a(types) : (Type) _Arrays.m28503k0(types);
        }
        throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
    }

    /* JADX INFO: renamed from: s */
    public final KCallableImpl<?> m2122s() {
        return this.callable;
    }

    @Override // p008A7.KParameter
    /* JADX INFO: renamed from: t */
    public boolean mo226t() {
        ParameterDescriptor parameterDescriptorM2123u = m2123u();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorM2123u instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorM2123u : null;
        if (valueParameterDescriptor != null) {
            return DescriptorUtils2.m37630c(valueParameterDescriptor);
        }
        return false;
    }

    public String toString() {
        return ReflectionObjectRenderer.f1181a.m1903f(this);
    }

    /* JADX INFO: renamed from: u */
    public final ParameterDescriptor m2123u() {
        T tM1886b = this.descriptor.m1886b(this, f1346m[0]);
        Intrinsics3.m34266f(tM1886b, "getValue(...)");
        return (ParameterDescriptor) tM1886b;
    }
}
