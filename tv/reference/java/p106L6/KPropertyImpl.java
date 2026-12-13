package p106L6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p016B6.InterfaceC0107a;
import p079I6.KFunction;
import p079I6.KProperty;
import p079I6.KProperty4;
import p088J6.exceptions2;
import p097K6.KCallablesJvm;
import p115M6.Caller2;
import p115M6.ValueClassAwareCaller2;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.PropertySetterDescriptor;
import p169S6.Annotations3;
import p242a7.DescriptorsJvmAbiUtil;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p397o7.JvmProtoBuf;
import p407p7.JvmMemberSignature;
import p407p7.JvmProtoBufUtil;
import p457u7.DescriptorFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.CallableReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L6.A, reason: use source file name */
/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b \u0018\u0000 P*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004QRSTB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB5\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\b\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\b\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010#R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010#R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u00108\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00060\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0013\u0010@\u001a\u0004\u0018\u0001008F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0006\u0012\u0002\b\u00030E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010K\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010<R\u0014\u0010L\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010<R\u0014\u0010M\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006U"}, m19802d2 = {"LL6/A;", "V", "LL6/j;", "LI6/k;", "LL6/n;", "container", "LR6/V;", "descriptor", "<init>", "(LL6/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "descriptorInitialValue", "", "rawBoundReceiver", "(LL6/n;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ljava/lang/Object;)V", "boundReceiver", "(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/reflect/Member;", "J", "()Ljava/lang/reflect/Member;", "fieldOrMethod", "receiver1", "receiver2", "L", "(Ljava/lang/reflect/Member;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "n", "LL6/n;", "D", "()LL6/n;", "o", "Ljava/lang/String;", "getName", "p", "P", "q", "Ljava/lang/Object;", "Lm6/g;", "Ljava/lang/reflect/Field;", "r", "Lm6/g;", "_javaField", "LL6/H$a;", "kotlin.jvm.PlatformType", "s", "LL6/H$a;", "_descriptor", "K", "()Ljava/lang/Object;", "I", "()Z", "isBound", "O", "()Ljava/lang/reflect/Field;", "javaField", "LL6/A$c;", "N", "()LL6/A$c;", "getter", "LM6/e;", "C", "()LM6/e;", "caller", "E", "defaultCaller", "isLateinit", "isConst", "isSuspend", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "t", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class KPropertyImpl<V> extends KCallableImpl<V> implements KProperty4<V> {

    /* JADX INFO: renamed from: u */
    public static final Object f3027u = new Object();

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final KDeclarationContainerImpl container;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final String signature;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Object rawBoundReceiver;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5<Field> _javaField;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final ReflectProperties.a<PropertyDescriptor2> _descriptor;

    /* JADX INFO: renamed from: L6.A$a */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0001*\u0006\b\u0002\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m19802d2 = {"LL6/A$a;", "PropertyType", "ReturnType", "LL6/j;", "LI6/k$a;", "LI6/f;", "<init>", "()V", "LL6/A;", "K", "()LL6/A;", "property", "LL6/n;", "D", "()LL6/n;", "container", "LM6/e;", "E", "()LM6/e;", "defaultCaller", "", "I", "()Z", "isBound", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "LR6/U;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "descriptor", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class a<PropertyType, ReturnType> extends KCallableImpl<ReturnType> implements KFunction<ReturnType>, KProperty4.a<PropertyType> {
        @Override // p106L6.KCallableImpl
        /* JADX INFO: renamed from: D */
        public KDeclarationContainerImpl getContainer() {
            return mo2459n().getContainer();
        }

        @Override // p106L6.KCallableImpl
        /* JADX INFO: renamed from: E */
        public Caller2<?> mo3685E() {
            return null;
        }

        @Override // p106L6.KCallableImpl
        /* JADX INFO: renamed from: I */
        public boolean mo3687I() {
            return mo2459n().mo3687I();
        }

        /* JADX INFO: renamed from: J */
        public abstract PropertyAccessorDescriptor mo3695J();

        /* JADX INFO: renamed from: K */
        public abstract KPropertyImpl<PropertyType> mo2459n();

        @Override // p079I6.KFunction
        public boolean isExternal() {
            return mo3695J().isExternal();
        }

        @Override // p079I6.KFunction
        public boolean isInfix() {
            return mo3695J().isInfix();
        }

        @Override // p079I6.KFunction
        public boolean isInline() {
            return mo3695J().isInline();
        }

        @Override // p079I6.KFunction
        public boolean isOperator() {
            return mo3695J().isOperator();
        }

        @Override // p079I6.KCallable
        public boolean isSuspend() {
            return mo3695J().isSuspend();
        }
    }

    /* JADX INFO: renamed from: L6.A$c */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, m19802d2 = {"LL6/A$c;", "V", "LL6/A$a;", "LI6/k$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "LR6/W;", "n", "LL6/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", "descriptor", "LM6/e;", "o", "Lm6/g;", "C", "()LM6/e;", "caller", "getName", Action.NAME_ATTRIBUTE, "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class c<V> extends a<V, V> implements KProperty4.b<V> {

        /* JADX INFO: renamed from: p */
        public static final /* synthetic */ KProperty4<Object>[] f3034p = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(c.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final ReflectProperties.a descriptor = ReflectProperties.m3726b(new b(this));

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Lazy5 caller = LazyJVM.m21606b(Lazy7.PUBLICATION, new a(this));

        /* JADX INFO: renamed from: L6.A$c$a */
        /* JADX INFO: compiled from: KPropertyImpl.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001\"\u0006\b\u0000\u0010\u0000 \u0001\"\u0006\b\u0001\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"V", "LM6/e;", "a", "()LM6/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Caller2<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ c<V> f3037e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(c<? extends V> cVar) {
                super(0);
                this.f3037e = cVar;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Caller2<?> invoke() {
                return KPropertyImpl2.m3706b(this.f3037e, true);
            }
        }

        /* JADX INFO: renamed from: L6.A$c$b */
        /* JADX INFO: compiled from: KPropertyImpl.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001\"\u0006\b\u0001\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"V", "LR6/W;", "kotlin.jvm.PlatformType", "a", "()LR6/W;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<PropertyGetterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ c<V> f3038e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(c<? extends V> cVar) {
                super(0);
                this.f3038e = cVar;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PropertyGetterDescriptor invoke() {
                PropertyGetterDescriptor getter = this.f3038e.mo2459n().mo3695J().getGetter();
                return getter == null ? DescriptorFactory.m25278d(this.f3038e.mo2459n().mo3695J(), Annotations3.f5341b.m6144b()) : getter;
            }
        }

        @Override // p106L6.KCallableImpl
        /* JADX INFO: renamed from: C */
        public Caller2<?> mo3683C() {
            return (Caller2) this.caller.getValue();
        }

        @Override // p106L6.KPropertyImpl.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public PropertyGetterDescriptor mo3695J() {
            T tM3730b = this.descriptor.m3730b(this, f3034p[0]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (PropertyGetterDescriptor) tM3730b;
        }

        public boolean equals(Object other) {
            return (other instanceof c) && Intrinsics.m19854a(mo2459n(), ((c) other).mo2459n());
        }

        @Override // p079I6.KCallable
        public String getName() {
            return "<get-" + mo2459n().getName() + '>';
        }

        public int hashCode() {
            return mo2459n().hashCode();
        }

        public String toString() {
            return "getter of " + mo2459n();
        }
    }

    /* JADX INFO: renamed from: L6.A$d */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\t¨\u0006 "}, m19802d2 = {"LL6/A$d;", "V", "LL6/A$a;", "Lm6/E;", "LI6/g$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "LR6/X;", "n", "LL6/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", "descriptor", "LM6/e;", "o", "Lm6/g;", "C", "()LM6/e;", "caller", "getName", Action.NAME_ATTRIBUTE, "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class d<V> extends a<V, Unit> implements KProperty.a<V> {

        /* JADX INFO: renamed from: p */
        public static final /* synthetic */ KProperty4<Object>[] f3039p = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(d.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final ReflectProperties.a descriptor = ReflectProperties.m3726b(new b(this));

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Lazy5 caller = LazyJVM.m21606b(Lazy7.PUBLICATION, new a(this));

        /* JADX INFO: renamed from: L6.A$d$a */
        /* JADX INFO: compiled from: KPropertyImpl.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"V", "LM6/e;", "a", "()LM6/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Caller2<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ d<V> f3042e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d<V> dVar) {
                super(0);
                this.f3042e = dVar;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Caller2<?> invoke() {
                return KPropertyImpl2.m3706b(this.f3042e, false);
            }
        }

        /* JADX INFO: renamed from: L6.A$d$b */
        /* JADX INFO: compiled from: KPropertyImpl.kt */
        @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"V", "LR6/X;", "kotlin.jvm.PlatformType", "a", "()LR6/X;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<PropertySetterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ d<V> f3043e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(d<V> dVar) {
                super(0);
                this.f3043e = dVar;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PropertySetterDescriptor invoke() {
                PropertySetterDescriptor setter = this.f3043e.mo2459n().mo3695J().getSetter();
                if (setter != null) {
                    return setter;
                }
                PropertyDescriptor2 propertyDescriptor2Mo3695J = this.f3043e.mo2459n().mo3695J();
                Annotations3.a aVar = Annotations3.f5341b;
                return DescriptorFactory.m25279e(propertyDescriptor2Mo3695J, aVar.m6144b(), aVar.m6144b());
            }
        }

        @Override // p106L6.KCallableImpl
        /* JADX INFO: renamed from: C */
        public Caller2<?> mo3683C() {
            return (Caller2) this.caller.getValue();
        }

        @Override // p106L6.KPropertyImpl.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public PropertySetterDescriptor mo3695J() {
            T tM3730b = this.descriptor.m3730b(this, f3039p[0]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (PropertySetterDescriptor) tM3730b;
        }

        public boolean equals(Object other) {
            return (other instanceof d) && Intrinsics.m19854a(mo2459n(), ((d) other).mo2459n());
        }

        @Override // p079I6.KCallable
        public String getName() {
            return "<set-" + mo2459n().getName() + '>';
        }

        public int hashCode() {
            return mo2459n().hashCode();
        }

        public String toString() {
            return "setter of " + mo2459n();
        }
    }

    /* JADX INFO: renamed from: L6.A$e */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"V", "LR6/V;", "kotlin.jvm.PlatformType", "a", "()LR6/V;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<PropertyDescriptor2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KPropertyImpl<V> f3044e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(KPropertyImpl<? extends V> kPropertyImpl) {
            super(0);
            this.f3044e = kPropertyImpl;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor2 invoke() {
            return this.f3044e.getContainer().m3899B(this.f3044e.getName(), this.f3044e.getSignature());
        }
    }

    /* JADX INFO: renamed from: L6.A$f */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"V", "Ljava/lang/reflect/Field;", "a", "()Ljava/lang/reflect/Field;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Field> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KPropertyImpl<V> f3045e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(KPropertyImpl<? extends V> kPropertyImpl) {
            super(0);
            this.f3045e = kPropertyImpl;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Field invoke() {
            Class<?> enclosingClass;
            RuntimeTypeMapper4 runtimeTypeMapper4M3757f = RuntimeTypeMapper.f3074a.m3757f(this.f3045e.mo3695J());
            if (!(runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.c)) {
                if (runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.a) {
                    return ((RuntimeTypeMapper4.a) runtimeTypeMapper4M3757f).getField();
                }
                if ((runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.b) || (runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.d)) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            RuntimeTypeMapper4.c cVar = (RuntimeTypeMapper4.c) runtimeTypeMapper4M3757f;
            PropertyDescriptor2 propertyDescriptor2M3824b = cVar.getDescriptor();
            JvmMemberSignature.a aVarM23221d = JvmProtoBufUtil.m23221d(JvmProtoBufUtil.f19526a, cVar.getProto(), cVar.getNameResolver(), cVar.getTypeTable(), false, 8, null);
            if (aVarM23221d == null) {
                return null;
            }
            KPropertyImpl<V> kPropertyImpl = this.f3045e;
            if (DescriptorsJvmAbiUtil.m8846e(propertyDescriptor2M3824b) || JvmProtoBufUtil.m23222f(cVar.getProto())) {
                enclosingClass = kPropertyImpl.getContainer().mo3804i().getEnclosingClass();
            } else {
                DeclarationDescriptor declarationDescriptorMo1806b = propertyDescriptor2M3824b.mo1806b();
                enclosingClass = declarationDescriptorMo1806b instanceof ClassDescriptor ? C7932N.m3781s((ClassDescriptor) declarationDescriptorMo1806b) : kPropertyImpl.getContainer().mo3804i();
            }
            if (enclosingClass == null) {
                return null;
            }
            try {
                return enclosingClass.getDeclaredField(aVarM23221d.mo23209c());
            } catch (NoSuchFieldException unused) {
                return null;
            }
        }
    }

    public KPropertyImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, PropertyDescriptor2 propertyDescriptor2, Object obj) {
        this.container = kDeclarationContainerImpl;
        this.name = str;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this._javaField = LazyJVM.m21606b(Lazy7.PUBLICATION, new f(this));
        ReflectProperties.a<PropertyDescriptor2> aVarM3727c = ReflectProperties.m3727c(propertyDescriptor2, new e(this));
        Intrinsics.m19858e(aVarM3727c, "lazySoft(...)");
        this._descriptor = aVarM3727c;
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: C */
    public Caller2<?> mo3683C() {
        return getGetter().mo3683C();
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: D, reason: from getter */
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: E */
    public Caller2<?> mo3685E() {
        return getGetter().mo3685E();
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: I */
    public boolean mo3687I() {
        return !Intrinsics.m19854a(this.rawBoundReceiver, CallableReference.NO_RECEIVER);
    }

    /* JADX INFO: renamed from: J */
    public final Member m3688J() {
        if (!mo3695J().mo3431L()) {
            return null;
        }
        RuntimeTypeMapper4 runtimeTypeMapper4M3757f = RuntimeTypeMapper.f3074a.m3757f(mo3695J());
        if (runtimeTypeMapper4M3757f instanceof RuntimeTypeMapper4.c) {
            RuntimeTypeMapper4.c cVar = (RuntimeTypeMapper4.c) runtimeTypeMapper4M3757f;
            if (cVar.getSignature().m22799E()) {
                JvmProtoBuf.c cVarM22806z = cVar.getSignature().m22806z();
                if (!cVarM22806z.m22772z() || !cVarM22806z.m22771y()) {
                    return null;
                }
                return getContainer().m3898A(cVar.getNameResolver().getString(cVarM22806z.m22770x()), cVar.getNameResolver().getString(cVarM22806z.m22769w()));
            }
        }
        return m3693O();
    }

    /* JADX INFO: renamed from: K */
    public final Object m3689K() {
        return ValueClassAwareCaller2.m4242g(this.rawBoundReceiver, mo3695J());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public final Object m3690L(Member fieldOrMethod, Object receiver1, Object receiver2) throws exceptions2 {
        try {
            Object obj = f3027u;
            if ((receiver1 == obj || receiver2 == obj) && mo3695J().mo3436h0() == null) {
                throw new RuntimeException(CoreConstants.SINGLE_QUOTE_CHAR + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objM3689K = mo3687I() ? m3689K() : receiver1;
            if (objM3689K == obj) {
                objM3689K = null;
            }
            if (!mo3687I()) {
                receiver1 = receiver2;
            }
            if (receiver1 == obj) {
                receiver1 = null;
            }
            AccessibleObject accessibleObject = fieldOrMethod instanceof AccessibleObject ? (AccessibleObject) fieldOrMethod : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(KCallablesJvm.m3373a(this));
            }
            if (fieldOrMethod == 0) {
                return null;
            }
            if (fieldOrMethod instanceof Field) {
                return ((Field) fieldOrMethod).get(objM3689K);
            }
            if (!(fieldOrMethod instanceof Method)) {
                throw new AssertionError("delegate field/method " + fieldOrMethod + " neither field nor method");
            }
            int length = ((Method) fieldOrMethod).getParameterTypes().length;
            if (length == 0) {
                return ((Method) fieldOrMethod).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) fieldOrMethod;
                if (objM3689K == null) {
                    Class<?> cls = ((Method) fieldOrMethod).getParameterTypes()[0];
                    Intrinsics.m19858e(cls, "get(...)");
                    objM3689K = C7932N.m3769g(cls);
                }
                return method.invoke(null, objM3689K);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + fieldOrMethod + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) fieldOrMethod;
            if (receiver1 == null) {
                Class<?> cls2 = ((Method) fieldOrMethod).getParameterTypes()[1];
                Intrinsics.m19858e(cls2, "get(...)");
                receiver1 = C7932N.m3769g(cls2);
            }
            return method2.invoke(null, objM3689K, receiver1);
        } catch (IllegalAccessException e9) {
            throw new exceptions2(e9);
        }
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor2 mo3695J() {
        PropertyDescriptor2 propertyDescriptor2Invoke = this._descriptor.invoke();
        Intrinsics.m19858e(propertyDescriptor2Invoke, "invoke(...)");
        return propertyDescriptor2Invoke;
    }

    /* JADX INFO: renamed from: N */
    public abstract c<V> getGetter();

    /* JADX INFO: renamed from: O */
    public final Field m3693O() {
        return this._javaField.getValue();
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public boolean equals(Object other) {
        KPropertyImpl<?> kPropertyImplM3766d = C7932N.m3766d(other);
        return kPropertyImplM3766d != null && Intrinsics.m19854a(getContainer(), kPropertyImplM3766d.getContainer()) && Intrinsics.m19854a(getName(), kPropertyImplM3766d.getName()) && Intrinsics.m19854a(this.signature, kPropertyImplM3766d.signature) && Intrinsics.m19854a(this.rawBoundReceiver, kPropertyImplM3766d.rawBoundReceiver);
    }

    @Override // p079I6.KCallable
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // p079I6.KProperty4
    public boolean isConst() {
        return mo3695J().isConst();
    }

    @Override // p079I6.KProperty4
    public boolean isLateinit() {
        return mo3695J().mo3442o0();
    }

    @Override // p079I6.KCallable
    public boolean isSuspend() {
        return false;
    }

    public String toString() {
        return ReflectionObjectRenderer.f3069a.m3748g(mo3695J());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KPropertyImpl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KPropertyImpl(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(descriptor, "descriptor");
        String strM23597e = descriptor.getName().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        this(container, strM23597e, RuntimeTypeMapper.f3074a.m3757f(descriptor).getString(), descriptor, CallableReference.NO_RECEIVER);
    }
}
