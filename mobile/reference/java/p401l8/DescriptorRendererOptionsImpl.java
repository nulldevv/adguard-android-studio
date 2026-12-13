package p401l8;

import java.lang.reflect.Field;
import java.util.Set;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p098J7.ValueParameterDescriptor;
import p108K7.AnnotationDescriptor;
import p139N8.StringsJVM;
import p334f7.Sets2;
import p368i8.FqName;
import p434o8.AbstractC9874g;
import p521w7.Delegates;
import p521w7.Interfaces2;
import p521w7.ObservableProperty;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.MutablePropertyReference1Impl;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: l8.g, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRendererOptionsImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorRendererOptionsImpl implements DescriptorRenderer4 {

    /* JADX INFO: renamed from: Y */
    public static final /* synthetic */ KProperty4<Object>[] f37055Y = {Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), Reflection.m34220f(new MutablePropertyReference1Impl(Reflection.m34216b(DescriptorRendererOptionsImpl.class), "informativeErrorType", "getInformativeErrorType()Z"))};

    /* JADX INFO: renamed from: A */
    public final Interfaces2 f37056A;

    /* JADX INFO: renamed from: B */
    public final Interfaces2 f37057B;

    /* JADX INFO: renamed from: C */
    public final Interfaces2 f37058C;

    /* JADX INFO: renamed from: D */
    public final Interfaces2 f37059D;

    /* JADX INFO: renamed from: E */
    public final Interfaces2 f37060E;

    /* JADX INFO: renamed from: F */
    public final Interfaces2 f37061F;

    /* JADX INFO: renamed from: G */
    public final Interfaces2 f37062G;

    /* JADX INFO: renamed from: H */
    public final Interfaces2 f37063H;

    /* JADX INFO: renamed from: I */
    public final Interfaces2 f37064I;

    /* JADX INFO: renamed from: J */
    public final Interfaces2 f37065J;

    /* JADX INFO: renamed from: K */
    public final Interfaces2 f37066K;

    /* JADX INFO: renamed from: L */
    public final Interfaces2 f37067L;

    /* JADX INFO: renamed from: M */
    public final Interfaces2 f37068M;

    /* JADX INFO: renamed from: N */
    public final Interfaces2 f37069N;

    /* JADX INFO: renamed from: O */
    public final Interfaces2 f37070O;

    /* JADX INFO: renamed from: P */
    public final Interfaces2 f37071P;

    /* JADX INFO: renamed from: Q */
    public final Interfaces2 f37072Q;

    /* JADX INFO: renamed from: R */
    public final Interfaces2 f37073R;

    /* JADX INFO: renamed from: S */
    public final Interfaces2 f37074S;

    /* JADX INFO: renamed from: T */
    public final Interfaces2 f37075T;

    /* JADX INFO: renamed from: U */
    public final Interfaces2 f37076U;

    /* JADX INFO: renamed from: V */
    public final Interfaces2 f37077V;

    /* JADX INFO: renamed from: W */
    public final Interfaces2 f37078W;

    /* JADX INFO: renamed from: X */
    public final Interfaces2 f37079X;

    /* JADX INFO: renamed from: a */
    public boolean f37080a;

    /* JADX INFO: renamed from: b */
    public final Interfaces2 f37081b = m34633n0(ClassifierNamePolicy.c.f37019a);

    /* JADX INFO: renamed from: c */
    public final Interfaces2 f37082c;

    /* JADX INFO: renamed from: d */
    public final Interfaces2 f37083d;

    /* JADX INFO: renamed from: e */
    public final Interfaces2 f37084e;

    /* JADX INFO: renamed from: f */
    public final Interfaces2 f37085f;

    /* JADX INFO: renamed from: g */
    public final Interfaces2 f37086g;

    /* JADX INFO: renamed from: h */
    public final Interfaces2 f37087h;

    /* JADX INFO: renamed from: i */
    public final Interfaces2 f37088i;

    /* JADX INFO: renamed from: j */
    public final Interfaces2 f37089j;

    /* JADX INFO: renamed from: k */
    public final Interfaces2 f37090k;

    /* JADX INFO: renamed from: l */
    public final Interfaces2 f37091l;

    /* JADX INFO: renamed from: m */
    public final Interfaces2 f37092m;

    /* JADX INFO: renamed from: n */
    public final Interfaces2 f37093n;

    /* JADX INFO: renamed from: o */
    public final Interfaces2 f37094o;

    /* JADX INFO: renamed from: p */
    public final Interfaces2 f37095p;

    /* JADX INFO: renamed from: q */
    public final Interfaces2 f37096q;

    /* JADX INFO: renamed from: r */
    public final Interfaces2 f37097r;

    /* JADX INFO: renamed from: s */
    public final Interfaces2 f37098s;

    /* JADX INFO: renamed from: t */
    public final Interfaces2 f37099t;

    /* JADX INFO: renamed from: u */
    public final Interfaces2 f37100u;

    /* JADX INFO: renamed from: v */
    public final Interfaces2 f37101v;

    /* JADX INFO: renamed from: w */
    public final Interfaces2 f37102w;

    /* JADX INFO: renamed from: x */
    public final Interfaces2 f37103x;

    /* JADX INFO: renamed from: y */
    public final Interfaces2 f37104y;

    /* JADX INFO: renamed from: z */
    public final Interfaces2 f37105z;

    /* JADX INFO: renamed from: l8.g$a */
    /* JADX INFO: compiled from: DescriptorRendererOptionsImpl.kt */
    public static final class a extends Lambda implements Function1<ValueParameterDescriptor, String> {

        /* JADX INFO: renamed from: e */
        public static final a f37106e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(ValueParameterDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return "...";
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: l8.g$b */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class b<T> extends ObservableProperty<T> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ DescriptorRendererOptionsImpl f37107b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, DescriptorRendererOptionsImpl descriptorRendererOptionsImpl) {
            super(obj);
            this.f37107b = descriptorRendererOptionsImpl;
        }

        @Override // p521w7.ObservableProperty
        /* JADX INFO: renamed from: d */
        public boolean mo34645d(KProperty4<?> property, T t10, T t11) {
            Intrinsics3.m34267g(property, "property");
            if (this.f37107b.m34631l0()) {
                throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: l8.g$c */
    /* JADX INFO: compiled from: DescriptorRendererOptionsImpl.kt */
    public static final class c extends Lambda implements Function1<KotlinType2, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final c f37108e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(KotlinType2 it) {
            Intrinsics3.m34267g(it, "it");
            return it;
        }
    }

    public DescriptorRendererOptionsImpl() {
        Boolean bool = Boolean.TRUE;
        this.f37082c = m34633n0(bool);
        this.f37083d = m34633n0(bool);
        this.f37084e = m34633n0(DescriptorRenderer3.ALL_EXCEPT_ANNOTATIONS);
        Boolean bool2 = Boolean.FALSE;
        this.f37085f = m34633n0(bool2);
        this.f37086g = m34633n0(bool2);
        this.f37087h = m34633n0(bool2);
        this.f37088i = m34633n0(bool2);
        this.f37089j = m34633n0(bool2);
        this.f37090k = m34633n0(bool);
        this.f37091l = m34633n0(bool2);
        this.f37092m = m34633n0(bool2);
        this.f37093n = m34633n0(bool2);
        this.f37094o = m34633n0(bool);
        this.f37095p = m34633n0(bool);
        this.f37096q = m34633n0(bool2);
        this.f37097r = m34633n0(bool2);
        this.f37098s = m34633n0(bool2);
        this.f37099t = m34633n0(bool2);
        this.f37100u = m34633n0(bool2);
        this.f37101v = m34633n0(null);
        this.f37102w = m34633n0(bool2);
        this.f37103x = m34633n0(bool2);
        this.f37104y = m34633n0(c.f37108e);
        this.f37105z = m34633n0(a.f37106e);
        this.f37056A = m34633n0(bool);
        this.f37057B = m34633n0(DescriptorRenderer6.RENDER_OPEN);
        this.f37058C = m34633n0(DescriptorRenderer2.l.a.f37042a);
        this.f37059D = m34633n0(DescriptorRenderer9.PLAIN);
        this.f37060E = m34633n0(DescriptorRenderer7.ALL);
        this.f37061F = m34633n0(bool2);
        this.f37062G = m34633n0(bool2);
        this.f37063H = m34633n0(DescriptorRenderer8.DEBUG);
        this.f37064I = m34633n0(bool2);
        this.f37065J = m34633n0(bool2);
        this.f37066K = m34633n0(Sets2.m28321d());
        this.f37067L = m34633n0(DescriptorRenderer5.f37109a.m34647a());
        this.f37068M = m34633n0(null);
        this.f37069N = m34633n0(DescriptorRenderer.NO_ARGUMENTS);
        this.f37070O = m34633n0(bool2);
        this.f37071P = m34633n0(bool);
        this.f37072Q = m34633n0(bool);
        this.f37073R = m34633n0(bool2);
        this.f37074S = m34633n0(bool);
        this.f37075T = m34633n0(bool);
        this.f37076U = m34633n0(bool2);
        this.f37077V = m34633n0(bool2);
        this.f37078W = m34633n0(bool2);
        this.f37079X = m34633n0(bool);
    }

    /* JADX INFO: renamed from: A */
    public boolean m34594A() {
        return ((Boolean) this.f37074S.mo4486a(this, f37055Y[43])).booleanValue();
    }

    /* JADX INFO: renamed from: B */
    public boolean m34595B() {
        return DescriptorRenderer4.a.m34592a(this);
    }

    /* JADX INFO: renamed from: C */
    public boolean m34596C() {
        return DescriptorRenderer4.a.m34593b(this);
    }

    /* JADX INFO: renamed from: D */
    public boolean m34597D() {
        return ((Boolean) this.f37100u.mo4486a(this, f37055Y[19])).booleanValue();
    }

    /* JADX INFO: renamed from: E */
    public boolean m34598E() {
        return ((Boolean) this.f37079X.mo4486a(this, f37055Y[48])).booleanValue();
    }

    /* JADX INFO: renamed from: F */
    public Set<DescriptorRenderer3> m34599F() {
        return (Set) this.f37084e.mo4486a(this, f37055Y[3]);
    }

    /* JADX INFO: renamed from: G */
    public boolean m34600G() {
        return ((Boolean) this.f37093n.mo4486a(this, f37055Y[12])).booleanValue();
    }

    /* JADX INFO: renamed from: H */
    public DescriptorRenderer6 m34601H() {
        return (DescriptorRenderer6) this.f37057B.mo4486a(this, f37055Y[26]);
    }

    /* JADX INFO: renamed from: I */
    public DescriptorRenderer7 m34602I() {
        return (DescriptorRenderer7) this.f37060E.mo4486a(this, f37055Y[29]);
    }

    /* JADX INFO: renamed from: J */
    public boolean m34603J() {
        return ((Boolean) this.f37075T.mo4486a(this, f37055Y[44])).booleanValue();
    }

    /* JADX INFO: renamed from: K */
    public boolean m34604K() {
        return ((Boolean) this.f37077V.mo4486a(this, f37055Y[46])).booleanValue();
    }

    /* JADX INFO: renamed from: L */
    public DescriptorRenderer8 m34605L() {
        return (DescriptorRenderer8) this.f37063H.mo4486a(this, f37055Y[32]);
    }

    /* JADX INFO: renamed from: M */
    public Function1<AbstractC9874g<?>, String> m34606M() {
        return (Function1) this.f37101v.mo4486a(this, f37055Y[20]);
    }

    /* JADX INFO: renamed from: N */
    public boolean m34607N() {
        return ((Boolean) this.f37061F.mo4486a(this, f37055Y[30])).booleanValue();
    }

    /* JADX INFO: renamed from: O */
    public boolean m34608O() {
        return ((Boolean) this.f37062G.mo4486a(this, f37055Y[31])).booleanValue();
    }

    /* JADX INFO: renamed from: P */
    public boolean m34609P() {
        return ((Boolean) this.f37096q.mo4486a(this, f37055Y[15])).booleanValue();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m34610Q() {
        return ((Boolean) this.f37071P.mo4486a(this, f37055Y[40])).booleanValue();
    }

    /* JADX INFO: renamed from: R */
    public boolean m34611R() {
        return ((Boolean) this.f37064I.mo4486a(this, f37055Y[33])).booleanValue();
    }

    /* JADX INFO: renamed from: S */
    public boolean m34612S() {
        return ((Boolean) this.f37095p.mo4486a(this, f37055Y[14])).booleanValue();
    }

    /* JADX INFO: renamed from: T */
    public boolean m34613T() {
        return ((Boolean) this.f37094o.mo4486a(this, f37055Y[13])).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    public boolean m34614U() {
        return ((Boolean) this.f37097r.mo4486a(this, f37055Y[16])).booleanValue();
    }

    /* JADX INFO: renamed from: V */
    public boolean m34615V() {
        return ((Boolean) this.f37073R.mo4486a(this, f37055Y[42])).booleanValue();
    }

    /* JADX INFO: renamed from: W */
    public boolean m34616W() {
        return ((Boolean) this.f37072Q.mo4486a(this, f37055Y[41])).booleanValue();
    }

    /* JADX INFO: renamed from: X */
    public boolean m34617X() {
        return ((Boolean) this.f37056A.mo4486a(this, f37055Y[25])).booleanValue();
    }

    /* JADX INFO: renamed from: Y */
    public boolean m34618Y() {
        return ((Boolean) this.f37086g.mo4486a(this, f37055Y[5])).booleanValue();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m34619Z() {
        return ((Boolean) this.f37085f.mo4486a(this, f37055Y[4])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: a */
    public void mo34504a(DescriptorRenderer7 descriptorRenderer7) {
        Intrinsics3.m34267g(descriptorRenderer7, "<set-?>");
        this.f37060E.mo31252b(this, f37055Y[29], descriptorRenderer7);
    }

    /* JADX INFO: renamed from: a0 */
    public DescriptorRenderer9 m34620a0() {
        return (DescriptorRenderer9) this.f37059D.mo4486a(this, f37055Y[28]);
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: b */
    public void mo34507b(Set<FqName> set) {
        Intrinsics3.m34267g(set, "<set-?>");
        this.f37067L.mo31252b(this, f37055Y[36], set);
    }

    /* JADX INFO: renamed from: b0 */
    public Function1<KotlinType2, KotlinType2> m34621b0() {
        return (Function1) this.f37104y.mo4486a(this, f37055Y[23]);
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: c */
    public void mo34510c(boolean z9) {
        this.f37085f.mo31252b(this, f37055Y[4], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m34622c0() {
        return ((Boolean) this.f37099t.mo4486a(this, f37055Y[18])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: d */
    public void mo34513d(Set<? extends DescriptorRenderer3> set) {
        Intrinsics3.m34267g(set, "<set-?>");
        this.f37084e.mo31252b(this, f37055Y[3], set);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m34623d0() {
        return ((Boolean) this.f37090k.mo4486a(this, f37055Y[9])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: e */
    public void mo34516e(boolean z9) {
        this.f37082c.mo31252b(this, f37055Y[1], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: e0 */
    public DescriptorRenderer2.l m34624e0() {
        return (DescriptorRenderer2.l) this.f37058C.mo4486a(this, f37055Y[27]);
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: f */
    public boolean mo34519f() {
        return ((Boolean) this.f37092m.mo4486a(this, f37055Y[11])).booleanValue();
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m34625f0() {
        return ((Boolean) this.f37089j.mo4486a(this, f37055Y[8])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: g */
    public void mo34522g(boolean z9) {
        this.f37103x.mo31252b(this, f37055Y[22], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m34626g0() {
        return ((Boolean) this.f37082c.mo4486a(this, f37055Y[1])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: h */
    public void mo34525h(boolean z9) {
        this.f37087h.mo31252b(this, f37055Y[6], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m34627h0() {
        return ((Boolean) this.f37083d.mo4486a(this, f37055Y[2])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: i */
    public void mo34528i(boolean z9) {
        this.f37062G.mo31252b(this, f37055Y[31], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m34628i0() {
        return ((Boolean) this.f37091l.mo4486a(this, f37055Y[10])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: j */
    public void mo34531j(boolean z9) {
        this.f37061F.mo31252b(this, f37055Y[30], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m34629j0() {
        return ((Boolean) this.f37103x.mo4486a(this, f37055Y[22])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: k */
    public void mo34534k(DescriptorRenderer9 descriptorRenderer9) {
        Intrinsics3.m34267g(descriptorRenderer9, "<set-?>");
        this.f37059D.mo31252b(this, f37055Y[28], descriptorRenderer9);
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m34630k0() {
        return ((Boolean) this.f37102w.mo4486a(this, f37055Y[21])).booleanValue();
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: l */
    public void mo34537l(ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics3.m34267g(classifierNamePolicy, "<set-?>");
        this.f37081b.mo31252b(this, f37055Y[0], classifierNamePolicy);
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m34631l0() {
        return this.f37080a;
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: m */
    public Set<FqName> mo34540m() {
        return (Set) this.f37067L.mo4486a(this, f37055Y[36]);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m34632m0() {
        this.f37080a = true;
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: n */
    public boolean mo34543n() {
        return ((Boolean) this.f37087h.mo4486a(this, f37055Y[6])).booleanValue();
    }

    /* JADX INFO: renamed from: n0 */
    public final <T> Interfaces2<DescriptorRendererOptionsImpl, T> m34633n0(T t10) {
        Delegates delegates = Delegates.f41534a;
        return new b(t10, this);
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: o */
    public DescriptorRenderer mo34546o() {
        return (DescriptorRenderer) this.f37069N.mo4486a(this, f37055Y[38]);
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: p */
    public void mo34549p(boolean z9) {
        this.f37102w.mo31252b(this, f37055Y[21], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: q */
    public final DescriptorRendererOptionsImpl m34634q() {
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
        Field[] declaredFields = DescriptorRendererOptionsImpl.class.getDeclaredFields();
        Intrinsics3.m34266f(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                ObservableProperty observableProperty = obj instanceof ObservableProperty ? (ObservableProperty) obj : null;
                if (observableProperty != null) {
                    String name = field.getName();
                    Intrinsics3.m34266f(name, "getName(...)");
                    StringsJVM.m8988K(name, "is", false, 2, null);
                    KClass kClassM34216b = Reflection.m34216b(DescriptorRendererOptionsImpl.class);
                    String name2 = field.getName();
                    StringBuilder sb = new StringBuilder();
                    sb.append("get");
                    String name3 = field.getName();
                    Intrinsics3.m34266f(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        Intrinsics3.m34266f(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb.append(name3);
                    field.set(descriptorRendererOptionsImpl, descriptorRendererOptionsImpl.m34633n0(observableProperty.mo4486a(this, new PropertyReference1Impl(kClassM34216b, name2, sb.toString()))));
                }
            }
        }
        return descriptorRendererOptionsImpl;
    }

    /* JADX INFO: renamed from: r */
    public boolean m34635r() {
        return ((Boolean) this.f37098s.mo4486a(this, f37055Y[17])).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public boolean m34636s() {
        return ((Boolean) this.f37070O.mo4486a(this, f37055Y[39])).booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public Function1<AnnotationDescriptor, Boolean> m34637t() {
        return (Function1) this.f37068M.mo4486a(this, f37055Y[37]);
    }

    /* JADX INFO: renamed from: u */
    public boolean m34638u() {
        return ((Boolean) this.f37078W.mo4486a(this, f37055Y[47])).booleanValue();
    }

    /* JADX INFO: renamed from: v */
    public boolean m34639v() {
        return ((Boolean) this.f37088i.mo4486a(this, f37055Y[7])).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public ClassifierNamePolicy m34640w() {
        return (ClassifierNamePolicy) this.f37081b.mo4486a(this, f37055Y[0]);
    }

    /* JADX INFO: renamed from: x */
    public Function1<ValueParameterDescriptor, String> m34641x() {
        return (Function1) this.f37105z.mo4486a(this, f37055Y[24]);
    }

    /* JADX INFO: renamed from: y */
    public boolean m34642y() {
        return ((Boolean) this.f37065J.mo4486a(this, f37055Y[34])).booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public Set<FqName> m34643z() {
        return (Set) this.f37066K.mo4486a(this, f37055Y[35]);
    }
}
