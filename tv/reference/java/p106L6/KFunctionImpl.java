package p106L6;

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
import p016B6.InterfaceC0107a;
import p079I6.KFunction;
import p079I6.KParameter;
import p079I6.KProperty4;
import p115M6.AnnotationConstructorCaller;
import p115M6.Caller2;
import p115M6.Caller3;
import p115M6.CallerImpl;
import p115M6.ValueClassAwareCaller;
import p115M6.ValueClassAwareCaller2;
import p160R6.ClassDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.ValueParameterDescriptor;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Iterables2;
import p457u7.inlineClassesUtils;
import p507z7.inlineClassManglingRules;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.CallableReference;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionBase;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L6.o, reason: use source file name */
/* JADX INFO: compiled from: KFunctionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB7\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0011B+\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J5\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001e2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u0010\t\u001a\u00020\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u0010:\u001a\u0006\u0012\u0002\b\u0003058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R!\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u0001058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010(R\u0014\u0010E\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010&R\u0014\u0010F\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010AR\u0014\u0010G\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010AR\u0014\u0010H\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010AR\u0014\u0010I\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010AR\u0014\u0010J\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010A¨\u0006K"}, m19802d2 = {"LL6/o;", "LL6/j;", "", "LI6/f;", "Lkotlin/jvm/internal/l;", "LL6/g;", "LL6/n;", "container", "LR6/y;", "descriptor", "<init>", "(LL6/n;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "descriptorInitialValue", "rawBoundReceiver", "(LL6/n;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "boundReceiver", "(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/lang/reflect/Method;", "member", "LM6/f$h;", "R", "(Ljava/lang/reflect/Method;)LM6/f$h;", "Q", "P", "Ljava/lang/reflect/Constructor;", "", "isDefault", "LM6/f;", "O", "(Ljava/lang/reflect/Constructor;LR6/y;Z)LM6/f;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "n", "LL6/n;", "D", "()LL6/n;", "o", "Ljava/lang/String;", "p", "Ljava/lang/Object;", "q", "LL6/H$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "LM6/e;", "r", "Lm6/g;", "C", "()LM6/e;", "caller", "s", "E", "defaultCaller", "S", "()Ljava/lang/Object;", "I", "()Z", "isBound", "getName", "getArity", "arity", "isInline", "isExternal", "isOperator", "isInfix", "isSuspend", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KFunctionImpl extends KCallableImpl<Object> implements FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes {

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ KProperty4<Object>[] f3196t = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(KFunctionImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};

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

    /* JADX INFO: renamed from: L6.o$a */
    /* JADX INFO: compiled from: KFunctionImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LM6/e;", "Ljava/lang/reflect/Executable;", "a", "()LM6/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Caller2<? extends Executable>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Caller2<Executable> invoke() {
            Object objM3814b;
            Caller2 caller2M3929Q;
            RuntimeTypeMapper3 runtimeTypeMapper3M3758g = RuntimeTypeMapper.f3074a.m3758g(KFunctionImpl.this.mo3695J());
            if (runtimeTypeMapper3M3758g instanceof RuntimeTypeMapper3.d) {
                if (KFunctionImpl.this.m3839H()) {
                    Class<?> clsMo3804i = KFunctionImpl.this.getContainer().mo3804i();
                    List<KParameter> parameters = KFunctionImpl.this.getParameters();
                    ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
                    Iterator<T> it = parameters.iterator();
                    while (it.hasNext()) {
                        String name = ((KParameter) it.next()).getName();
                        Intrinsics.m19856c(name);
                        arrayList.add(name);
                    }
                    return new AnnotationConstructorCaller(clsMo3804i, arrayList, AnnotationConstructorCaller.a.POSITIONAL_CALL, AnnotationConstructorCaller.b.KOTLIN, null, 16, null);
                }
                objM3814b = KFunctionImpl.this.getContainer().m3909w(((RuntimeTypeMapper3.d) runtimeTypeMapper3M3758g).m3817b());
            } else if (runtimeTypeMapper3M3758g instanceof RuntimeTypeMapper3.e) {
                FunctionDescriptor functionDescriptorMo3695J = KFunctionImpl.this.mo3695J();
                DeclarationDescriptor declarationDescriptorMo1806b = functionDescriptorMo3695J.mo1806b();
                Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
                if (inlineClassesUtils.m25335d(declarationDescriptorMo1806b) && (functionDescriptorMo3695J instanceof ConstructorDescriptor) && ((ConstructorDescriptor) functionDescriptorMo3695J).mo5817x()) {
                    FunctionDescriptor functionDescriptorMo3695J2 = KFunctionImpl.this.mo3695J();
                    KDeclarationContainerImpl container = KFunctionImpl.this.getContainer();
                    String strM3818b = ((RuntimeTypeMapper3.e) runtimeTypeMapper3M3758g).m3818b();
                    List<ValueParameterDescriptor> listMo3437i = KFunctionImpl.this.mo3695J().mo3437i();
                    Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
                    return new ValueClassAwareCaller.b(functionDescriptorMo3695J2, container, strM3818b, listMo3437i);
                }
                RuntimeTypeMapper3.e eVar = (RuntimeTypeMapper3.e) runtimeTypeMapper3M3758g;
                objM3814b = KFunctionImpl.this.getContainer().m3898A(eVar.m3819c(), eVar.m3818b());
            } else if (runtimeTypeMapper3M3758g instanceof RuntimeTypeMapper3.c) {
                objM3814b = ((RuntimeTypeMapper3.c) runtimeTypeMapper3M3758g).getMethod();
            } else {
                if (!(runtimeTypeMapper3M3758g instanceof RuntimeTypeMapper3.b)) {
                    if (!(runtimeTypeMapper3M3758g instanceof RuntimeTypeMapper3.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    List<Method> listM3812b = ((RuntimeTypeMapper3.a) runtimeTypeMapper3M3758g).m3812b();
                    Class<?> clsMo3804i2 = KFunctionImpl.this.getContainer().mo3804i();
                    ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM3812b, 10));
                    Iterator<T> it2 = listM3812b.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((Method) it2.next()).getName());
                    }
                    return new AnnotationConstructorCaller(clsMo3804i2, arrayList2, AnnotationConstructorCaller.a.POSITIONAL_CALL, AnnotationConstructorCaller.b.JAVA, listM3812b);
                }
                objM3814b = ((RuntimeTypeMapper3.b) runtimeTypeMapper3M3758g).m3814b();
            }
            if (objM3814b instanceof Constructor) {
                KFunctionImpl kFunctionImpl = KFunctionImpl.this;
                caller2M3929Q = kFunctionImpl.m3927O((Constructor) objM3814b, kFunctionImpl.mo3695J(), false);
            } else {
                if (!(objM3814b instanceof Method)) {
                    throw new KotlinReflectionInternalError("Could not compute caller for function: " + KFunctionImpl.this.mo3695J() + " (member = " + objM3814b + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                }
                Method method = (Method) objM3814b;
                if (Modifier.isStatic(method.getModifiers())) {
                    caller2M3929Q = KFunctionImpl.this.mo3695J().getAnnotations().mo1766f(C7932N.m3774l()) != null ? KFunctionImpl.this.m3929Q(method) : KFunctionImpl.this.m3930R(method);
                } else {
                    caller2M3929Q = KFunctionImpl.this.m3928P(method);
                }
            }
            return ValueClassAwareCaller2.m4244i(caller2M3929Q, KFunctionImpl.this.mo3695J(), false, 2, null);
        }
    }

    /* JADX INFO: renamed from: L6.o$b */
    /* JADX INFO: compiled from: KFunctionImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LM6/e;", "Ljava/lang/reflect/Executable;", "a", "()LM6/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Caller2<? extends Executable>> {
        public b() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x016d  */
        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Caller2<Executable> invoke() {
            GenericDeclaration genericDeclarationM3910x;
            Caller2 caller2M3930R;
            RuntimeTypeMapper3 runtimeTypeMapper3M3758g = RuntimeTypeMapper.f3074a.m3758g(KFunctionImpl.this.mo3695J());
            if (runtimeTypeMapper3M3758g instanceof RuntimeTypeMapper3.e) {
                FunctionDescriptor functionDescriptorMo3695J = KFunctionImpl.this.mo3695J();
                DeclarationDescriptor declarationDescriptorMo1806b = functionDescriptorMo3695J.mo1806b();
                Intrinsics.m19858e(declarationDescriptorMo1806b, "getContainingDeclaration(...)");
                if (inlineClassesUtils.m25335d(declarationDescriptorMo1806b) && (functionDescriptorMo3695J instanceof ConstructorDescriptor) && ((ConstructorDescriptor) functionDescriptorMo3695J).mo5817x()) {
                    throw new KotlinReflectionInternalError(KFunctionImpl.this.mo3695J().mo1806b() + " cannot have default arguments");
                }
                KDeclarationContainerImpl container = KFunctionImpl.this.getContainer();
                RuntimeTypeMapper3.e eVar = (RuntimeTypeMapper3.e) runtimeTypeMapper3M3758g;
                String strM3819c = eVar.m3819c();
                String strM3818b = eVar.m3818b();
                Member member = KFunctionImpl.this.mo3683C().getMember();
                Intrinsics.m19856c(member);
                genericDeclarationM3910x = container.m3911y(strM3819c, strM3818b, !Modifier.isStatic(member.getModifiers()));
            } else if (runtimeTypeMapper3M3758g instanceof RuntimeTypeMapper3.d) {
                if (KFunctionImpl.this.m3839H()) {
                    Class<?> clsMo3804i = KFunctionImpl.this.getContainer().mo3804i();
                    List<KParameter> parameters = KFunctionImpl.this.getParameters();
                    ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
                    Iterator<T> it = parameters.iterator();
                    while (it.hasNext()) {
                        String name = ((KParameter) it.next()).getName();
                        Intrinsics.m19856c(name);
                        arrayList.add(name);
                    }
                    return new AnnotationConstructorCaller(clsMo3804i, arrayList, AnnotationConstructorCaller.a.CALL_BY_NAME, AnnotationConstructorCaller.b.KOTLIN, null, 16, null);
                }
                genericDeclarationM3910x = KFunctionImpl.this.getContainer().m3910x(((RuntimeTypeMapper3.d) runtimeTypeMapper3M3758g).m3817b());
            } else {
                if (runtimeTypeMapper3M3758g instanceof RuntimeTypeMapper3.a) {
                    List<Method> listM3812b = ((RuntimeTypeMapper3.a) runtimeTypeMapper3M3758g).m3812b();
                    Class<?> clsMo3804i2 = KFunctionImpl.this.getContainer().mo3804i();
                    ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM3812b, 10));
                    Iterator<T> it2 = listM3812b.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((Method) it2.next()).getName());
                    }
                    return new AnnotationConstructorCaller(clsMo3804i2, arrayList2, AnnotationConstructorCaller.a.CALL_BY_NAME, AnnotationConstructorCaller.b.JAVA, listM3812b);
                }
                genericDeclarationM3910x = null;
            }
            if (genericDeclarationM3910x instanceof Constructor) {
                KFunctionImpl kFunctionImpl = KFunctionImpl.this;
                caller2M3930R = kFunctionImpl.m3927O((Constructor) genericDeclarationM3910x, kFunctionImpl.mo3695J(), true);
            } else if (!(genericDeclarationM3910x instanceof Method)) {
                caller2M3930R = null;
            } else if (KFunctionImpl.this.mo3695J().getAnnotations().mo1766f(C7932N.m3774l()) != null) {
                DeclarationDescriptor declarationDescriptorMo1806b2 = KFunctionImpl.this.mo3695J().mo1806b();
                Intrinsics.m19857d(declarationDescriptorMo1806b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                if (((ClassDescriptor) declarationDescriptorMo1806b2).mo1817v()) {
                    caller2M3930R = KFunctionImpl.this.m3930R((Method) genericDeclarationM3910x);
                } else {
                    caller2M3930R = KFunctionImpl.this.m3929Q((Method) genericDeclarationM3910x);
                }
            } else {
                caller2M3930R = KFunctionImpl.this.m3930R((Method) genericDeclarationM3910x);
            }
            if (caller2M3930R != null) {
                return ValueClassAwareCaller2.m4243h(caller2M3930R, KFunctionImpl.this.mo3695J(), true);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: L6.o$c */
    /* JADX INFO: compiled from: KFunctionImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LR6/y;", "kotlin.jvm.PlatformType", "a", "()LR6/y;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<FunctionDescriptor> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f3206i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f3206i = str;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FunctionDescriptor invoke() {
            return KFunctionImpl.this.getContainer().m3912z(this.f3206i, KFunctionImpl.this.signature);
        }
    }

    public /* synthetic */ KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(kDeclarationContainerImpl, str, str2, functionDescriptor, (i9 & 16) != 0 ? CallableReference.NO_RECEIVER : obj);
    }

    /* JADX INFO: renamed from: S */
    private final Object m3926S() {
        return ValueClassAwareCaller2.m4242g(this.rawBoundReceiver, mo3695J());
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: C */
    public Caller2<?> mo3683C() {
        return (Caller2) this.caller.getValue();
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: D, reason: from getter */
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: E */
    public Caller2<?> mo3685E() {
        return (Caller2) this.defaultCaller.getValue();
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: I */
    public boolean mo3687I() {
        return !Intrinsics.m19854a(this.rawBoundReceiver, CallableReference.NO_RECEIVER);
    }

    /* JADX INFO: renamed from: O */
    public final CallerImpl<Constructor<?>> m3927O(Constructor<?> member, FunctionDescriptor descriptor, boolean isDefault) {
        if (isDefault || !inlineClassManglingRules.m26397f(descriptor)) {
            return mo3687I() ? new CallerImpl.c(member, m3926S()) : new CallerImpl.e(member);
        }
        return mo3687I() ? new CallerImpl.a(member, m3926S()) : new CallerImpl.b(member);
    }

    /* JADX INFO: renamed from: P */
    public final CallerImpl.h m3928P(Method member) {
        return mo3687I() ? new CallerImpl.h.a(member, m3926S()) : new CallerImpl.h.e(member);
    }

    /* JADX INFO: renamed from: Q */
    public final CallerImpl.h m3929Q(Method member) {
        return mo3687I() ? new CallerImpl.h.b(member) : new CallerImpl.h.f(member);
    }

    /* JADX INFO: renamed from: R */
    public final CallerImpl.h m3930R(Method member) {
        return mo3687I() ? new CallerImpl.h.c(member, m3926S()) : new CallerImpl.h.g(member);
    }

    @Override // p106L6.KCallableImpl
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public FunctionDescriptor mo3695J() {
        T tM3730b = this.descriptor.m3730b(this, f3196t[0]);
        Intrinsics.m19858e(tM3730b, "getValue(...)");
        return (FunctionDescriptor) tM3730b;
    }

    public boolean equals(Object other) {
        KFunctionImpl kFunctionImplM3765c = C7932N.m3765c(other);
        return kFunctionImplM3765c != null && Intrinsics.m19854a(getContainer(), kFunctionImplM3765c.getContainer()) && Intrinsics.m19854a(getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), kFunctionImplM3765c.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()) && Intrinsics.m19854a(this.signature, kFunctionImplM3765c.signature) && Intrinsics.m19854a(this.rawBoundReceiver, kFunctionImplM3765c.rawBoundReceiver);
    }

    @Override // p522kotlin.jvm.internal.FunctionBase
    public int getArity() {
        return Caller3.m4223a(mo3683C());
    }

    @Override // p079I6.KCallable
    /* JADX INFO: renamed from: getName */
    public String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
        String strM23597e = mo3695J().getName().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        return strM23597e;
    }

    public int hashCode() {
        return (((getContainer().hashCode() * 31) + getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String().hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // p016B6.InterfaceC0107a
    public Object invoke() {
        return FunctionWithAllInvokes.a.m3805a(this);
    }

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

    public String toString() {
        return ReflectionObjectRenderer.f3069a.m3745d(mo3695J());
    }

    @Override // p522kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return FunctionWithAllInvokes.a.m3806b(this, obj);
    }

    public KFunctionImpl(KDeclarationContainerImpl kDeclarationContainerImpl, String str, String str2, FunctionDescriptor functionDescriptor, Object obj) {
        this.container = kDeclarationContainerImpl;
        this.signature = str2;
        this.rawBoundReceiver = obj;
        this.descriptor = ReflectProperties.m3727c(functionDescriptor, new c(str));
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this.caller = LazyJVM.m21606b(lazy7, new a());
        this.defaultCaller = LazyJVM.m21606b(lazy7, new b());
    }

    @Override // p522kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public Object mo26418invoke(Object obj, Object obj2) {
        return FunctionWithAllInvokes.a.m3807c(this, obj, obj2);
    }

    @Override // p016B6.InterfaceC0121o
    public Object invoke(Object obj, Object obj2, Object obj3) {
        return FunctionWithAllInvokes.a.m3808d(this, obj, obj2, obj3);
    }

    @Override // p016B6.InterfaceC0122p
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return FunctionWithAllInvokes.a.m3809e(this, obj, obj2, obj3, obj4);
    }

    @Override // p016B6.InterfaceC0124r
    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return FunctionWithAllInvokes.a.m3810f(this, obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KFunctionImpl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KFunctionImpl(KDeclarationContainerImpl container, FunctionDescriptor descriptor) {
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(descriptor, "descriptor");
        String strM23597e = descriptor.getName().m23597e();
        Intrinsics.m19858e(strM23597e, "asString(...)");
        this(container, strM23597e, RuntimeTypeMapper.f3074a.m3758g(descriptor).get_signature(), descriptor, null, 16, null);
    }
}
