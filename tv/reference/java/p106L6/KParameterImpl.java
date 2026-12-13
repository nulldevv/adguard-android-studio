package p106L6;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import p007A6.KotlinReflectionNotSupportedError;
import p016B6.InterfaceC0107a;
import p079I6.KParameter;
import p079I6.KProperty4;
import p079I6.KType;
import p080I7.KotlinType2;
import p115M6.Caller2;
import p115M6.ValueClassAwareCaller;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.ParameterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p386n6._Arrays;
import p386n6._Collections;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L6.u, reason: use source file name */
/* JADX INFO: compiled from: KParameterImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0001<B1\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00182\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001b\u0010*\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R!\u00100\u001a\b\u0012\u0004\u0012\u00020,0+8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0016R\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00108¨\u0006="}, m19802d2 = {"LL6/u;", "LI6/j;", "LL6/j;", "callable", "", "index", "LI6/j$a;", "kind", "Lkotlin/Function0;", "LR6/S;", "computeDescriptor", "<init>", "(LL6/j;ILI6/j$a;LB6/a;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "Ljava/lang/reflect/Type;", "types", "n", "([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;", "e", "LL6/j;", "t", "()LL6/j;", IntegerTokenConverter.CONVERTER_KEY, "I", "f", "j", "LI6/j$a;", "()LI6/j$a;", "k", "LL6/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor", "", "", "l", "getAnnotations", "()Ljava/util/List;", "annotations", "getName", Action.NAME_ATTRIBUTE, "LI6/n;", "getType", "()LI6/n;", "type", "s", "()Z", "isOptional", "h", "isVararg", "a", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KParameterImpl implements KParameter {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ KProperty4<Object>[] f3234m = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;"))};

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

    /* JADX INFO: renamed from: L6.u$a */
    /* JADX INFO: compiled from: KParameterImpl.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bR\u001f\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"LL6/u$a;", "Ljava/lang/reflect/Type;", "", "types", "<init>", "([Ljava/lang/reflect/Type;)V", "", "getTypeName", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "e", "[Ljava/lang/reflect/Type;", "getTypes", "()[Ljava/lang/reflect/Type;", IntegerTokenConverter.CONVERTER_KEY, "I", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements Type {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Type[] types;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int hashCode;

        public a(Type[] types) {
            Intrinsics.m19859f(types, "types");
            this.types = types;
            this.hashCode = Arrays.hashCode(types);
        }

        public boolean equals(Object other) {
            return (other instanceof a) && Arrays.equals(this.types, ((a) other).types);
        }

        @Override // java.lang.reflect.Type
        public String getTypeName() {
            return _Arrays.m22195b0(this.types, ", ", "[", "]", 0, null, null, 56, null);
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public int getHashCode() {
            return this.hashCode;
        }

        public String toString() {
            return getTypeName();
        }
    }

    /* JADX INFO: renamed from: L6.u$b */
    /* JADX INFO: compiled from: KParameterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends Annotation>> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends Annotation> invoke() {
            return C7932N.m3767e(KParameterImpl.this.m3966u());
        }
    }

    /* JADX INFO: renamed from: L6.u$c */
    /* JADX INFO: compiled from: KParameterImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/lang/reflect/Type;", "a", "()Ljava/lang/reflect/Type;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Type> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Type invoke() {
            ParameterDescriptor parameterDescriptorM3966u = KParameterImpl.this.m3966u();
            if ((parameterDescriptorM3966u instanceof ReceiverParameterDescriptor) && Intrinsics.m19854a(C7932N.m3773k(KParameterImpl.this.m3965t().mo3695J()), parameterDescriptorM3966u) && KParameterImpl.this.m3965t().mo3695J().mo3439j() == CallableMemberDescriptor.a.FAKE_OVERRIDE) {
                DeclarationDescriptor declarationDescriptorMo1806b = KParameterImpl.this.m3965t().mo3695J().mo1806b();
                Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class<?> clsM3781s = C7932N.m3781s((ClassDescriptor) declarationDescriptorMo1806b);
                if (clsM3781s != null) {
                    return clsM3781s;
                }
                throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + parameterDescriptorM3966u);
            }
            Caller2<?> caller2Mo3683C = KParameterImpl.this.m3965t().mo3683C();
            if (caller2Mo3683C instanceof ValueClassAwareCaller) {
                List listM21890P0 = _Collections.m21890P0(caller2Mo3683C.mo4199a(), ((ValueClassAwareCaller) caller2Mo3683C).m4229c(KParameterImpl.this.getIndex()));
                KParameterImpl kParameterImpl = KParameterImpl.this;
                Type[] typeArr = (Type[]) listM21890P0.toArray(new Type[0]);
                return kParameterImpl.m3964n((Type[]) Arrays.copyOf(typeArr, typeArr.length));
            }
            if (!(caller2Mo3683C instanceof ValueClassAwareCaller.b)) {
                return caller2Mo3683C.mo4199a().get(KParameterImpl.this.getIndex());
            }
            KParameterImpl kParameterImpl2 = KParameterImpl.this;
            Class[] clsArr = (Class[]) ((ValueClassAwareCaller.b) caller2Mo3683C).m4234c().get(KParameterImpl.this.getIndex()).toArray(new Class[0]);
            return kParameterImpl2.m3964n((Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
    }

    public KParameterImpl(KCallableImpl<?> callable, int i9, KParameter.a kind, InterfaceC0107a<? extends ParameterDescriptor> computeDescriptor) {
        Intrinsics.m19859f(callable, "callable");
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(computeDescriptor, "computeDescriptor");
        this.callable = callable;
        this.index = i9;
        this.kind = kind;
        this.descriptor = ReflectProperties.m3726b(computeDescriptor);
        this.annotations = ReflectProperties.m3726b(new b());
    }

    public boolean equals(Object other) {
        if (other instanceof KParameterImpl) {
            KParameterImpl kParameterImpl = (KParameterImpl) other;
            if (Intrinsics.m19854a(this.callable, kParameterImpl.callable) && getIndex() == kParameterImpl.getIndex()) {
                return true;
            }
        }
        return false;
    }

    @Override // p079I6.KParameter
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getIndex() {
        return this.index;
    }

    @Override // p079I6.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        T tM3730b = this.annotations.m3730b(this, f3234m[1]);
        Intrinsics.m19858e(tM3730b, "getValue(...)");
        return (List) tM3730b;
    }

    @Override // p079I6.KParameter
    public String getName() {
        ParameterDescriptor parameterDescriptorM3966u = m3966u();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorM3966u instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorM3966u : null;
        if (valueParameterDescriptor == null || valueParameterDescriptor.mo1806b().mo3430C()) {
            return null;
        }
        Name2 name = valueParameterDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        if (name.m23600k()) {
            return null;
        }
        return name.m23597e();
    }

    @Override // p079I6.KParameter
    public KType getType() {
        KotlinType2 type = m3966u().getType();
        Intrinsics.m19858e(type, "getType(...)");
        return new KTypeImpl(type, new c());
    }

    @Override // p079I6.KParameter
    /* JADX INFO: renamed from: h */
    public boolean mo2456h() {
        ParameterDescriptor parameterDescriptorM3966u = m3966u();
        return (parameterDescriptorM3966u instanceof ValueParameterDescriptor) && ((ValueParameterDescriptor) parameterDescriptorM3966u).mo5815g0() != null;
    }

    public int hashCode() {
        return (this.callable.hashCode() * 31) + Integer.hashCode(getIndex());
    }

    @Override // p079I6.KParameter
    /* JADX INFO: renamed from: j, reason: from getter */
    public KParameter.a getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: n */
    public final Type m3964n(Type... types) {
        int length = types.length;
        if (length != 0) {
            return length != 1 ? new a(types) : (Type) _Arrays.m22201h0(types);
        }
        throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
    }

    @Override // p079I6.KParameter
    /* JADX INFO: renamed from: s */
    public boolean mo2458s() {
        ParameterDescriptor parameterDescriptorM3966u = m3966u();
        ValueParameterDescriptor valueParameterDescriptor = parameterDescriptorM3966u instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) parameterDescriptorM3966u : null;
        if (valueParameterDescriptor != null) {
            return DescriptorUtils2.m26255c(valueParameterDescriptor);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public final KCallableImpl<?> m3965t() {
        return this.callable;
    }

    public String toString() {
        return ReflectionObjectRenderer.f3069a.m3747f(this);
    }

    /* JADX INFO: renamed from: u */
    public final ParameterDescriptor m3966u() {
        T tM3730b = this.descriptor.m3730b(this, f3234m[0]);
        Intrinsics.m19858e(tM3730b, "getValue(...)");
        return (ParameterDescriptor) tM3730b;
    }
}
