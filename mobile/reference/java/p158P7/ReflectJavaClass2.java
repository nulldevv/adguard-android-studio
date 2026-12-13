package p158P7;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p008A7.KDeclarationContainer;
import p098J7.Visibilities;
import p098J7.Visibility2;
import p129M8._Sequences;
import p138N7.JavaVisibilities;
import p138N7.JavaVisibilities2;
import p138N7.JavaVisibilities3;
import p139N8.Strings2;
import p258Z7.EnumC2674D;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2697w;
import p258Z7.javaTypes4;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Arrays;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: renamed from: P7.l, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClass2 extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, InterfaceC2681g {

    /* JADX INFO: renamed from: a */
    public final Class<?> f8437a;

    /* JADX INFO: renamed from: P7.l$a */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<Member, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f8438e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p10) {
            Intrinsics3.m34267g(p10, "p0");
            return Boolean.valueOf(p10.isSynthetic());
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "isSynthetic";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(Member.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isSynthetic()Z";
        }
    }

    /* JADX INFO: renamed from: P7.l$b */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class b extends FunctionReference implements Function1<Constructor<?>, ReflectJavaConstructor> {

        /* JADX INFO: renamed from: e */
        public static final b f8439e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaConstructor invoke(Constructor<?> p10) {
            Intrinsics3.m34267g(p10, "p0");
            return new ReflectJavaConstructor(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "<init>";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(ReflectJavaConstructor.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Constructor;)V";
        }
    }

    /* JADX INFO: renamed from: P7.l$c */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class c extends FunctionReference implements Function1<Member, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f8440e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p10) {
            Intrinsics3.m34267g(p10, "p0");
            return Boolean.valueOf(p10.isSynthetic());
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "isSynthetic";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(Member.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isSynthetic()Z";
        }
    }

    /* JADX INFO: renamed from: P7.l$d */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class d extends FunctionReference implements Function1<Field, ReflectJavaField> {

        /* JADX INFO: renamed from: e */
        public static final d f8441e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaField invoke(Field p10) {
            Intrinsics3.m34267g(p10, "p0");
            return new ReflectJavaField(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "<init>";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(ReflectJavaField.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Field;)V";
        }
    }

    /* JADX INFO: renamed from: P7.l$e */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class e extends Lambda implements Function1<Class<?>, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final e f8442e = new e();

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Class<?> cls) {
            String simpleName = cls.getSimpleName();
            Intrinsics3.m34266f(simpleName, "getSimpleName(...)");
            return Boolean.valueOf(simpleName.length() == 0);
        }
    }

    /* JADX INFO: renamed from: P7.l$f */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class f extends Lambda implements Function1<Class<?>, Name2> {

        /* JADX INFO: renamed from: e */
        public static final f f8443e = new f();

        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Name2 invoke(Class<?> cls) {
            String simpleName = cls.getSimpleName();
            if (!Name2.m29898l(simpleName)) {
                simpleName = null;
            }
            if (simpleName != null) {
                return Name2.m29897j(simpleName);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: P7.l$g */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class g extends Lambda implements Function1<Method, Boolean> {
        public g() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001c  */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Method method) {
            boolean z9 = false;
            if (!method.isSynthetic()) {
                if (ReflectJavaClass2.this.mo9753C()) {
                    ReflectJavaClass2 reflectJavaClass2 = ReflectJavaClass2.this;
                    Intrinsics3.m34264d(method);
                    if (!reflectJavaClass2.m9766X(method)) {
                        z9 = true;
                    }
                } else {
                    z9 = true;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: P7.l$h */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class h extends FunctionReference implements Function1<Method, ReflectJavaMethod> {

        /* JADX INFO: renamed from: e */
        public static final h f8445e = new h();

        public h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaMethod invoke(Method p10) {
            Intrinsics3.m34267g(p10, "p0");
            return new ReflectJavaMethod(p10);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "<init>";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(ReflectJavaMethod.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Method;)V";
        }
    }

    public ReflectJavaClass2(Class<?> klass) {
        Intrinsics3.m34267g(klass, "klass");
        this.f8437a = klass;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: C */
    public boolean mo9753C() {
        return this.f8437a.isEnum();
    }

    @Override // p158P7.ReflectJavaModifierListOwner
    /* JADX INFO: renamed from: E */
    public int mo9754E() {
        return this.f8437a.getModifiers();
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: H */
    public boolean mo9755H() {
        return this.f8437a.isInterface();
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: I */
    public EnumC2674D mo9756I() {
        return null;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: N */
    public Collection<javaTypes4> mo9759N() throws IllegalAccessException, InvocationTargetException {
        Class<?>[] clsArrM9718c = ReflectJavaClass.f8412a.m9718c(this.f8437a);
        if (clsArrM9718c == null) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(clsArrM9718c.length);
        for (Class<?> cls : clsArrM9718c) {
            arrayList.add(new ReflectJavaClassifierType(cls));
        }
        return arrayList;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaConstructor> mo9770g() {
        Constructor<?>[] declaredConstructors = this.f8437a.getDeclaredConstructors();
        Intrinsics3.m34266f(declaredConstructors, "getDeclaredConstructors(...)");
        return _Sequences.m8222F(_Sequences.m8239y(_Sequences.m8230p(_Arrays.m28518y(declaredConstructors), a.f8438e), b.f8439e));
    }

    @Override // p158P7.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public Class<?> mo9702y() {
        return this.f8437a;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaField> mo9767b() {
        Field[] declaredFields = this.f8437a.getDeclaredFields();
        Intrinsics3.m34266f(declaredFields, "getDeclaredFields(...)");
        return _Sequences.m8222F(_Sequences.m8239y(_Sequences.m8230p(_Arrays.m28518y(declaredFields), c.f8440e), d.f8441e));
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public List<Name2> mo9757K() {
        Class<?>[] declaredClasses = this.f8437a.getDeclaredClasses();
        Intrinsics3.m34266f(declaredClasses, "getDeclaredClasses(...)");
        return _Sequences.m8222F(_Sequences.m8240z(_Sequences.m8230p(_Arrays.m28518y(declaredClasses), e.f8442e), f.f8443e));
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaMethod> mo9758M() {
        Method[] declaredMethods = this.f8437a.getDeclaredMethods();
        Intrinsics3.m34266f(declaredMethods, "getDeclaredMethods(...)");
        return _Sequences.m8222F(_Sequences.m8239y(_Sequences.m8229o(_Arrays.m28518y(declaredMethods), new g()), h.f8445e));
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass2 mo9772m() {
        Class<?> declaringClass = this.f8437a.getDeclaringClass();
        if (declaringClass != null) {
            return new ReflectJavaClass2(declaringClass);
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m9766X(Method method) {
        String name = method.getName();
        if (Intrinsics3.m34262b(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Intrinsics3.m34266f(parameterTypes, "getParameterTypes(...)");
            return parameterTypes.length == 0;
        }
        if (Intrinsics3.m34262b(name, CoreConstants.VALUE_OF)) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: c */
    public boolean mo9768c() throws IllegalAccessException, InvocationTargetException {
        Boolean boolM9721f = ReflectJavaClass.f8412a.m9721f(this.f8437a);
        if (boolM9721f != null) {
            return boolM9721f.booleanValue();
        }
        return false;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: d */
    public FqName mo9769d() {
        FqName fqNameM29854b = reflectClassUtil.m9730a(this.f8437a).m29854b();
        Intrinsics3.m34266f(fqNameM29854b, "asSingleFqName(...)");
        return fqNameM29854b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaClass2) && Intrinsics3.m34262b(this.f8437a, ((ReflectJavaClass2) obj).f8437a);
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC2675a mo9700f(FqName fqName) {
        return mo9700f(fqName);
    }

    @Override // p258Z7.InterfaceC2678d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p258Z7.InterfaceC2694t
    public Name2 getName() {
        if (!this.f8437a.isAnonymousClass()) {
            Name2 name2M29897j = Name2.m29897j(this.f8437a.getSimpleName());
            Intrinsics3.m34264d(name2M29897j);
            return name2M29897j;
        }
        String name = this.f8437a.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        Name2 name2M29897j2 = Name2.m29897j(Strings2.m9029U0(name, ".", null, 2, null));
        Intrinsics3.m34264d(name2M29897j2);
        return name2M29897j2;
    }

    @Override // p258Z7.InterfaceC2700z
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f8437a.getTypeParameters();
        Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // p258Z7.InterfaceC2693s
    public Visibility2 getVisibility() {
        int iMo9754E = mo9754E();
        if (Modifier.isPublic(iMo9754E)) {
            return Visibilities.h.f5880c;
        }
        if (Modifier.isPrivate(iMo9754E)) {
            return Visibilities.e.f5877c;
        }
        if (Modifier.isProtected(iMo9754E)) {
            return Modifier.isStatic(iMo9754E) ? JavaVisibilities3.f7595c : JavaVisibilities2.f7594c;
        }
        return JavaVisibilities.f7593c;
    }

    public int hashCode() {
        return this.f8437a.hashCode();
    }

    @Override // p258Z7.InterfaceC2693s
    public boolean isAbstract() {
        return Modifier.isAbstract(mo9754E());
    }

    @Override // p258Z7.InterfaceC2693s
    public boolean isFinal() {
        return Modifier.isFinal(mo9754E());
    }

    @Override // p258Z7.InterfaceC2693s
    /* JADX INFO: renamed from: l */
    public boolean mo9771l() {
        return Modifier.isStatic(mo9754E());
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: n */
    public Collection<InterfaceC2697w> mo9773n() {
        Object[] objArrM9719d = ReflectJavaClass.f8412a.m9719d(this.f8437a);
        if (objArrM9719d == null) {
            objArrM9719d = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrM9719d.length);
        for (Object obj : objArrM9719d) {
            arrayList.add(new ReflectJavaRecordComponent2(obj));
        }
        return arrayList;
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return false;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: p */
    public Collection<javaTypes4> mo9774p() {
        if (Intrinsics3.m34262b(this.f8437a, Object.class)) {
            return Collections4.m28624m();
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        Type genericSuperclass = this.f8437a.getGenericSuperclass();
        spreadBuilder.m34225a(genericSuperclass != null ? genericSuperclass : Object.class);
        Type[] genericInterfaces = this.f8437a.getGenericInterfaces();
        Intrinsics3.m34266f(genericInterfaces, "getGenericInterfaces(...)");
        spreadBuilder.m34226b(genericInterfaces);
        List listM28627p = Collections4.m28627p(spreadBuilder.m34228d(new Type[spreadBuilder.m34227c()]));
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28627p, 10));
        Iterator it = listM28627p.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReflectJavaClassifierType((Type) it.next()));
        }
        return arrayList;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: t */
    public boolean mo9775t() {
        return this.f8437a.isAnnotation();
    }

    public String toString() {
        return ReflectJavaClass2.class.getName() + ": " + this.f8437a;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: v */
    public boolean mo9776v() throws IllegalAccessException, InvocationTargetException {
        Boolean boolM9720e = ReflectJavaClass.f8412a.m9720e(this.f8437a);
        if (boolM9720e != null) {
            return boolM9720e.booleanValue();
        }
        return false;
    }

    @Override // p258Z7.InterfaceC2681g
    /* JADX INFO: renamed from: w */
    public boolean mo9777w() {
        return false;
    }

    @Override // p158P7.ReflectJavaAnnotationOwner, p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    public ReflectJavaAnnotation mo9700f(FqName fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics3.m34267g(fqName, "fqName");
        AnnotatedElement annotatedElementMo9702y = mo9702y();
        if (annotatedElementMo9702y == null || (declaredAnnotations = annotatedElementMo9702y.getDeclaredAnnotations()) == null) {
            return null;
        }
        return ReflectJavaAnnotationOwner2.m9747a(declaredAnnotations, fqName);
    }

    @Override // p158P7.ReflectJavaAnnotationOwner, p258Z7.InterfaceC2678d
    public List<ReflectJavaAnnotation> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<ReflectJavaAnnotation> listM9748b;
        AnnotatedElement annotatedElementMo9702y = mo9702y();
        return (annotatedElementMo9702y == null || (declaredAnnotations = annotatedElementMo9702y.getDeclaredAnnotations()) == null || (listM9748b = ReflectJavaAnnotationOwner2.m9748b(declaredAnnotations)) == null) ? Collections4.m28624m() : listM9748b;
    }
}
