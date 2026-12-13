package p038D7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p008A7.KFunction;
import p008A7.KParameter;
import p008A7.KProperty4;
import p048E7.AnnotationConstructorCaller;
import p048E7.Caller2;
import p048E7.Caller3;
import p048E7.CallerImpl;
import p048E7.ValueClassAwareCaller;
import p048E7.ValueClassAwareCaller2;
import p098J7.ClassDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.ValueParameterDescriptor;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Iterables2;
import p412m8.inlineClassesUtils;
import p467r8.inlineClassManglingRules;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.CallableReference;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionBase;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D7.o, reason: use source file name */
/* JADX INFO: compiled from: KFunctionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB7\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0011B+\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J5\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001e2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u0010\t\u001a\u00020\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u0010:\u001a\u0006\u0012\u0002\b\u0003058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R!\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u0001058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010(R\u0014\u0010E\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010&R\u0014\u0010F\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010AR\u0014\u0010G\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010AR\u0014\u0010H\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010AR\u0014\u0010I\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010AR\u0014\u0010J\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010A¨\u0006K"}, m34209d2 = {"LD7/o;", "LD7/j;", "", "LA7/f;", "Lkotlin/jvm/internal/l;", "LD7/g;", "LD7/n;", "container", "LJ7/y;", "descriptor", "<init>", "(LD7/n;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "descriptorInitialValue", "rawBoundReceiver", "(LD7/n;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "boundReceiver", "(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/reflect/Method;", "member", "LE7/f$h;", "R", "(Ljava/lang/reflect/Method;)LE7/f$h;", "Q", "P", "Ljava/lang/reflect/Constructor;", "", "isDefault", "LE7/f;", "O", "(Ljava/lang/reflect/Constructor;LJ7/y;Z)LE7/f;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "n", "LD7/n;", "D", "()LD7/n;", "o", "Ljava/lang/String;", "p", "Ljava/lang/Object;", "q", "LD7/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "LE7/e;", "r", "Le7/g;", "C", "()LE7/e;", "caller", "s", "E", "defaultCaller", "S", "()Ljava/lang/Object;", "I", "()Z", "isBound", "getName", "getArity", "arity", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class KFunctionImpl extends KCallableImpl<Object> implements FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes {

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ KProperty4<Object>[] f1308t = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(KFunctionImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final KDeclarationContainerImpl container;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String signature;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Object rawBoundReceiver;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final ReflectProperties.a descriptor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 caller;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 defaultCaller;

    /* JADX INFO: renamed from: D7.o$a */
    /* JADX INFO: compiled from: KFunctionImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE7/e;", "Ljava/lang/reflect/Executable;", "a", "()LE7/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Caller2<? extends Executable>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Caller2<Executable> invoke() {
            Object objM1970b;
            Caller2 caller2M2086Q;
            RuntimeTypeMapper3 runtimeTypeMapper3M1914g = RuntimeTypeMapper.f1186a.m1914g(KFunctionImpl.this.mo1851J());
            if (runtimeTypeMapper3M1914g instanceof RuntimeTypeMapper3.d) {
                if (KFunctionImpl.this.m1995H()) {
                    Class<?> clsMo1960k = KFunctionImpl.this.getContainer().mo1960k();
                    List<KParameter> parameters = KFunctionImpl.this.getParameters();
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
                    Iterator<T> it = parameters.iterator();
                    while (it.hasNext()) {
                        String name = ((KParameter) it.next()).getName();
                        Intrinsics3.m34264d(name);
                        arrayList.add(name);
                    }
                    return new AnnotationConstructorCaller(clsMo1960k, arrayList, AnnotationConstructorCaller.a.POSITIONAL_CALL, AnnotationConstructorCaller.b.KOTLIN, null, 16, null);
                }
                objM1970b = KFunctionImpl.this.getContainer().m2066w(((RuntimeTypeMapper3.d) runtimeTypeMapper3M1914g).m1973b());
            } else if (runtimeTypeMapper3M1914g instanceof RuntimeTypeMapper3.e) {
                FunctionDescriptor functionDescriptorMo1851J = KFunctionImpl.this.mo1851J();
                DeclarationDescriptor declarationDescriptorMo1427b = functionDescriptorMo1851J.mo1427b();
                Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
                if (inlineClassesUtils.m35208d(declarationDescriptorMo1427b) && (functionDescriptorMo1851J instanceof ConstructorDescriptor) && ((ConstructorDescriptor) functionDescriptorMo1851J).mo6938y()) {
                    FunctionDescriptor functionDescriptorMo1851J2 = KFunctionImpl.this.mo1851J();
                    KDeclarationContainerImpl container = KFunctionImpl.this.getContainer();
                    String strM1974b = ((RuntimeTypeMapper3.e) runtimeTypeMapper3M1914g).m1974b();
                    List<ValueParameterDescriptor> listMo1444i = KFunctionImpl.this.mo1851J().mo1444i();
                    Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
                    return new ValueClassAwareCaller.b(functionDescriptorMo1851J2, container, strM1974b, listMo1444i);
                }
                RuntimeTypeMapper3.e eVar = (RuntimeTypeMapper3.e) runtimeTypeMapper3M1914g;
                objM1970b = KFunctionImpl.this.getContainer().m2055A(eVar.m1975c(), eVar.m1974b());
            } else if (runtimeTypeMapper3M1914g instanceof RuntimeTypeMapper3.c) {
                objM1970b = ((RuntimeTypeMapper3.c) runtimeTypeMapper3M1914g).getMethod();
            } else {
                if (!(runtimeTypeMapper3M1914g instanceof RuntimeTypeMapper3.b)) {
                    if (!(runtimeTypeMapper3M1914g instanceof RuntimeTypeMapper3.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    List<Method> listM1968b = ((RuntimeTypeMapper3.a) runtimeTypeMapper3M1914g).m1968b();
                    Class<?> clsMo1960k2 = KFunctionImpl.this.getContainer().mo1960k();
                    ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM1968b, 10));
                    Iterator<T> it2 = listM1968b.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((Method) it2.next()).getName());
                    }
                    return new AnnotationConstructorCaller(clsMo1960k2, arrayList2, AnnotationConstructorCaller.a.POSITIONAL_CALL, AnnotationConstructorCaller.b.JAVA, listM1968b);
                }
                objM1970b = ((RuntimeTypeMapper3.b) runtimeTypeMapper3M1914g).m1970b();
            }
            if (objM1970b instanceof Constructor) {
                KFunctionImpl kFunctionImpl = KFunctionImpl.this;
                caller2M2086Q = kFunctionImpl.m2084O((Constructor) objM1970b, kFunctionImpl.mo1851J(), false);
            } else {
                if (!(objM1970b instanceof Method)) {
                    throw new KotlinReflectionInternalError("Could not compute caller for function: " + KFunctionImpl.this.mo1851J() + " (member = " + objM1970b + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                }
                Method method = (Method) objM1970b;
                if (Modifier.isStatic(method.getModifiers())) {
                    caller2M2086Q = KFunctionImpl.this.mo1851J().getAnnotations().mo7216f(C11746N.m1930l()) != null ? KFunctionImpl.this.m2086Q(method) : KFunctionImpl.this.m2087R(method);
                } else {
                    caller2M2086Q = KFunctionImpl.this.m2085P(method);
                }
            }
            return ValueClassAwareCaller2.m3043i(caller2M2086Q, KFunctionImpl.this.mo1851J(), false, 2, null);
        }
    }

    /* JADX INFO: renamed from: D7.o$b */
    /* JADX INFO: compiled from: KFunctionImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE7/e;", "Ljava/lang/reflect/Executable;", "a", "()LE7/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Caller2<? extends Executable>> {
        public b() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x016d  */
        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Caller2<Executable> invoke() {
            GenericDeclaration genericDeclarationM2067x;
            Caller2 caller2M2087R;
            RuntimeTypeMapper3 runtimeTypeMapper3M1914g = RuntimeTypeMapper.f1186a.m1914g(KFunctionImpl.this.mo1851J());
            if (runtimeTypeMapper3M1914g instanceof RuntimeTypeMapper3.e) {
                FunctionDescriptor functionDescriptorMo1851J = KFunctionImpl.this.mo1851J();
                DeclarationDescriptor declarationDescriptorMo1427b = functionDescriptorMo1851J.mo1427b();
                Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
                if (inlineClassesUtils.m35208d(declarationDescriptorMo1427b) && (functionDescriptorMo1851J instanceof ConstructorDescriptor) && ((ConstructorDescriptor) functionDescriptorMo1851J).mo6938y()) {
                    throw new KotlinReflectionInternalError(KFunctionImpl.this.mo1851J().mo1427b() + " cannot have default arguments");
                }
                KDeclarationContainerImpl container = KFunctionImpl.this.getContainer();
                RuntimeTypeMapper3.e eVar = (RuntimeTypeMapper3.e) runtimeTypeMapper3M1914g;
                String strM1975c = eVar.m1975c();
                String strM1974b = eVar.m1974b();
                Member member = KFunctionImpl.this.mo1839C().getMember();
                Intrinsics3.m34264d(member);
                genericDeclarationM2067x = container.m2068y(strM1975c, strM1974b, !Modifier.isStatic(member.getModifiers()));
            } else if (runtimeTypeMapper3M1914g instanceof RuntimeTypeMapper3.d) {
                if (KFunctionImpl.this.m1995H()) {
                    Class<?> clsMo1960k = KFunctionImpl.this.getContainer().mo1960k();
                    List<KParameter> parameters = KFunctionImpl.this.getParameters();
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
                    Iterator<T> it = parameters.iterator();
                    while (it.hasNext()) {
                        String name = ((KParameter) it.next()).getName();
                        Intrinsics3.m34264d(name);
                        arrayList.add(name);
                    }
                    return new AnnotationConstructorCaller(clsMo1960k, arrayList, AnnotationConstructorCaller.a.CALL_BY_NAME, AnnotationConstructorCaller.b.KOTLIN, null, 16, null);
                }
                genericDeclarationM2067x = KFunctionImpl.this.getContainer().m2067x(((RuntimeTypeMapper3.d) runtimeTypeMapper3M1914g).m1973b());
            } else {
                if (runtimeTypeMapper3M1914g instanceof RuntimeTypeMapper3.a) {
                    List<Method> listM1968b = ((RuntimeTypeMapper3.a) runtimeTypeMapper3M1914g).m1968b();
                    Class<?> clsMo1960k2 = KFunctionImpl.this.getContainer().mo1960k();
                    ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM1968b, 10));
                    Iterator<T> it2 = listM1968b.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((Method) it2.next()).getName());
                    }
                    return new AnnotationConstructorCaller(clsMo1960k2, arrayList2, AnnotationConstructorCaller.a.CALL_BY_NAME, AnnotationConstructorCaller.b.JAVA, listM1968b);
                }
                genericDeclarationM2067x = null;
            }
            if (genericDeclarationM2067x instanceof Constructor) {
                KFunctionImpl kFunctionImpl = KFunctionImpl.this;
                caller2M2087R = kFunctionImpl.m2084O((Constructor) genericDeclarationM2067x, kFunctionImpl.mo1851J(), true);
            } else if (!(genericDeclarationM2067x instanceof Method)) {
                caller2M2087R = null;
            } else if (KFunctionImpl.this.mo1851J().getAnnotations().mo7216f(C11746N.m1930l()) != null) {
                DeclarationDescriptor declarationDescriptorMo1427b2 = KFunctionImpl.this.mo1851J().mo1427b();
                Intrinsics3.m34265e(declarationDescriptorMo1427b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                if (((ClassDescriptor) declarationDescriptorMo1427b2).mo4443w()) {
                    caller2M2087R = KFunctionImpl.this.m2087R((Method) genericDeclarationM2067x);
                } else {
                    caller2M2087R = KFunctionImpl.this.m2086Q((Method) genericDeclarationM2067x);
                }
            } else {
                caller2M2087R = KFunctionImpl.this.m2087R((Method) genericDeclarationM2067x);
            }
            if (caller2M2087R != null) {
                return ValueClassAwareCaller2.m3042h(caller2M2087R, KFunctionImpl.this.mo1851J(), true);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: D7.o$c */
    /* JADX INFO: compiled from: KFunctionImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LJ7/y;", "kotlin.jvm.PlatformType", "a", "()LJ7/y;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<FunctionDescriptor> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f1318i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f1318i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FunctionDescriptor invoke() {
            return KFunctionImpl.this.getContainer().m2069z(this.f1318i, KFunctionImpl.this.signature);
        }
    }

    public /* synthetic */ KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kDeclarationContainerImpl, str, str2, functionDescriptor, (i10 & 16) != 0 ? CallableReference.NO_RECEIVER : obj);
    }

    /* JADX INFO: renamed from: S */
    private final Object m2083S() {
        return ValueClassAwareCaller2.m3041g(this.rawBoundReceiver, mo1851J());
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: C */
    public Caller2<?> mo1839C() {
        return (Caller2) this.caller.getValue();
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: D, reason: from getter */
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: E */
    public Caller2<?> mo1841E() {
        return (Caller2) this.defaultCaller.getValue();
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: I */
    public boolean mo1843I() {
        return !Intrinsics3.m34262b(this.rawBoundReceiver, CallableReference.NO_RECEIVER);
    }

    /* JADX INFO: renamed from: O */
    public final CallerImpl<Constructor<?>> m2084O(Constructor<?> member, FunctionDescriptor descriptor, boolean isDefault) {
        if (isDefault || !inlineClassManglingRules.m37792f(descriptor)) {
            return mo1843I() ? new CallerImpl.c(member, m2083S()) : new CallerImpl.e(member);
        }
        return mo1843I() ? new CallerImpl.a(member, m2083S()) : new CallerImpl.b(member);
    }

    /* JADX INFO: renamed from: P */
    public final CallerImpl.h m2085P(Method member) {
        return mo1843I() ? new CallerImpl.h.a(member, m2083S()) : new CallerImpl.h.e(member);
    }

    /* JADX INFO: renamed from: Q */
    public final CallerImpl.h m2086Q(Method member) {
        return mo1843I() ? new CallerImpl.h.b(member) : new CallerImpl.h.f(member);
    }

    /* JADX INFO: renamed from: R */
    public final CallerImpl.h m2087R(Method member) {
        return mo1843I() ? new CallerImpl.h.c(member, m2083S()) : new CallerImpl.h.g(member);
    }

    @Override // p038D7.KCallableImpl
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public FunctionDescriptor mo1851J() {
        T tM1886b = this.descriptor.m1886b(this, f1308t[0]);
        Intrinsics3.m34266f(tM1886b, "getValue(...)");
        return (FunctionDescriptor) tM1886b;
    }

    public boolean equals(Object other) {
        KFunctionImpl kFunctionImplM1921c = C11746N.m1921c(other);
        return kFunctionImplM1921c != null && Intrinsics3.m34262b(getContainer(), kFunctionImplM1921c.getContainer()) && Intrinsics3.m34262b(getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), kFunctionImplM1921c.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()) && Intrinsics3.m34262b(this.signature, kFunctionImplM1921c.signature) && Intrinsics3.m34262b(this.rawBoundReceiver, kFunctionImplM1921c.rawBoundReceiver);
    }

    @Override // p568kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return Caller3.m3022a(mo1839C());
    }

    @Override // p008A7.KCallable
    /* JADX INFO: renamed from: getName */
    public String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
        String strM29900d = mo1851J().getName().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        return strM29900d;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // p488t7.InterfaceC10177a
    public Object invoke() {
        return FunctionWithAllInvokes.a.m1961a(this);
    }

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

    public String toString() {
        return ReflectionObjectRenderer.f1181a.m1901d(mo1851J());
    }

    @Override // p568kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return FunctionWithAllInvokes.a.m1962b(this, obj);
    }

    public KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj) {
        this.container = kDeclarationContainerImpl;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this.descriptor = ReflectProperties.m1882b(functionDescriptor, new c(str));
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this.caller = LazyJVM.m27661a(lazy7, new a());
        this.defaultCaller = LazyJVM.m27661a(lazy7, new b());
    }

    @Override // p568kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public Object mo40893invoke(Object obj, Object obj2) {
        return FunctionWithAllInvokes.a.m1963c(this, obj, obj2);
    }

    @Override // p488t7.InterfaceC10191o
    public Object invoke(Object obj, Object obj2, Object obj3) {
        return FunctionWithAllInvokes.a.m1964d(this, obj, obj2, obj3);
    }

    @Override // p488t7.InterfaceC10192p
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return FunctionWithAllInvokes.a.m1965e(this, obj, obj2, obj3, obj4);
    }

    @Override // p488t7.InterfaceC10194r
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return FunctionWithAllInvokes.a.m1966f(this, obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KFunctionImpl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KFunctionImpl(KDeclarationContainerImpl container, FunctionDescriptor descriptor) {
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(descriptor, "descriptor");
        String strM29900d = descriptor.getName().m29900d();
        Intrinsics3.m34266f(strM29900d, "asString(...)");
        this(container, strM29900d, RuntimeTypeMapper.f1186a.m1914g(descriptor).get_signature(), descriptor, null, 16, null);
    }
}
