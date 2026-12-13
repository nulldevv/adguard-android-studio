package p447t7;

import java.lang.reflect.Field;
import java.util.Set;
import p043E6.Delegates;
import p043E6.Interfaces2;
import p043E6.ObservableProperty;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p160R6.ValueParameterDescriptor;
import p169S6.AnnotationDescriptor;
import p197V7.StringsJVM;
import p386n6.Sets2;
import p417q7.FqName;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.MutablePropertyReference1Impl;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: t7.g, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRendererOptionsImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorRendererOptionsImpl implements DescriptorRenderer4 {

    /* JADX INFO: renamed from: Y */
    public static final /* synthetic */ KProperty4<Object>[] f20849Y = {Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "withDefinedIn", "getWithDefinedIn()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "modifiers", "getModifiers()Ljava/util/Set;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "startFromName", "getStartFromName()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "debugMode", "getDebugMode()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "verbose", "getVerbose()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "unitReturnType", "getUnitReturnType()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "withoutReturnType", "getWithoutReturnType()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "enhancedTypes", "getEnhancedTypes()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "normalizedVisibilities", "getNormalizedVisibilities()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderDefaultVisibility", "getRenderDefaultVisibility()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderDefaultModality", "getRenderDefaultModality()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderConstructorDelegation", "getRenderConstructorDelegation()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "includePropertyConstant", "getIncludePropertyConstant()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "withoutTypeParameters", "getWithoutTypeParameters()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "withoutSuperTypes", "getWithoutSuperTypes()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "receiverAfterName", "getReceiverAfterName()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderCompanionObjectName", "getRenderCompanionObjectName()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderConstructorKeyword", "getRenderConstructorKeyword()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderTypeExpansions", "getRenderTypeExpansions()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "renderFunctionContracts", "getRenderFunctionContracts()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z")), Reflection.m19813f(new MutablePropertyReference1Impl(Reflection.m19809b(DescriptorRendererOptionsImpl.class), "informativeErrorType", "getInformativeErrorType()Z"))};

    /* JADX INFO: renamed from: A */
    public final Interfaces2 f20850A;

    /* JADX INFO: renamed from: B */
    public final Interfaces2 f20851B;

    /* JADX INFO: renamed from: C */
    public final Interfaces2 f20852C;

    /* JADX INFO: renamed from: D */
    public final Interfaces2 f20853D;

    /* JADX INFO: renamed from: E */
    public final Interfaces2 f20854E;

    /* JADX INFO: renamed from: F */
    public final Interfaces2 f20855F;

    /* JADX INFO: renamed from: G */
    public final Interfaces2 f20856G;

    /* JADX INFO: renamed from: H */
    public final Interfaces2 f20857H;

    /* JADX INFO: renamed from: I */
    public final Interfaces2 f20858I;

    /* JADX INFO: renamed from: J */
    public final Interfaces2 f20859J;

    /* JADX INFO: renamed from: K */
    public final Interfaces2 f20860K;

    /* JADX INFO: renamed from: L */
    public final Interfaces2 f20861L;

    /* JADX INFO: renamed from: M */
    public final Interfaces2 f20862M;

    /* JADX INFO: renamed from: N */
    public final Interfaces2 f20863N;

    /* JADX INFO: renamed from: O */
    public final Interfaces2 f20864O;

    /* JADX INFO: renamed from: P */
    public final Interfaces2 f20865P;

    /* JADX INFO: renamed from: Q */
    public final Interfaces2 f20866Q;

    /* JADX INFO: renamed from: R */
    public final Interfaces2 f20867R;

    /* JADX INFO: renamed from: S */
    public final Interfaces2 f20868S;

    /* JADX INFO: renamed from: T */
    public final Interfaces2 f20869T;

    /* JADX INFO: renamed from: U */
    public final Interfaces2 f20870U;

    /* JADX INFO: renamed from: V */
    public final Interfaces2 f20871V;

    /* JADX INFO: renamed from: W */
    public final Interfaces2 f20872W;

    /* JADX INFO: renamed from: X */
    public final Interfaces2 f20873X;

    /* JADX INFO: renamed from: a */
    public boolean f20874a;

    /* JADX INFO: renamed from: b */
    public final Interfaces2 f20875b = m25032n0(ClassifierNamePolicy.c.f20813a);

    /* JADX INFO: renamed from: c */
    public final Interfaces2 f20876c;

    /* JADX INFO: renamed from: d */
    public final Interfaces2 f20877d;

    /* JADX INFO: renamed from: e */
    public final Interfaces2 f20878e;

    /* JADX INFO: renamed from: f */
    public final Interfaces2 f20879f;

    /* JADX INFO: renamed from: g */
    public final Interfaces2 f20880g;

    /* JADX INFO: renamed from: h */
    public final Interfaces2 f20881h;

    /* JADX INFO: renamed from: i */
    public final Interfaces2 f20882i;

    /* JADX INFO: renamed from: j */
    public final Interfaces2 f20883j;

    /* JADX INFO: renamed from: k */
    public final Interfaces2 f20884k;

    /* JADX INFO: renamed from: l */
    public final Interfaces2 f20885l;

    /* JADX INFO: renamed from: m */
    public final Interfaces2 f20886m;

    /* JADX INFO: renamed from: n */
    public final Interfaces2 f20887n;

    /* JADX INFO: renamed from: o */
    public final Interfaces2 f20888o;

    /* JADX INFO: renamed from: p */
    public final Interfaces2 f20889p;

    /* JADX INFO: renamed from: q */
    public final Interfaces2 f20890q;

    /* JADX INFO: renamed from: r */
    public final Interfaces2 f20891r;

    /* JADX INFO: renamed from: s */
    public final Interfaces2 f20892s;

    /* JADX INFO: renamed from: t */
    public final Interfaces2 f20893t;

    /* JADX INFO: renamed from: u */
    public final Interfaces2 f20894u;

    /* JADX INFO: renamed from: v */
    public final Interfaces2 f20895v;

    /* JADX INFO: renamed from: w */
    public final Interfaces2 f20896w;

    /* JADX INFO: renamed from: x */
    public final Interfaces2 f20897x;

    /* JADX INFO: renamed from: y */
    public final Interfaces2 f20898y;

    /* JADX INFO: renamed from: z */
    public final Interfaces2 f20899z;

    /* JADX INFO: renamed from: t7.g$a */
    /* JADX INFO: compiled from: DescriptorRendererOptionsImpl.kt */
    public static final class a extends Lambda implements Function1<ValueParameterDescriptor, String> {

        /* JADX INFO: renamed from: e */
        public static final a f20900e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(ValueParameterDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return "...";
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: t7.g$b */
    /* JADX INFO: compiled from: Delegates.kt */
    public static final class b<T> extends ObservableProperty<T> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ DescriptorRendererOptionsImpl f20901b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, DescriptorRendererOptionsImpl descriptorRendererOptionsImpl) {
            super(obj);
            this.f20901b = descriptorRendererOptionsImpl;
        }

        @Override // p043E6.ObservableProperty
        /* JADX INFO: renamed from: d */
        public boolean mo1192d(KProperty4<?> property, T t9, T t10) {
            Intrinsics.m19859f(property, "property");
            if (this.f20901b.m25030l0()) {
                throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: t7.g$c */
    /* JADX INFO: compiled from: DescriptorRendererOptionsImpl.kt */
    public static final class c extends Lambda implements Function1<KotlinType2, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final c f20902e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(KotlinType2 it) {
            Intrinsics.m19859f(it, "it");
            return it;
        }
    }

    public DescriptorRendererOptionsImpl() {
        Boolean bool = Boolean.TRUE;
        this.f20876c = m25032n0(bool);
        this.f20877d = m25032n0(bool);
        this.f20878e = m25032n0(DescriptorRenderer3.ALL_EXCEPT_ANNOTATIONS);
        Boolean bool2 = Boolean.FALSE;
        this.f20879f = m25032n0(bool2);
        this.f20880g = m25032n0(bool2);
        this.f20881h = m25032n0(bool2);
        this.f20882i = m25032n0(bool2);
        this.f20883j = m25032n0(bool2);
        this.f20884k = m25032n0(bool);
        this.f20885l = m25032n0(bool2);
        this.f20886m = m25032n0(bool2);
        this.f20887n = m25032n0(bool2);
        this.f20888o = m25032n0(bool);
        this.f20889p = m25032n0(bool);
        this.f20890q = m25032n0(bool2);
        this.f20891r = m25032n0(bool2);
        this.f20892s = m25032n0(bool2);
        this.f20893t = m25032n0(bool2);
        this.f20894u = m25032n0(bool2);
        this.f20895v = m25032n0(null);
        this.f20896w = m25032n0(bool2);
        this.f20897x = m25032n0(bool2);
        this.f20898y = m25032n0(c.f20902e);
        this.f20899z = m25032n0(a.f20900e);
        this.f20850A = m25032n0(bool);
        this.f20851B = m25032n0(DescriptorRenderer6.RENDER_OPEN);
        this.f20852C = m25032n0(DescriptorRenderer2.l.a.f20836a);
        this.f20853D = m25032n0(DescriptorRenderer9.PLAIN);
        this.f20854E = m25032n0(DescriptorRenderer7.ALL);
        this.f20855F = m25032n0(bool2);
        this.f20856G = m25032n0(bool2);
        this.f20857H = m25032n0(DescriptorRenderer8.DEBUG);
        this.f20858I = m25032n0(bool2);
        this.f20859J = m25032n0(bool2);
        this.f20860K = m25032n0(Sets2.m22029d());
        this.f20861L = m25032n0(DescriptorRenderer5.f20903a.m25045a());
        this.f20862M = m25032n0(null);
        this.f20863N = m25032n0(DescriptorRenderer.NO_ARGUMENTS);
        this.f20864O = m25032n0(bool2);
        this.f20865P = m25032n0(bool);
        this.f20866Q = m25032n0(bool);
        this.f20867R = m25032n0(bool2);
        this.f20868S = m25032n0(bool);
        this.f20869T = m25032n0(bool);
        this.f20870U = m25032n0(bool2);
        this.f20871V = m25032n0(bool2);
        this.f20872W = m25032n0(bool2);
        this.f20873X = m25032n0(bool);
    }

    /* JADX INFO: renamed from: A */
    public boolean m24993A() {
        return ((Boolean) this.f20868S.mo1189a(this, f20849Y[43])).booleanValue();
    }

    /* JADX INFO: renamed from: B */
    public boolean m24994B() {
        return DescriptorRenderer4.a.m24991a(this);
    }

    /* JADX INFO: renamed from: C */
    public boolean m24995C() {
        return DescriptorRenderer4.a.m24992b(this);
    }

    /* JADX INFO: renamed from: D */
    public boolean m24996D() {
        return ((Boolean) this.f20894u.mo1189a(this, f20849Y[19])).booleanValue();
    }

    /* JADX INFO: renamed from: E */
    public boolean m24997E() {
        return ((Boolean) this.f20873X.mo1189a(this, f20849Y[48])).booleanValue();
    }

    /* JADX INFO: renamed from: F */
    public Set<DescriptorRenderer3> m24998F() {
        return (Set) this.f20878e.mo1189a(this, f20849Y[3]);
    }

    /* JADX INFO: renamed from: G */
    public boolean m24999G() {
        return ((Boolean) this.f20887n.mo1189a(this, f20849Y[12])).booleanValue();
    }

    /* JADX INFO: renamed from: H */
    public DescriptorRenderer6 m25000H() {
        return (DescriptorRenderer6) this.f20851B.mo1189a(this, f20849Y[26]);
    }

    /* JADX INFO: renamed from: I */
    public DescriptorRenderer7 m25001I() {
        return (DescriptorRenderer7) this.f20854E.mo1189a(this, f20849Y[29]);
    }

    /* JADX INFO: renamed from: J */
    public boolean m25002J() {
        return ((Boolean) this.f20869T.mo1189a(this, f20849Y[44])).booleanValue();
    }

    /* JADX INFO: renamed from: K */
    public boolean m25003K() {
        return ((Boolean) this.f20871V.mo1189a(this, f20849Y[46])).booleanValue();
    }

    /* JADX INFO: renamed from: L */
    public DescriptorRenderer8 m25004L() {
        return (DescriptorRenderer8) this.f20857H.mo1189a(this, f20849Y[32]);
    }

    /* JADX INFO: renamed from: M */
    public Function1<AbstractC7384g<?>, String> m25005M() {
        return (Function1) this.f20895v.mo1189a(this, f20849Y[20]);
    }

    /* JADX INFO: renamed from: N */
    public boolean m25006N() {
        return ((Boolean) this.f20855F.mo1189a(this, f20849Y[30])).booleanValue();
    }

    /* JADX INFO: renamed from: O */
    public boolean m25007O() {
        return ((Boolean) this.f20856G.mo1189a(this, f20849Y[31])).booleanValue();
    }

    /* JADX INFO: renamed from: P */
    public boolean m25008P() {
        return ((Boolean) this.f20890q.mo1189a(this, f20849Y[15])).booleanValue();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m25009Q() {
        return ((Boolean) this.f20865P.mo1189a(this, f20849Y[40])).booleanValue();
    }

    /* JADX INFO: renamed from: R */
    public boolean m25010R() {
        return ((Boolean) this.f20858I.mo1189a(this, f20849Y[33])).booleanValue();
    }

    /* JADX INFO: renamed from: S */
    public boolean m25011S() {
        return ((Boolean) this.f20889p.mo1189a(this, f20849Y[14])).booleanValue();
    }

    /* JADX INFO: renamed from: T */
    public boolean m25012T() {
        return ((Boolean) this.f20888o.mo1189a(this, f20849Y[13])).booleanValue();
    }

    /* JADX INFO: renamed from: U */
    public boolean m25013U() {
        return ((Boolean) this.f20891r.mo1189a(this, f20849Y[16])).booleanValue();
    }

    /* JADX INFO: renamed from: V */
    public boolean m25014V() {
        return ((Boolean) this.f20867R.mo1189a(this, f20849Y[42])).booleanValue();
    }

    /* JADX INFO: renamed from: W */
    public boolean m25015W() {
        return ((Boolean) this.f20866Q.mo1189a(this, f20849Y[41])).booleanValue();
    }

    /* JADX INFO: renamed from: X */
    public boolean m25016X() {
        return ((Boolean) this.f20850A.mo1189a(this, f20849Y[25])).booleanValue();
    }

    /* JADX INFO: renamed from: Y */
    public boolean m25017Y() {
        return ((Boolean) this.f20880g.mo1189a(this, f20849Y[5])).booleanValue();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m25018Z() {
        return ((Boolean) this.f20879f.mo1189a(this, f20849Y[4])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: a */
    public void mo24903a(Set<FqName> set) {
        Intrinsics.m19859f(set, "<set-?>");
        this.f20861L.mo1190b(this, f20849Y[36], set);
    }

    /* JADX INFO: renamed from: a0 */
    public DescriptorRenderer9 m25019a0() {
        return (DescriptorRenderer9) this.f20853D.mo1189a(this, f20849Y[28]);
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: b */
    public void mo24906b(boolean z9) {
        this.f20879f.mo1190b(this, f20849Y[4], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: b0 */
    public Function1<KotlinType2, KotlinType2> m25020b0() {
        return (Function1) this.f20898y.mo1189a(this, f20849Y[23]);
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: c */
    public void mo24909c(Set<? extends DescriptorRenderer3> set) {
        Intrinsics.m19859f(set, "<set-?>");
        this.f20878e.mo1190b(this, f20849Y[3], set);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m25021c0() {
        return ((Boolean) this.f20893t.mo1189a(this, f20849Y[18])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: d */
    public void mo24912d(DescriptorRenderer7 descriptorRenderer7) {
        Intrinsics.m19859f(descriptorRenderer7, "<set-?>");
        this.f20854E.mo1190b(this, f20849Y[29], descriptorRenderer7);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m25022d0() {
        return ((Boolean) this.f20884k.mo1189a(this, f20849Y[9])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: e */
    public void mo24915e(boolean z9) {
        this.f20876c.mo1190b(this, f20849Y[1], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: e0 */
    public DescriptorRenderer2.l m25023e0() {
        return (DescriptorRenderer2.l) this.f20852C.mo1189a(this, f20849Y[27]);
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: f */
    public boolean mo24918f() {
        return ((Boolean) this.f20886m.mo1189a(this, f20849Y[11])).booleanValue();
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m25024f0() {
        return ((Boolean) this.f20883j.mo1189a(this, f20849Y[8])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: g */
    public void mo24921g(boolean z9) {
        this.f20897x.mo1190b(this, f20849Y[22], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m25025g0() {
        return ((Boolean) this.f20876c.mo1189a(this, f20849Y[1])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: h */
    public void mo24924h(boolean z9) {
        this.f20881h.mo1190b(this, f20849Y[6], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m25026h0() {
        return ((Boolean) this.f20877d.mo1189a(this, f20849Y[2])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: i */
    public void mo24927i(boolean z9) {
        this.f20856G.mo1190b(this, f20849Y[31], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m25027i0() {
        return ((Boolean) this.f20885l.mo1189a(this, f20849Y[10])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: j */
    public void mo24930j(boolean z9) {
        this.f20855F.mo1190b(this, f20849Y[30], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m25028j0() {
        return ((Boolean) this.f20897x.mo1189a(this, f20849Y[22])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: k */
    public void mo24933k(DescriptorRenderer9 descriptorRenderer9) {
        Intrinsics.m19859f(descriptorRenderer9, "<set-?>");
        this.f20853D.mo1190b(this, f20849Y[28], descriptorRenderer9);
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m25029k0() {
        return ((Boolean) this.f20896w.mo1189a(this, f20849Y[21])).booleanValue();
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: l */
    public void mo24936l(ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.m19859f(classifierNamePolicy, "<set-?>");
        this.f20875b.mo1190b(this, f20849Y[0], classifierNamePolicy);
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m25030l0() {
        return this.f20874a;
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: m */
    public Set<FqName> mo24939m() {
        return (Set) this.f20861L.mo1189a(this, f20849Y[36]);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m25031m0() {
        this.f20874a = true;
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: n */
    public boolean mo24942n() {
        return ((Boolean) this.f20881h.mo1189a(this, f20849Y[6])).booleanValue();
    }

    /* JADX INFO: renamed from: n0 */
    public final <T> Interfaces2<DescriptorRendererOptionsImpl, T> m25032n0(T t9) {
        Delegates delegates = Delegates.f992a;
        return new b(t9, this);
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: o */
    public DescriptorRenderer mo24945o() {
        return (DescriptorRenderer) this.f20863N.mo1189a(this, f20849Y[38]);
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: p */
    public void mo24948p(boolean z9) {
        this.f20896w.mo1190b(this, f20849Y[21], Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: q */
    public final DescriptorRendererOptionsImpl m25033q() {
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
        Field[] declaredFields = DescriptorRendererOptionsImpl.class.getDeclaredFields();
        Intrinsics.m19858e(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj = field.get(this);
                ObservableProperty observableProperty = obj instanceof ObservableProperty ? (ObservableProperty) obj : null;
                if (observableProperty != null) {
                    String name = field.getName();
                    Intrinsics.m19858e(name, "getName(...)");
                    StringsJVM.m7134K(name, "is", false, 2, null);
                    KClass kClassM19809b = Reflection.m19809b(DescriptorRendererOptionsImpl.class);
                    String name2 = field.getName();
                    StringBuilder sb = new StringBuilder();
                    sb.append("get");
                    String name3 = field.getName();
                    Intrinsics.m19858e(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        Intrinsics.m19858e(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb.append(name3);
                    field.set(descriptorRendererOptionsImpl, descriptorRendererOptionsImpl.m25032n0(observableProperty.mo1189a(this, new PropertyReference1Impl(kClassM19809b, name2, sb.toString()))));
                }
            }
        }
        return descriptorRendererOptionsImpl;
    }

    /* JADX INFO: renamed from: r */
    public boolean m25034r() {
        return ((Boolean) this.f20892s.mo1189a(this, f20849Y[17])).booleanValue();
    }

    /* JADX INFO: renamed from: s */
    public boolean m25035s() {
        return ((Boolean) this.f20864O.mo1189a(this, f20849Y[39])).booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public Function1<AnnotationDescriptor, Boolean> m25036t() {
        return (Function1) this.f20862M.mo1189a(this, f20849Y[37]);
    }

    /* JADX INFO: renamed from: u */
    public boolean m25037u() {
        return ((Boolean) this.f20872W.mo1189a(this, f20849Y[47])).booleanValue();
    }

    /* JADX INFO: renamed from: v */
    public boolean m25038v() {
        return ((Boolean) this.f20882i.mo1189a(this, f20849Y[7])).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public ClassifierNamePolicy m25039w() {
        return (ClassifierNamePolicy) this.f20875b.mo1189a(this, f20849Y[0]);
    }

    /* JADX INFO: renamed from: x */
    public Function1<ValueParameterDescriptor, String> m25040x() {
        return (Function1) this.f20899z.mo1189a(this, f20849Y[24]);
    }

    /* JADX INFO: renamed from: y */
    public boolean m25041y() {
        return ((Boolean) this.f20859J.mo1189a(this, f20849Y[34])).booleanValue();
    }

    /* JADX INFO: renamed from: z */
    public Set<FqName> m25042z() {
        return (Set) this.f20860K.mo1189a(this, f20849Y[35]);
    }
}
