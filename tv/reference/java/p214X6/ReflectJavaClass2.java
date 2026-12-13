package p214X6;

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
import p079I6.KDeclarationContainer;
import p160R6.Visibilities;
import p160R6.Visibility2;
import p188U7._Sequences;
import p196V6.JavaVisibilities;
import p196V6.JavaVisibilities2;
import p196V6.JavaVisibilities3;
import p197V7.Strings2;
import p327h7.EnumC5523D;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5546w;
import p327h7.javaTypes4;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Arrays;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: renamed from: X6.l, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaClass2 extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, InterfaceC5530g {

    /* JADX INFO: renamed from: a */
    public final Class<?> f6384a;

    /* JADX INFO: renamed from: X6.l$a */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class a extends FunctionReference implements Function1<Member, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f6385e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "isSynthetic";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(Member.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isSynthetic()Z";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p9) {
            Intrinsics.m19859f(p9, "p0");
            return Boolean.valueOf(p9.isSynthetic());
        }
    }

    /* JADX INFO: renamed from: X6.l$b */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class b extends FunctionReference implements Function1<Constructor<?>, ReflectJavaConstructor> {

        /* JADX INFO: renamed from: e */
        public static final b f6386e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "<init>";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(ReflectJavaConstructor.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Constructor;)V";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaConstructor invoke(Constructor<?> p9) {
            Intrinsics.m19859f(p9, "p0");
            return new ReflectJavaConstructor(p9);
        }
    }

    /* JADX INFO: renamed from: X6.l$c */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class c extends FunctionReference implements Function1<Member, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f6387e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "isSynthetic";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(Member.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isSynthetic()Z";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p9) {
            Intrinsics.m19859f(p9, "p0");
            return Boolean.valueOf(p9.isSynthetic());
        }
    }

    /* JADX INFO: renamed from: X6.l$d */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class d extends FunctionReference implements Function1<Field, ReflectJavaField> {

        /* JADX INFO: renamed from: e */
        public static final d f6388e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "<init>";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(ReflectJavaField.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Field;)V";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaField invoke(Field p9) {
            Intrinsics.m19859f(p9, "p0");
            return new ReflectJavaField(p9);
        }
    }

    /* JADX INFO: renamed from: X6.l$e */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class e extends Lambda implements Function1<Class<?>, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final e f6389e = new e();

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Class<?> cls) {
            String simpleName = cls.getSimpleName();
            Intrinsics.m19858e(simpleName, "getSimpleName(...)");
            return Boolean.valueOf(simpleName.length() == 0);
        }
    }

    /* JADX INFO: renamed from: X6.l$f */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class f extends Lambda implements Function1<Class<?>, Name2> {

        /* JADX INFO: renamed from: e */
        public static final f f6390e = new f();

        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Name2 invoke(Class<?> cls) {
            String simpleName = cls.getSimpleName();
            if (!Name2.m23595l(simpleName)) {
                simpleName = null;
            }
            if (simpleName != null) {
                return Name2.m23594j(simpleName);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: X6.l$g */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public static final class g extends Lambda implements Function1<Method, Boolean> {
        public g() {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001c  */
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Method method) {
            boolean z9 = false;
            if (!method.isSynthetic()) {
                if (ReflectJavaClass2.this.mo7742C()) {
                    ReflectJavaClass2 reflectJavaClass2 = ReflectJavaClass2.this;
                    Intrinsics.m19856c(method);
                    if (!reflectJavaClass2.m7755X(method)) {
                        z9 = true;
                    }
                } else {
                    z9 = true;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: X6.l$h */
    /* JADX INFO: compiled from: ReflectJavaClass.kt */
    public /* synthetic */ class h extends FunctionReference implements Function1<Method, ReflectJavaMethod> {

        /* JADX INFO: renamed from: e */
        public static final h f6392e = new h();

        public h() {
            super(1);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "<init>";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(ReflectJavaMethod.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Method;)V";
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaMethod invoke(Method p9) {
            Intrinsics.m19859f(p9, "p0");
            return new ReflectJavaMethod(p9);
        }
    }

    public ReflectJavaClass2(Class<?> klass) {
        Intrinsics.m19859f(klass, "klass");
        this.f6384a = klass;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: C */
    public boolean mo7742C() {
        return this.f6384a.isEnum();
    }

    @Override // p214X6.ReflectJavaModifierListOwner
    /* JADX INFO: renamed from: E */
    public int mo7743E() {
        return this.f6384a.getModifiers();
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: H */
    public boolean mo7744H() {
        return this.f6384a.isInterface();
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: I */
    public EnumC5523D mo7745I() {
        return null;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: N */
    public Collection<javaTypes4> mo7748N() throws IllegalAccessException, InvocationTargetException {
        Class<?>[] clsArrM7707c = ReflectJavaClass.f6359a.m7707c(this.f6384a);
        if (clsArrM7707c == null) {
            return Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(clsArrM7707c.length);
        for (Class<?> cls : clsArrM7707c) {
            arrayList.add(new ReflectJavaClassifierType(cls));
        }
        return arrayList;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaConstructor> mo7759g() {
        Constructor<?>[] declaredConstructors = this.f6384a.getDeclaredConstructors();
        Intrinsics.m19858e(declaredConstructors, "getDeclaredConstructors(...)");
        return _Sequences.m6910E(_Sequences.m6927y(_Sequences.m6918p(_Arrays.m22219y(declaredConstructors), a.f6385e), b.f6386e));
    }

    @Override // p214X6.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public Class<?> mo7691y() {
        return this.f6384a;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaField> mo7756b() {
        Field[] declaredFields = this.f6384a.getDeclaredFields();
        Intrinsics.m19858e(declaredFields, "getDeclaredFields(...)");
        return _Sequences.m6910E(_Sequences.m6927y(_Sequences.m6918p(_Arrays.m22219y(declaredFields), c.f6387e), d.f6388e));
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public List<Name2> mo7746K() {
        Class<?>[] declaredClasses = this.f6384a.getDeclaredClasses();
        Intrinsics.m19858e(declaredClasses, "getDeclaredClasses(...)");
        return _Sequences.m6910E(_Sequences.m6928z(_Sequences.m6918p(_Arrays.m22219y(declaredClasses), e.f6389e), f.f6390e));
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaMethod> mo7747M() {
        Method[] declaredMethods = this.f6384a.getDeclaredMethods();
        Intrinsics.m19858e(declaredMethods, "getDeclaredMethods(...)");
        return _Sequences.m6910E(_Sequences.m6927y(_Sequences.m6917o(_Arrays.m22219y(declaredMethods), new g()), h.f6392e));
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass2 mo7761m() {
        Class<?> declaringClass = this.f6384a.getDeclaringClass();
        if (declaringClass != null) {
            return new ReflectJavaClass2(declaringClass);
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m7755X(Method method) {
        String name = method.getName();
        if (Intrinsics.m19854a(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Intrinsics.m19858e(parameterTypes, "getParameterTypes(...)");
            return parameterTypes.length == 0;
        }
        if (Intrinsics.m19854a(name, CoreConstants.VALUE_OF)) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: c */
    public boolean mo7757c() throws IllegalAccessException, InvocationTargetException {
        Boolean boolM7710f = ReflectJavaClass.f6359a.m7710f(this.f6384a);
        if (boolM7710f != null) {
            return boolM7710f.booleanValue();
        }
        return false;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: d */
    public FqName mo7758d() {
        FqName fqNameM23551b = reflectClassUtil.m7719a(this.f6384a).m23551b();
        Intrinsics.m19858e(fqNameM23551b, "asSingleFqName(...)");
        return fqNameM23551b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaClass2) && Intrinsics.m19854a(this.f6384a, ((ReflectJavaClass2) obj).f6384a);
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC5524a mo7689f(FqName fqName) {
        return mo7689f(fqName);
    }

    @Override // p327h7.InterfaceC5527d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p327h7.InterfaceC5543t
    public Name2 getName() {
        if (!this.f6384a.isAnonymousClass()) {
            Name2 name2M23594j = Name2.m23594j(this.f6384a.getSimpleName());
            Intrinsics.m19856c(name2M23594j);
            return name2M23594j;
        }
        String name = this.f6384a.getName();
        Intrinsics.m19858e(name, "getName(...)");
        Name2 name2M23594j2 = Name2.m23594j(Strings2.m7175U0(name, ".", null, 2, null));
        Intrinsics.m19856c(name2M23594j2);
        return name2M23594j2;
    }

    @Override // p327h7.InterfaceC5549z
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f6384a.getTypeParameters();
        Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // p327h7.InterfaceC5542s
    public Visibility2 getVisibility() {
        int iMo7743E = mo7743E();
        if (Modifier.isPublic(iMo7743E)) {
            return Visibilities.h.f5117c;
        }
        if (Modifier.isPrivate(iMo7743E)) {
            return Visibilities.e.f5114c;
        }
        if (Modifier.isProtected(iMo7743E)) {
            return Modifier.isStatic(iMo7743E) ? JavaVisibilities3.f5952c : JavaVisibilities2.f5951c;
        }
        return JavaVisibilities.f5950c;
    }

    public int hashCode() {
        return this.f6384a.hashCode();
    }

    @Override // p327h7.InterfaceC5542s
    public boolean isAbstract() {
        return Modifier.isAbstract(mo7743E());
    }

    @Override // p327h7.InterfaceC5542s
    public boolean isFinal() {
        return Modifier.isFinal(mo7743E());
    }

    @Override // p327h7.InterfaceC5542s
    /* JADX INFO: renamed from: l */
    public boolean mo7760l() {
        return Modifier.isStatic(mo7743E());
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: n */
    public Collection<InterfaceC5546w> mo7762n() {
        Object[] objArrM7708d = ReflectJavaClass.f6359a.m7708d(this.f6384a);
        if (objArrM7708d == null) {
            objArrM7708d = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrM7708d.length);
        for (Object obj : objArrM7708d) {
            arrayList.add(new ReflectJavaRecordComponent2(obj));
        }
        return arrayList;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: o */
    public Collection<javaTypes4> mo7763o() {
        if (Intrinsics.m19854a(this.f6384a, Object.class)) {
            return Collections5.m22325m();
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        Type genericSuperclass = this.f6384a.getGenericSuperclass();
        spreadBuilder.m19818a(genericSuperclass != null ? genericSuperclass : Object.class);
        Type[] genericInterfaces = this.f6384a.getGenericInterfaces();
        Intrinsics.m19858e(genericInterfaces, "getGenericInterfaces(...)");
        spreadBuilder.m19819b(genericInterfaces);
        List listM22328p = Collections5.m22328p(spreadBuilder.m19821d(new Type[spreadBuilder.m19820c()]));
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22328p, 10));
        Iterator it = listM22328p.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReflectJavaClassifierType((Type) it.next()));
        }
        return arrayList;
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return false;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: t */
    public boolean mo7764t() {
        return this.f6384a.isAnnotation();
    }

    public String toString() {
        return ReflectJavaClass2.class.getName() + ": " + this.f6384a;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: v */
    public boolean mo7765v() throws IllegalAccessException, InvocationTargetException {
        Boolean boolM7709e = ReflectJavaClass.f6359a.m7709e(this.f6384a);
        if (boolM7709e != null) {
            return boolM7709e.booleanValue();
        }
        return false;
    }

    @Override // p327h7.InterfaceC5530g
    /* JADX INFO: renamed from: w */
    public boolean mo7766w() {
        return false;
    }

    @Override // p214X6.ReflectJavaAnnotationOwner, p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    public ReflectJavaAnnotation mo7689f(FqName fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.m19859f(fqName, "fqName");
        AnnotatedElement annotatedElementMo7691y = mo7691y();
        if (annotatedElementMo7691y == null || (declaredAnnotations = annotatedElementMo7691y.getDeclaredAnnotations()) == null) {
            return null;
        }
        return ReflectJavaAnnotationOwner2.m7736a(declaredAnnotations, fqName);
    }

    @Override // p214X6.ReflectJavaAnnotationOwner, p327h7.InterfaceC5527d
    public List<ReflectJavaAnnotation> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<ReflectJavaAnnotation> listM7737b;
        AnnotatedElement annotatedElementMo7691y = mo7691y();
        return (annotatedElementMo7691y == null || (declaredAnnotations = annotatedElementMo7691y.getDeclaredAnnotations()) == null || (listM7737b = ReflectJavaAnnotationOwner2.m7737b(declaredAnnotations)) == null) ? Collections5.m22325m() : listM7737b;
    }
}
