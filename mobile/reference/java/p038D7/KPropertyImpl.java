package p038D7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p008A7.KFunction;
import p008A7.KProperty;
import p008A7.KProperty4;
import p018B7.exceptions2;
import p028C7.KCallablesJvm;
import p048E7.Caller2;
import p048E7.ValueClassAwareCaller2;
import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.PropertySetterDescriptor;
import p108K7.Annotations3;
import p188S7.DescriptorsJvmAbiUtil;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p346g8.JvmProtoBuf;
import p357h8.JvmMemberSignature;
import p357h8.JvmProtoBufUtil;
import p412m8.DescriptorFactory;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.CallableReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D7.A, reason: use source file name */
/* JADX INFO: compiled from: KPropertyImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b \u0018\u0000 P*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0004QRSTB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB5\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\b\u0010\u0010B+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\b\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010#R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010#R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u00108\u001a\u0010\u0012\f\u0012\n 5*\u0004\u0018\u00010\u00060\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0013\u0010@\u001a\u0004\u0018\u0001008F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0006\u0012\u0002\b\u00030E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010GR\u0014\u0010K\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010<R\u0014\u0010L\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010<R\u0014\u0010M\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006U"}, m34209d2 = {"LD7/A;", "V", "LD7/j;", "LA7/k;", "LD7/n;", "container", "LJ7/V;", "descriptor", "<init>", "(LD7/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "descriptorInitialValue", "", "rawBoundReceiver", "(LD7/n;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Ljava/lang/Object;)V", "boundReceiver", "(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/reflect/Member;", "J", "()Ljava/lang/reflect/Member;", "fieldOrMethod", "receiver1", "receiver2", "L", "(Ljava/lang/reflect/Member;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "n", "LD7/n;", "D", "()LD7/n;", "o", "Ljava/lang/String;", "getName", "p", "P", "q", "Ljava/lang/Object;", "Le7/g;", "Ljava/lang/reflect/Field;", "r", "Le7/g;", "_javaField", "LD7/H$a;", "kotlin.jvm.PlatformType", "s", "LD7/H$a;", "_descriptor", "K", "()Ljava/lang/Object;", "I", "()Z", "isBound", "O", "()Ljava/lang/reflect/Field;", "javaField", "LD7/A$c;", "N", "()LD7/A$c;", "getter", "LE7/e;", "C", "()LE7/e;", "caller", "E", "defaultCaller", "isLateinit", "isConst", "isSuspend", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "t", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class KPropertyImpl<V> extends KCallableImpl<V> implements KProperty4<V> {

    /* JADX INFO: renamed from: u */
    public static final Object f1139u = new Object();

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

    /* JADX INFO: renamed from: D7.A$a */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u0001*\u0006\b\u0002\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m34209d2 = {"LD7/A$a;", "PropertyType", "ReturnType", "LD7/j;", "LA7/k$a;", "LA7/f;", "<init>", "()V", "LD7/A;", "K", "()LD7/A;", "property", "LD7/n;", "D", "()LD7/n;", "container", "LE7/e;", "E", "()LE7/e;", "defaultCaller", "", "I", "()Z", "isBound", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "LJ7/U;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyAccessorDescriptor;", "descriptor", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a<PropertyType, ReturnType> extends KCallableImpl<ReturnType> implements KFunction<ReturnType>, KProperty4.a<PropertyType> {
        @Override // p038D7.KCallableImpl
        /* JADX INFO: renamed from: D */
        public KDeclarationContainerImpl getContainer() {
            return mo227b().getContainer();
        }

        @Override // p038D7.KCallableImpl
        /* JADX INFO: renamed from: E */
        public Caller2<?> mo1841E() {
            return null;
        }

        @Override // p038D7.KCallableImpl
        /* JADX INFO: renamed from: I */
        public boolean mo1843I() {
            return mo227b().mo1843I();
        }

        /* JADX INFO: renamed from: J */
        public abstract PropertyAccessorDescriptor mo1851J();

        /* JADX INFO: renamed from: K */
        public abstract KPropertyImpl<PropertyType> mo227b();

        @Override // p008A7.KFunction
        public boolean isExternal() {
            return mo1851J().isExternal();
        }

        @Override // p008A7.KFunction
        public boolean isInfix() {
            return mo1851J().isInfix();
        }

        @Override // p008A7.KFunction
        public boolean isInline() {
            return mo1851J().isInline();
        }

        @Override // p008A7.KFunction
        public boolean isOperator() {
            return mo1851J().isOperator();
        }

        @Override // p008A7.KCallable
        public boolean isSuspend() {
            return mo1851J().isSuspend();
        }
    }

    /* JADX INFO: renamed from: D7.A$c */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\b¨\u0006\u001f"}, m34209d2 = {"LD7/A$c;", "V", "LD7/A$a;", "LA7/k$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "LJ7/W;", "n", "LD7/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", "descriptor", "LE7/e;", "o", "Le7/g;", "C", "()LE7/e;", "caller", "getName", Action.NAME_ATTRIBUTE, "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class c<V> extends a<V, V> implements KProperty4.b<V> {

        /* JADX INFO: renamed from: p */
        public static final /* synthetic */ KProperty4<Object>[] f1146p = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(c.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final ReflectProperties.a descriptor = ReflectProperties.m1883c(new b(this));

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Lazy5 caller = LazyJVM.m27661a(Lazy7.PUBLICATION, new a(this));

        /* JADX INFO: renamed from: D7.A$c$a */
        /* JADX INFO: compiled from: KPropertyImpl.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001\"\u0006\b\u0000\u0010\u0000 \u0001\"\u0006\b\u0001\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"V", "LE7/e;", "a", "()LE7/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Caller2<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ c<V> f1149e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(c<? extends V> cVar) {
                super(0);
                this.f1149e = cVar;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Caller2<?> invoke() {
                return KPropertyImpl2.m1862b(this.f1149e, true);
            }
        }

        /* JADX INFO: renamed from: D7.A$c$b */
        /* JADX INFO: compiled from: KPropertyImpl.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001\"\u0006\b\u0001\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"V", "LJ7/W;", "kotlin.jvm.PlatformType", "a", "()LJ7/W;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<PropertyGetterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ c<V> f1150e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(c<? extends V> cVar) {
                super(0);
                this.f1150e = cVar;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PropertyGetterDescriptor invoke() {
                PropertyGetterDescriptor getter = this.f1150e.mo227b().mo1851J().getGetter();
                return getter == null ? DescriptorFactory.m35151d(this.f1150e.mo227b().mo1851J(), Annotations3.f6132a.m7218b()) : getter;
            }
        }

        @Override // p038D7.KCallableImpl
        /* JADX INFO: renamed from: C */
        public Caller2<?> mo1839C() {
            return (Caller2) this.caller.getValue();
        }

        @Override // p038D7.KPropertyImpl.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public PropertyGetterDescriptor mo1851J() {
            T tM1886b = this.descriptor.m1886b(this, f1146p[0]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (PropertyGetterDescriptor) tM1886b;
        }

        public boolean equals(Object other) {
            return (other instanceof c) && Intrinsics3.m34262b(mo227b(), ((c) other).mo227b());
        }

        @Override // p008A7.KCallable
        public String getName() {
            return "<get-" + mo227b().getName() + '>';
        }

        public int hashCode() {
            return mo227b().hashCode();
        }

        public String toString() {
            return "getter of " + mo227b();
        }
    }

    /* JADX INFO: renamed from: D7.A$d */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00188VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\t¨\u0006 "}, m34209d2 = {"LD7/A$d;", "V", "LD7/A$a;", "Le7/E;", "LA7/g$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "LJ7/X;", "n", "LD7/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", "descriptor", "LE7/e;", "o", "Le7/g;", "C", "()LE7/e;", "caller", "getName", Action.NAME_ATTRIBUTE, "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class d<V> extends a<V, Unit> implements KProperty.a<V> {

        /* JADX INFO: renamed from: p */
        public static final /* synthetic */ KProperty4<Object>[] f1151p = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(d.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final ReflectProperties.a descriptor = ReflectProperties.m1883c(new b(this));

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Lazy5 caller = LazyJVM.m27661a(Lazy7.PUBLICATION, new a(this));

        /* JADX INFO: renamed from: D7.A$d$a */
        /* JADX INFO: compiled from: KPropertyImpl.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"V", "LE7/e;", "a", "()LE7/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Caller2<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ d<V> f1154e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d<V> dVar) {
                super(0);
                this.f1154e = dVar;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Caller2<?> invoke() {
                return KPropertyImpl2.m1862b(this.f1154e, false);
            }
        }

        /* JADX INFO: renamed from: D7.A$d$b */
        /* JADX INFO: compiled from: KPropertyImpl.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"V", "LJ7/X;", "kotlin.jvm.PlatformType", "a", "()LJ7/X;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<PropertySetterDescriptor> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ d<V> f1155e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(d<V> dVar) {
                super(0);
                this.f1155e = dVar;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PropertySetterDescriptor invoke() {
                PropertySetterDescriptor setter = this.f1155e.mo227b().mo1851J().getSetter();
                if (setter != null) {
                    return setter;
                }
                PropertyDescriptor2 propertyDescriptor2Mo1851J = this.f1155e.mo227b().mo1851J();
                Annotations3.a aVar = Annotations3.f6132a;
                return DescriptorFactory.m35152e(propertyDescriptor2Mo1851J, aVar.m7218b(), aVar.m7218b());
            }
        }

        @Override // p038D7.KCallableImpl
        /* JADX INFO: renamed from: C */
        public Caller2<?> mo1839C() {
            return (Caller2) this.caller.getValue();
        }

        @Override // p038D7.KPropertyImpl.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public PropertySetterDescriptor mo1851J() {
            T tM1886b = this.descriptor.m1886b(this, f1151p[0]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (PropertySetterDescriptor) tM1886b;
        }

        public boolean equals(Object other) {
            return (other instanceof d) && Intrinsics3.m34262b(mo227b(), ((d) other).mo227b());
        }

        @Override // p008A7.KCallable
        public String getName() {
            return "<set-" + mo227b().getName() + '>';
        }

        public int hashCode() {
            return mo227b().hashCode();
        }

        public String toString() {
            return "setter of " + mo227b();
        }
    }

    /* JADX INFO: renamed from: D7.A$e */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"V", "LJ7/V;", "kotlin.jvm.PlatformType", "a", "()LJ7/V;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<PropertyDescriptor2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KPropertyImpl<V> f1156e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(KPropertyImpl<? extends V> kPropertyImpl) {
            super(0);
            this.f1156e = kPropertyImpl;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor2 invoke() {
            return this.f1156e.getContainer().m2056B(this.f1156e.getName(), this.f1156e.getSignature());
        }
    }

    /* JADX INFO: renamed from: D7.A$f */
    /* JADX INFO: compiled from: KPropertyImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"V", "Ljava/lang/reflect/Field;", "a", "()Ljava/lang/reflect/Field;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Field> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KPropertyImpl<V> f1157e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(KPropertyImpl<? extends V> kPropertyImpl) {
            super(0);
            this.f1157e = kPropertyImpl;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Field invoke() {
            Class<?> enclosingClass;
            RuntimeTypeMapper4 runtimeTypeMapper4M1913f = RuntimeTypeMapper.f1186a.m1913f(this.f1157e.mo1851J());
            if (!(runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.c)) {
                if (runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.a) {
                    return ((RuntimeTypeMapper4.a) runtimeTypeMapper4M1913f).getField();
                }
                if ((runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.b) || (runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.d)) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            RuntimeTypeMapper4.c cVar = (RuntimeTypeMapper4.c) runtimeTypeMapper4M1913f;
            PropertyDescriptor2 propertyDescriptor2M1980b = cVar.getDescriptor();
            JvmMemberSignature.a aVarM29621d = JvmProtoBufUtil.m29621d(JvmProtoBufUtil.f32855a, cVar.getProto(), cVar.getNameResolver(), cVar.getTypeTable(), false, 8, null);
            if (aVarM29621d == null) {
                return null;
            }
            KPropertyImpl<V> kPropertyImpl = this.f1157e;
            if (DescriptorsJvmAbiUtil.m10975e(propertyDescriptor2M1980b) || JvmProtoBufUtil.m29622f(cVar.getProto())) {
                enclosingClass = kPropertyImpl.getContainer().mo1960k().getEnclosingClass();
            } else {
                DeclarationDescriptor declarationDescriptorMo1427b = propertyDescriptor2M1980b.mo1427b();
                enclosingClass = declarationDescriptorMo1427b instanceof ClassDescriptor ? C11746N.m1937s((ClassDescriptor) declarationDescriptorMo1427b) : kPropertyImpl.getContainer().mo1960k();
            }
            if (enclosingClass == null) {
                return null;
            }
            try {
                return enclosingClass.getDeclaredField(aVarM29621d.mo29609c());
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
        this._javaField = LazyJVM.m27661a(Lazy7.PUBLICATION, new f(this));
        ReflectProperties.a<PropertyDescriptor2> aVarM1882b = ReflectProperties.m1882b(propertyDescriptor2, new e(this));
        Intrinsics3.m34266f(aVarM1882b, "lazySoft(...)");
        this._descriptor = aVarM1882b;
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: C */
    public Caller2<?> mo1839C() {
        return getGetter().mo1839C();
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: D, reason: from getter */
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: E */
    public Caller2<?> mo1841E() {
        return getGetter().mo1841E();
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: I */
    public boolean mo1843I() {
        return !Intrinsics3.m34262b(this.rawBoundReceiver, CallableReference.NO_RECEIVER);
    }

    /* JADX INFO: renamed from: J */
    public final Member m1844J() {
        if (!mo1851J().mo1437L()) {
            return null;
        }
        RuntimeTypeMapper4 runtimeTypeMapper4M1913f = RuntimeTypeMapper.f1186a.m1913f(mo1851J());
        if (runtimeTypeMapper4M1913f instanceof RuntimeTypeMapper4.c) {
            RuntimeTypeMapper4.c cVar = (RuntimeTypeMapper4.c) runtimeTypeMapper4M1913f;
            if (cVar.getSignature().m29255E()) {
                JvmProtoBuf.c cVarM29262z = cVar.getSignature().m29262z();
                if (!cVarM29262z.m29228z() || !cVarM29262z.m29227y()) {
                    return null;
                }
                return getContainer().m2055A(cVar.getNameResolver().getString(cVarM29262z.m29226x()), cVar.getNameResolver().getString(cVarM29262z.m29225w()));
            }
        }
        return m1849O();
    }

    /* JADX INFO: renamed from: K */
    public final Object m1845K() {
        return ValueClassAwareCaller2.m3041g(this.rawBoundReceiver, mo1851J());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L */
    public final Object m1846L(Member fieldOrMethod, Object receiver1, Object receiver2) throws exceptions2 {
        try {
            Object obj = f1139u;
            if ((receiver1 == obj || receiver2 == obj) && mo1851J().mo1442e0() == null) {
                throw new RuntimeException(CoreConstants.SINGLE_QUOTE_CHAR + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objM1845K = mo1843I() ? m1845K() : receiver1;
            if (objM1845K == obj) {
                objM1845K = null;
            }
            if (!mo1843I()) {
                receiver1 = receiver2;
            }
            if (receiver1 == obj) {
                receiver1 = null;
            }
            AccessibleObject accessibleObject = fieldOrMethod instanceof AccessibleObject ? (AccessibleObject) fieldOrMethod : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(KCallablesJvm.m1375a(this));
            }
            if (fieldOrMethod == 0) {
                return null;
            }
            if (fieldOrMethod instanceof Field) {
                return ((Field) fieldOrMethod).get(objM1845K);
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
                if (objM1845K == null) {
                    Class<?> cls = ((Method) fieldOrMethod).getParameterTypes()[0];
                    Intrinsics3.m34266f(cls, "get(...)");
                    objM1845K = C11746N.m1925g(cls);
                }
                return method.invoke(null, objM1845K);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + fieldOrMethod + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) fieldOrMethod;
            if (receiver1 == null) {
                Class<?> cls2 = ((Method) fieldOrMethod).getParameterTypes()[1];
                Intrinsics3.m34266f(cls2, "get(...)");
                receiver1 = C11746N.m1925g(cls2);
            }
            return method2.invoke(null, objM1845K, receiver1);
        } catch (IllegalAccessException e10) {
            throw new exceptions2(e10);
        }
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor2 mo1851J() {
        PropertyDescriptor2 propertyDescriptor2Invoke = this._descriptor.invoke();
        Intrinsics3.m34266f(propertyDescriptor2Invoke, "invoke(...)");
        return propertyDescriptor2Invoke;
    }

    /* JADX INFO: renamed from: N */
    public abstract c<V> getGetter();

    /* JADX INFO: renamed from: O */
    public final Field m1849O() {
        return this._javaField.getValue();
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public boolean equals(Object other) {
        KPropertyImpl<?> kPropertyImplM1922d = C11746N.m1922d(other);
        return kPropertyImplM1922d != null && Intrinsics3.m34262b(getContainer(), kPropertyImplM1922d.getContainer()) && Intrinsics3.m34262b(getName(), kPropertyImplM1922d.getName()) && Intrinsics3.m34262b(this.signature, kPropertyImplM1922d.signature) && Intrinsics3.m34262b(this.rawBoundReceiver, kPropertyImplM1922d.rawBoundReceiver);
    }

    @Override // p008A7.KCallable
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getName().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // p008A7.KProperty4
    public boolean isConst() {
        return mo1851J().isConst();
    }

    @Override // p008A7.KProperty4
    public boolean isLateinit() {
        return mo1851J().mo1449k0();
    }

    @Override // p008A7.KCallable
    public boolean isSuspend() {
        return false;
    }

    public String toString() {
        return ReflectionObjectRenderer.f1181a.m1904g(mo1851J());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KPropertyImpl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KPropertyImpl(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(descriptor, "descriptor");
        String strM29900d = descriptor.getName().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        this(container, strM29900d, RuntimeTypeMapper.f1186a.m1913f(descriptor).getString(), descriptor, CallableReference.NO_RECEIVER);
    }
}
