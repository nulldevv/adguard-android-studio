package p447t7;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p080I7.IntersectionTypeConstructor;
import p080I7.KotlinType;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinType6;
import p080I7.SpecialTypes2;
import p080I7.SpecialTypes3;
import p080I7.SpecialTypes4;
import p080I7.StubTypes;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeUtils;
import p080I7.Variance;
import p098K7.ErrorType;
import p098K7.ErrorTypeConstructor;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p133O6.StandardNames;
import p133O6.functionTypes;
import p152Q7.capitalizeDecapitalize;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DeclarationDescriptorWithSource;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FieldDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.MemberDescriptor;
import p160R6.Modality;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageViewDescriptor;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.PropertySetterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.VariableDescriptor;
import p160R6.typeParameterUtils;
import p160R6.typeParameterUtils3;
import p169S6.AnnotationDescriptor;
import p169S6.AnnotationUseSiteTarget;
import p169S6.Annotations2;
import p197V7.CharJVM;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p197V7._Strings;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6._Collections;
import p386n6._Sets;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p417q7.SpecialNames;
import p457u7.DescriptorUtils;
import p477w7.AbstractC7384g;
import p477w7.C7378a;
import p477w7.C7379b;
import p477w7.C7394q;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t7.d, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRendererImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorRendererImpl extends DescriptorRenderer2 implements DescriptorRenderer4 {

    /* JADX INFO: renamed from: l */
    public final DescriptorRendererOptionsImpl f20837l;

    /* JADX INFO: renamed from: m */
    public final Lazy5 f20838m;

    /* JADX INFO: renamed from: t7.d$a */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public final class a implements DeclarationDescriptorVisitor<Unit, StringBuilder> {

        /* JADX INFO: renamed from: t7.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
        public /* synthetic */ class C7903a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f20840a;

            static {
                int[] iArr = new int[DescriptorRenderer8.values().length];
                try {
                    iArr[DescriptorRenderer8.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DescriptorRenderer8.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DescriptorRenderer8.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f20840a = iArr;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: A */
        public void m24971A(ValueParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24881R1(descriptor, true, builder, true);
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Unit mo3795a(FunctionDescriptor functionDescriptor, StringBuilder sb) throws IOException {
            m24974p(functionDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ Unit mo5822b(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder sb) {
            m24976r(packageFragmentDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Unit mo5823c(PackageViewDescriptor packageViewDescriptor, StringBuilder sb) {
            m24977s(packageViewDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ Unit mo5824d(TypeParameterDescriptor typeParameterDescriptor, StringBuilder sb) {
            m24984z(typeParameterDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Unit mo5825e(PropertyGetterDescriptor propertyGetterDescriptor, StringBuilder sb) throws IOException {
            m24980v(propertyGetterDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ Unit mo3796f(PropertyDescriptor2 propertyDescriptor2, StringBuilder sb) throws IOException {
            m24979u(propertyDescriptor2, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ Unit mo5826g(ReceiverParameterDescriptor receiverParameterDescriptor, StringBuilder sb) {
            m24982x(receiverParameterDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ Unit mo5827h(TypeAliasDescriptor typeAliasDescriptor, StringBuilder sb) {
            m24983y(typeAliasDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ Unit mo3919i(ConstructorDescriptor constructorDescriptor, StringBuilder sb) throws IOException {
            m24973o(constructorDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: j */
        public /* bridge */ /* synthetic */ Unit mo5828j(ClassDescriptor classDescriptor, StringBuilder sb) throws IOException {
            m24972n(classDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Unit mo5829k(ValueParameterDescriptor valueParameterDescriptor, StringBuilder sb) {
            m24971A(valueParameterDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ Unit mo5830l(ModuleDescriptor moduleDescriptor, StringBuilder sb) {
            m24975q(moduleDescriptor, sb);
            return Unit.f18551a;
        }

        @Override // p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ Unit mo5831m(PropertySetterDescriptor propertySetterDescriptor, StringBuilder sb) throws IOException {
            m24981w(propertySetterDescriptor, sb);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: n */
        public void m24972n(ClassDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24894W0(descriptor, builder);
        }

        /* JADX INFO: renamed from: o */
        public void m24973o(ConstructorDescriptor constructorDescriptor, StringBuilder builder) throws IOException {
            Intrinsics.m19859f(constructorDescriptor, "constructorDescriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24908b1(constructorDescriptor, builder);
        }

        /* JADX INFO: renamed from: p */
        public void m24974p(FunctionDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24926h1(descriptor, builder);
        }

        /* JADX INFO: renamed from: q */
        public void m24975q(ModuleDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24954r1(descriptor, builder, true);
        }

        /* JADX INFO: renamed from: r */
        public void m24976r(PackageFragmentDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24962v1(descriptor, builder);
        }

        /* JADX INFO: renamed from: s */
        public void m24977s(PackageViewDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24966x1(descriptor, builder);
        }

        /* JADX INFO: renamed from: t */
        public final void m24978t(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb, String str) throws IOException {
            int i9 = C7903a.f20840a[DescriptorRendererImpl.this.m24934k0().ordinal()];
            if (i9 != 1) {
                if (i9 != 2) {
                    return;
                }
                m24974p(propertyAccessorDescriptor, sb);
                return;
            }
            DescriptorRendererImpl.this.m24878Q0(propertyAccessorDescriptor, sb);
            sb.append(str + " for ");
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            PropertyDescriptor2 propertyDescriptor2Mo5781z0 = propertyAccessorDescriptor.mo5781z0();
            Intrinsics.m19858e(propertyDescriptor2Mo5781z0, "getCorrespondingProperty(...)");
            descriptorRendererImpl.m24970z1(propertyDescriptor2Mo5781z0, sb);
        }

        /* JADX INFO: renamed from: u */
        public void m24979u(PropertyDescriptor2 descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24970z1(descriptor, builder);
        }

        /* JADX INFO: renamed from: v */
        public void m24980v(PropertyGetterDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            m24978t(descriptor, builder, "getter");
        }

        /* JADX INFO: renamed from: w */
        public void m24981w(PropertySetterDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            m24978t(descriptor, builder, "setter");
        }

        /* JADX INFO: renamed from: x */
        public void m24982x(ReceiverParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            builder.append(descriptor.getName());
        }

        /* JADX INFO: renamed from: y */
        public void m24983y(TypeAliasDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24855H1(descriptor, builder);
        }

        /* JADX INFO: renamed from: z */
        public void m24984z(TypeParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(builder, "builder");
            DescriptorRendererImpl.this.m24867M1(descriptor, builder, true);
        }
    }

    /* JADX INFO: renamed from: t7.d$b */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20841a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f20842b;

        static {
            int[] iArr = new int[DescriptorRenderer9.values().length];
            try {
                iArr[DescriptorRenderer9.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DescriptorRenderer9.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20841a = iArr;
            int[] iArr2 = new int[DescriptorRenderer7.values().length];
            try {
                iArr2[DescriptorRenderer7.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DescriptorRenderer7.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DescriptorRenderer7.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f20842b = iArr2;
        }
    }

    /* JADX INFO: renamed from: t7.d$c */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class c extends Lambda implements Function1<TypeProjection, CharSequence> {
        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(TypeProjection it) {
            Intrinsics.m19859f(it, "it");
            if (it.mo2575b()) {
                return "*";
            }
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            KotlinType2 type = it.getType();
            Intrinsics.m19858e(type, "getType(...)");
            String strMo24807w = descriptorRendererImpl.mo24807w(type);
            if (it.mo2574a() == Variance.INVARIANT) {
                return strMo24807w;
            }
            return it.mo2574a() + ' ' + strMo24807w;
        }
    }

    /* JADX INFO: renamed from: t7.d$d */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class d extends Lambda implements InterfaceC0107a<DescriptorRendererImpl> {

        /* JADX INFO: renamed from: t7.d$d$a */
        /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
        public static final class a extends Lambda implements Function1<DescriptorRenderer4, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20845e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m24987a(DescriptorRenderer4 withOptions) {
                Intrinsics.m19859f(withOptions, "$this$withOptions");
                withOptions.mo24903a(_Sets.m22037l(withOptions.mo24939m(), Collections5.m22328p(StandardNames.a.f4092C, StandardNames.a.f4094D)));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
                m24987a(descriptorRenderer4);
                return Unit.f18551a;
            }
        }

        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DescriptorRendererImpl invoke() {
            DescriptorRenderer2 descriptorRenderer2M24809y = DescriptorRendererImpl.this.m24809y(a.f20845e);
            Intrinsics.m19857d(descriptorRenderer2M24809y, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
            return (DescriptorRendererImpl) descriptorRenderer2M24809y;
        }
    }

    /* JADX INFO: renamed from: t7.d$e */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class e extends Lambda implements Function1<ValueParameterDescriptor, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final e f20846e = new e();

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ValueParameterDescriptor valueParameterDescriptor) {
            return "";
        }
    }

    /* JADX INFO: renamed from: t7.d$f */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class f extends Lambda implements Function1<KotlinType2, CharSequence> {
        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(KotlinType2 kotlinType2) {
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            Intrinsics.m19856c(kotlinType2);
            return descriptorRendererImpl.mo24807w(kotlinType2);
        }
    }

    /* JADX INFO: renamed from: t7.d$g */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class g extends Lambda implements Function1<KotlinType2, Object> {

        /* JADX INFO: renamed from: e */
        public static final g f20848e = new g();

        public g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(KotlinType2 it) {
            Intrinsics.m19859f(it, "it");
            return it instanceof StubTypes ? ((StubTypes) it).m2641S0() : it;
        }
    }

    public DescriptorRendererImpl(DescriptorRendererOptionsImpl options) {
        Intrinsics.m19859f(options, "options");
        this.f20837l = options;
        options.m25030l0();
        this.f20838m = LazyJVM.m21605a(new d());
    }

    /* JADX INFO: renamed from: L1 */
    public static /* synthetic */ void m24836L1(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb, KotlinType2 kotlinType2, TypeConstructor typeConstructor, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            typeConstructor = kotlinType2.mo2485J0();
        }
        descriptorRendererImpl.m24862K1(sb, kotlinType2, typeConstructor);
    }

    /* JADX INFO: renamed from: Q1 */
    public static /* synthetic */ void m24837Q1(DescriptorRendererImpl descriptorRendererImpl, VariableDescriptor variableDescriptor, StringBuilder sb, boolean z9, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            z9 = false;
        }
        descriptorRendererImpl.m24876P1(variableDescriptor, sb, z9);
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ void m24838U0(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb, Annotations2 annotations2, AnnotationUseSiteTarget annotationUseSiteTarget, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        descriptorRendererImpl.m24886T0(sb, annotations2, annotationUseSiteTarget);
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m24840A0() {
        return this.f20837l.m25021c0();
    }

    /* JADX INFO: renamed from: A1 */
    public final void m24841A1(PropertyDescriptor2 propertyDescriptor2, StringBuilder sb) {
        if (m24913d0().contains(DescriptorRenderer3.ANNOTATIONS)) {
            m24838U0(this, sb, propertyDescriptor2, null, 2, null);
            FieldDescriptor fieldDescriptorMo3440l0 = propertyDescriptor2.mo3440l0();
            if (fieldDescriptorMo3440l0 != null) {
                m24886T0(sb, fieldDescriptorMo3440l0, AnnotationUseSiteTarget.FIELD);
            }
            FieldDescriptor fieldDescriptorMo3438i0 = propertyDescriptor2.mo3438i0();
            if (fieldDescriptorMo3438i0 != null) {
                m24886T0(sb, fieldDescriptorMo3438i0, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
            }
            if (m24934k0() == DescriptorRenderer8.NONE) {
                PropertyGetterDescriptor getter = propertyDescriptor2.getGetter();
                if (getter != null) {
                    m24886T0(sb, getter, AnnotationUseSiteTarget.PROPERTY_GETTER);
                }
                PropertySetterDescriptor setter = propertyDescriptor2.getSetter();
                if (setter != null) {
                    m24886T0(sb, setter, AnnotationUseSiteTarget.PROPERTY_SETTER);
                    List<ValueParameterDescriptor> listMo3437i = setter.mo3437i();
                    Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) _Collections.m21887M0(listMo3437i);
                    Intrinsics.m19856c(valueParameterDescriptor);
                    m24886T0(sb, valueParameterDescriptor, AnnotationUseSiteTarget.SETTER_PARAMETER);
                }
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m24842B0() {
        return this.f20837l.m25022d0();
    }

    /* JADX INFO: renamed from: B1 */
    public final void m24843B1(CallableDescriptor callableDescriptor, StringBuilder sb) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = callableDescriptor.mo3436h0();
        if (receiverParameterDescriptorMo3436h0 != null) {
            m24886T0(sb, receiverParameterDescriptorMo3436h0, AnnotationUseSiteTarget.RECEIVER);
            KotlinType2 type = receiverParameterDescriptorMo3436h0.getType();
            Intrinsics.m19858e(type, "getType(...)");
            sb.append(m24920f1(type));
            sb.append(".");
        }
    }

    /* JADX INFO: renamed from: C0 */
    public DescriptorRenderer2.l m24844C0() {
        return this.f20837l.m25023e0();
    }

    /* JADX INFO: renamed from: C1 */
    public final void m24845C1(CallableDescriptor callableDescriptor, StringBuilder sb) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0;
        if (m24937l0() && (receiverParameterDescriptorMo3436h0 = callableDescriptor.mo3436h0()) != null) {
            sb.append(" on ");
            KotlinType2 type = receiverParameterDescriptorMo3436h0.getType();
            Intrinsics.m19858e(type, "getType(...)");
            sb.append(mo24807w(type));
        }
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m24846D0() {
        return this.f20837l.m25024f0();
    }

    /* JADX INFO: renamed from: D1 */
    public final void m24847D1(StringBuilder sb, KotlinType4 kotlinType4) {
        if (Intrinsics.m19854a(kotlinType4, TypeUtils.f2337b) || TypeUtils.m2806k(kotlinType4)) {
            sb.append("???");
            return;
        }
        if (ErrorUtils.m3457o(kotlinType4)) {
            if (!m24840A0()) {
                sb.append("???");
                return;
            }
            TypeConstructor typeConstructorMo2485J0 = kotlinType4.mo2485J0();
            Intrinsics.m19857d(typeConstructorMo2485J0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb.append(m24917e1(((ErrorTypeConstructor) typeConstructorMo2485J0).m3452d(0)));
            return;
        }
        if (KotlinType3.m2544a(kotlinType4)) {
            m24914d1(sb, kotlinType4);
        } else if (m24895W1(kotlinType4)) {
            m24929i1(sb, kotlinType4);
        } else {
            m24914d1(sb, kotlinType4);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m24848E0() {
        return this.f20837l.m25025g0();
    }

    /* JADX INFO: renamed from: E1 */
    public final void m24849E1(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    /* JADX INFO: renamed from: F0 */
    public boolean m24850F0() {
        return this.f20837l.m25026h0();
    }

    /* JADX INFO: renamed from: F1 */
    public final void m24851F1(ClassDescriptor classDescriptor, StringBuilder sb) throws IOException {
        if (m24854H0() || KotlinBuiltIns.m4887n0(classDescriptor.mo1936r())) {
            return;
        }
        Collection<KotlinType2> collectionMo2520o = classDescriptor.mo1811h().mo2520o();
        Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
        if (collectionMo2520o.isEmpty()) {
            return;
        }
        if (collectionMo2520o.size() == 1 && KotlinBuiltIns.m4872b0(collectionMo2520o.iterator().next())) {
            return;
        }
        m24849E1(sb);
        sb.append(": ");
        _Collections.m21929s0(collectionMo2520o, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new f());
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m24852G0() {
        return this.f20837l.m25027i0();
    }

    /* JADX INFO: renamed from: G1 */
    public final void m24853G1(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        m24952q1(sb, functionDescriptor.isSuspend(), "suspend");
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m24854H0() {
        return this.f20837l.m25028j0();
    }

    /* JADX INFO: renamed from: H1 */
    public final void m24855H1(TypeAliasDescriptor typeAliasDescriptor, StringBuilder sb) {
        m24838U0(this, sb, typeAliasDescriptor, null, 2, null);
        DescriptorVisibility2 visibility = typeAliasDescriptor.getVisibility();
        Intrinsics.m19858e(visibility, "getVisibility(...)");
        m24889U1(visibility, sb);
        m24941m1(typeAliasDescriptor, sb);
        sb.append(m24935k1("typealias"));
        sb.append(" ");
        m24954r1(typeAliasDescriptor, sb, true);
        List<TypeParameterDescriptor> listMo1816t = typeAliasDescriptor.mo1816t();
        Intrinsics.m19858e(listMo1816t, "getDeclaredTypeParameters(...)");
        m24873O1(listMo1816t, sb, false);
        m24891V0(typeAliasDescriptor, sb);
        sb.append(" = ");
        sb.append(mo24807w(typeAliasDescriptor.mo1934d0()));
    }

    /* JADX INFO: renamed from: I0 */
    public boolean m24856I0() {
        return this.f20837l.m25029k0();
    }

    /* JADX INFO: renamed from: I1 */
    public String m24857I1(List<? extends TypeProjection> typeArguments) throws IOException {
        Intrinsics.m19859f(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m24869N0());
        m24863L(sb, typeArguments);
        sb.append(m24858J0());
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: J0 */
    public final String m24858J0() {
        return m24868N(">");
    }

    /* JADX INFO: renamed from: J1 */
    public String m24859J1(TypeConstructor typeConstructor) {
        Intrinsics.m19859f(typeConstructor, "typeConstructor");
        ClassifierDescriptor classifierDescriptorMo1839w = typeConstructor.mo1839w();
        if ((classifierDescriptorMo1839w instanceof TypeParameterDescriptor) || (classifierDescriptorMo1839w instanceof ClassDescriptor) || (classifierDescriptorMo1839w instanceof TypeAliasDescriptor)) {
            return m24900Y0(classifierDescriptorMo1839w);
        }
        if (classifierDescriptorMo1839w == null) {
            return typeConstructor instanceof IntersectionTypeConstructor ? ((IntersectionTypeConstructor) typeConstructor).m2516f(g.f20848e) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + classifierDescriptorMo1839w.getClass()).toString());
    }

    /* JADX INFO: renamed from: K */
    public final void m24860K(StringBuilder sb, DeclarationDescriptor declarationDescriptor) {
        DeclarationDescriptor declarationDescriptorMo1806b;
        String name;
        if ((declarationDescriptor instanceof PackageFragmentDescriptor) || (declarationDescriptor instanceof PackageViewDescriptor) || (declarationDescriptorMo1806b = declarationDescriptor.mo1806b()) == null || (declarationDescriptorMo1806b instanceof ModuleDescriptor)) {
            return;
        }
        sb.append(" ");
        sb.append(m24944n1("defined in"));
        sb.append(" ");
        FqNameUnsafe fqNameUnsafeM25318m = DescriptorUtils.m25318m(declarationDescriptorMo1806b);
        Intrinsics.m19858e(fqNameUnsafeM25318m, "getFqName(...)");
        sb.append(fqNameUnsafeM25318m.m23576e() ? "root package" : mo24805u(fqNameUnsafeM25318m));
        if (m24850F0() && (declarationDescriptorMo1806b instanceof PackageFragmentDescriptor) && (declarationDescriptor instanceof DeclarationDescriptorWithSource) && (name = ((DeclarationDescriptorWithSource) declarationDescriptor).getSource().mo5789a().getName()) != null) {
            sb.append(" ");
            sb.append(m24944n1("in file"));
            sb.append(" ");
            sb.append(name);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final boolean m24861K0(KotlinType2 kotlinType2) {
        return functionTypes.m4857r(kotlinType2) || !kotlinType2.getAnnotations().isEmpty();
    }

    /* JADX INFO: renamed from: K1 */
    public final void m24862K1(StringBuilder sb, KotlinType2 kotlinType2, TypeConstructor typeConstructor) {
        typeParameterUtils typeparameterutilsM5801a = typeParameterUtils3.m5801a(kotlinType2);
        if (typeparameterutilsM5801a != null) {
            m24968y1(sb, typeparameterutilsM5801a);
        } else {
            sb.append(m24859J1(typeConstructor));
            sb.append(m24857I1(kotlinType2.mo2483H0()));
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m24863L(StringBuilder sb, List<? extends TypeProjection> list) throws IOException {
        _Collections.m21929s0(list, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new c());
    }

    /* JADX INFO: renamed from: L0 */
    public final Modality m24864L0(MemberDescriptor memberDescriptor) {
        if (memberDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) memberDescriptor).mo1812j() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        DeclarationDescriptor declarationDescriptorMo1806b = memberDescriptor.mo1806b();
        ClassDescriptor classDescriptor = declarationDescriptorMo1806b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1806b : null;
        if (classDescriptor == null) {
            return Modality.FINAL;
        }
        if (!(memberDescriptor instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
        }
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) memberDescriptor;
        Collection<? extends CallableMemberDescriptor> collectionMo3434e = callableMemberDescriptor.mo3434e();
        Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
        if ((!collectionMo3434e.isEmpty()) && classDescriptor.mo1813k() != Modality.FINAL) {
            return Modality.OPEN;
        }
        if (classDescriptor.mo1812j() != ClassKind.INTERFACE || Intrinsics.m19854a(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f5122a)) {
            return Modality.FINAL;
        }
        Modality modalityMo1813k = callableMemberDescriptor.mo1813k();
        Modality modality = Modality.ABSTRACT;
        return modalityMo1813k == modality ? modality : Modality.OPEN;
    }

    /* JADX INFO: renamed from: M */
    public final String m24865M() {
        int i9 = b.f20841a[m24967y0().ordinal()];
        if (i9 == 1) {
            return m24868N("->");
        }
        if (i9 == 2) {
            return "&rarr;";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m24866M0(AnnotationDescriptor annotationDescriptor) {
        return Intrinsics.m19854a(annotationDescriptor.mo6137d(), StandardNames.a.f4096E);
    }

    /* JADX INFO: renamed from: M1 */
    public final void m24867M1(TypeParameterDescriptor typeParameterDescriptor, StringBuilder sb, boolean z9) {
        if (z9) {
            sb.append(m24869N0());
        }
        if (m24846D0()) {
            sb.append("/*");
            sb.append(typeParameterDescriptor.mo5793f());
            sb.append("*/ ");
        }
        m24952q1(sb, typeParameterDescriptor.mo5791B(), "reified");
        String label = typeParameterDescriptor.mo5795m().getLabel();
        boolean z10 = true;
        m24952q1(sb, label.length() > 0, label);
        m24838U0(this, sb, typeParameterDescriptor, null, 2, null);
        m24954r1(typeParameterDescriptor, sb, z9);
        int size = typeParameterDescriptor.getUpperBounds().size();
        if ((size > 1 && !z9) || size == 1) {
            KotlinType2 next = typeParameterDescriptor.getUpperBounds().iterator().next();
            if (!KotlinBuiltIns.m4883j0(next)) {
                sb.append(" : ");
                Intrinsics.m19856c(next);
                sb.append(mo24807w(next));
            }
        } else if (z9) {
            for (KotlinType2 kotlinType2 : typeParameterDescriptor.getUpperBounds()) {
                if (!KotlinBuiltIns.m4883j0(kotlinType2)) {
                    if (z10) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    Intrinsics.m19856c(kotlinType2);
                    sb.append(mo24807w(kotlinType2));
                    z10 = false;
                }
            }
        }
        if (z9) {
            sb.append(m24858J0());
        }
    }

    /* JADX INFO: renamed from: N */
    public final String m24868N(String str) {
        return m24967y0().escape(str);
    }

    /* JADX INFO: renamed from: N0 */
    public final String m24869N0() {
        return m24868N("<");
    }

    /* JADX INFO: renamed from: N1 */
    public final void m24870N1(StringBuilder sb, List<? extends TypeParameterDescriptor> list) {
        Iterator<? extends TypeParameterDescriptor> it = list.iterator();
        while (it.hasNext()) {
            m24867M1(it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public boolean m24871O() {
        return this.f20837l.m25034r();
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m24872O0(CallableMemberDescriptor callableMemberDescriptor) {
        return !callableMemberDescriptor.mo3434e().isEmpty();
    }

    /* JADX INFO: renamed from: O1 */
    public final void m24873O1(List<? extends TypeParameterDescriptor> list, StringBuilder sb, boolean z9) {
        if (!m24856I0() && (!list.isEmpty())) {
            sb.append(m24869N0());
            m24870N1(sb, list);
            sb.append(m24858J0());
            if (z9) {
                sb.append(" ");
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public boolean m24874P() {
        return this.f20837l.m25035s();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m24875P0(StringBuilder sb, SpecialTypes3 specialTypes3) {
        DescriptorRenderer9 descriptorRenderer9M24967y0 = m24967y0();
        DescriptorRenderer9 descriptorRenderer9 = DescriptorRenderer9.HTML;
        if (descriptorRenderer9M24967y0 == descriptorRenderer9) {
            sb.append("<font color=\"808080\"><i>");
        }
        sb.append(" /* = ");
        m24958t1(sb, specialTypes3.m2604T());
        sb.append(" */");
        if (m24967y0() == descriptorRenderer9) {
            sb.append("</i></font>");
        }
    }

    /* JADX INFO: renamed from: P1 */
    public final void m24876P1(VariableDescriptor variableDescriptor, StringBuilder sb, boolean z9) {
        if (z9 || !(variableDescriptor instanceof ValueParameterDescriptor)) {
            sb.append(m24935k1(variableDescriptor.mo3435f0() ? "var" : "val"));
            sb.append(" ");
        }
    }

    /* JADX INFO: renamed from: Q */
    public Function1<AnnotationDescriptor, Boolean> m24877Q() {
        return this.f20837l.m25036t();
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m24878Q0(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb) {
        m24941m1(propertyAccessorDescriptor, sb);
    }

    /* JADX INFO: renamed from: R */
    public boolean m24879R() {
        return this.f20837l.m25037u();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX INFO: renamed from: R0 */
    public final void m24880R0(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        boolean z9;
        boolean z10 = false;
        if (functionDescriptor.isOperator()) {
            Collection<? extends FunctionDescriptor> collectionMo3434e = functionDescriptor.mo3434e();
            Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
            if (!collectionMo3434e.isEmpty()) {
                Iterator<T> it = collectionMo3434e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((FunctionDescriptor) it.next()).isOperator()) {
                            if (!m24874P()) {
                                z9 = false;
                            }
                        }
                    }
                }
            }
            z9 = true;
        } else {
            z9 = false;
        }
        if (functionDescriptor.isInfix()) {
            Collection<? extends FunctionDescriptor> collectionMo3434e2 = functionDescriptor.mo3434e();
            Intrinsics.m19858e(collectionMo3434e2, "getOverriddenDescriptors(...)");
            if (collectionMo3434e2.isEmpty()) {
                z10 = true;
            } else {
                Iterator<T> it2 = collectionMo3434e2.iterator();
                while (it2.hasNext()) {
                    if (((FunctionDescriptor) it2.next()).isInfix()) {
                        if (m24874P()) {
                            break;
                        }
                    }
                }
                z10 = true;
            }
        }
        m24952q1(sb, functionDescriptor.mo1769M(), "tailrec");
        m24853G1(functionDescriptor, sb);
        m24952q1(sb, functionDescriptor.isInline(), "inline");
        m24952q1(sb, z10, "infix");
        m24952q1(sb, z9, "operator");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX INFO: renamed from: R1 */
    public final void m24881R1(ValueParameterDescriptor valueParameterDescriptor, boolean z9, StringBuilder sb, boolean z10) {
        boolean z11;
        if (z10) {
            sb.append(m24935k1("value-parameter"));
            sb.append(" ");
        }
        if (m24846D0()) {
            sb.append("/*");
            sb.append(valueParameterDescriptor.mo5814f());
            sb.append("*/ ");
        }
        m24838U0(this, sb, valueParameterDescriptor, null, 2, null);
        m24952q1(sb, valueParameterDescriptor.mo5812Y(), "crossinline");
        m24952q1(sb, valueParameterDescriptor.mo5811V(), "noinline");
        if (m24955s0()) {
            CallableDescriptor callableDescriptorMo1806b = valueParameterDescriptor.mo1806b();
            ClassConstructorDescriptor classConstructorDescriptor = callableDescriptorMo1806b instanceof ClassConstructorDescriptor ? (ClassConstructorDescriptor) callableDescriptorMo1806b : null;
            if (classConstructorDescriptor != null) {
                z11 = classConstructorDescriptor.mo5817x();
            }
        }
        boolean z12 = z11;
        if (z12) {
            m24952q1(sb, m24871O(), "actual");
        }
        m24887T1(valueParameterDescriptor, z9, sb, z10, z12);
        if (m24888U() != null) {
            if (mo24942n() ? valueParameterDescriptor.mo5816q0() : DescriptorUtils2.m26255c(valueParameterDescriptor)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" = ");
                Function1<ValueParameterDescriptor, String> function1M24888U = m24888U();
                Intrinsics.m19856c(function1M24888U);
                sb2.append(function1M24888U.invoke(valueParameterDescriptor));
                sb.append(sb2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public boolean m24882S() {
        return this.f20837l.m25038v();
    }

    /* JADX INFO: renamed from: S0 */
    public final List<String> m24883S0(AnnotationDescriptor annotationDescriptor) {
        ClassConstructorDescriptor classConstructorDescriptorMo1792O;
        List<ValueParameterDescriptor> listMo3437i;
        Map<Name2, AbstractC7384g<?>> mapMo6136a = annotationDescriptor.mo6136a();
        List listM22325m = null;
        ClassDescriptor classDescriptorM26261i = m24949p0() ? DescriptorUtils2.m26261i(annotationDescriptor) : null;
        if (classDescriptorM26261i != null && (classConstructorDescriptorMo1792O = classDescriptorM26261i.mo1792O()) != null && (listMo3437i = classConstructorDescriptorMo1792O.mo3437i()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo3437i) {
                if (((ValueParameterDescriptor) obj).mo5816q0()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ValueParameterDescriptor) it.next()).getName());
            }
            listM22325m = arrayList2;
        }
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM22325m) {
            Name2 name2 = (Name2) obj2;
            Intrinsics.m19856c(name2);
            if (!mapMo6136a.containsKey(name2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Name2) it2.next()).m23597e() + " = ...");
        }
        Set<Map.Entry<Name2, AbstractC7384g<?>>> setEntrySet = mapMo6136a.entrySet();
        ArrayList arrayList5 = new ArrayList(Iterables2.m22336x(setEntrySet, 10));
        Iterator<T> it3 = setEntrySet.iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            Name2 name3 = (Name2) entry.getKey();
            AbstractC7384g<?> abstractC7384g = (AbstractC7384g) entry.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(name3.m23597e());
            sb.append(" = ");
            sb.append(!listM22325m.contains(name3) ? m24905a1(abstractC7384g) : "...");
            arrayList5.add(sb.toString());
        }
        return _Collections.m21891Q0(_Collections.m21882H0(arrayList4, arrayList5));
    }

    /* JADX INFO: renamed from: S1 */
    public final void m24884S1(Collection<? extends ValueParameterDescriptor> collection, boolean z9, StringBuilder sb) {
        boolean zM24898X1 = m24898X1(z9);
        int size = collection.size();
        m24844C0().mo24824c(size, sb);
        int i9 = 0;
        for (ValueParameterDescriptor valueParameterDescriptor : collection) {
            m24844C0().mo24823b(valueParameterDescriptor, i9, size, sb);
            m24881R1(valueParameterDescriptor, zM24898X1, sb, false);
            m24844C0().mo24822a(valueParameterDescriptor, i9, size, sb);
            i9++;
        }
        m24844C0().mo24825d(size, sb);
    }

    /* JADX INFO: renamed from: T */
    public ClassifierNamePolicy m24885T() {
        return this.f20837l.m25039w();
    }

    /* JADX INFO: renamed from: T0 */
    public final void m24886T0(StringBuilder sb, Annotations2 annotations2, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (m24913d0().contains(DescriptorRenderer3.ANNOTATIONS)) {
            Set<FqName> setMo24939m = annotations2 instanceof KotlinType2 ? mo24939m() : m24893W();
            Function1<AnnotationDescriptor, Boolean> function1M24877Q = m24877Q();
            for (AnnotationDescriptor annotationDescriptor : annotations2.getAnnotations()) {
                if (!_Collections.m21905b0(setMo24939m, annotationDescriptor.mo6137d()) && !m24866M0(annotationDescriptor) && (function1M24877Q == null || function1M24877Q.invoke(annotationDescriptor).booleanValue())) {
                    sb.append(mo24803r(annotationDescriptor, annotationUseSiteTarget));
                    if (m24890V()) {
                        sb.append('\n');
                        Intrinsics.m19858e(sb, "append(...)");
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: T1 */
    public final void m24887T1(VariableDescriptor variableDescriptor, boolean z9, StringBuilder sb, boolean z10, boolean z11) {
        KotlinType2 type = variableDescriptor.getType();
        Intrinsics.m19858e(type, "getType(...)");
        ValueParameterDescriptor valueParameterDescriptor = variableDescriptor instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) variableDescriptor : null;
        KotlinType2 kotlinType2Mo5815g0 = valueParameterDescriptor != null ? valueParameterDescriptor.mo5815g0() : null;
        KotlinType2 kotlinType2 = kotlinType2Mo5815g0 == null ? type : kotlinType2Mo5815g0;
        m24952q1(sb, kotlinType2Mo5815g0 != null, "vararg");
        if (z11 || (z10 && !m24965x0())) {
            m24876P1(variableDescriptor, sb, z11);
        }
        if (z9) {
            m24954r1(variableDescriptor, sb, z10);
            sb.append(": ");
        }
        sb.append(mo24807w(kotlinType2));
        m24932j1(variableDescriptor, sb);
        if (!m24846D0() || kotlinType2Mo5815g0 == null) {
            return;
        }
        sb.append(" /*");
        sb.append(mo24807w(type));
        sb.append("*/");
    }

    /* JADX INFO: renamed from: U */
    public Function1<ValueParameterDescriptor, String> m24888U() {
        return this.f20837l.m25040x();
    }

    /* JADX INFO: renamed from: U1 */
    public final boolean m24889U1(DescriptorVisibility2 descriptorVisibility2, StringBuilder sb) {
        if (!m24913d0().contains(DescriptorRenderer3.VISIBILITY)) {
            return false;
        }
        if (m24916e0()) {
            descriptorVisibility2 = descriptorVisibility2.mo5837f();
        }
        if (!m24953r0() && Intrinsics.m19854a(descriptorVisibility2, DescriptorVisibilities.f5133l)) {
            return false;
        }
        sb.append(m24935k1(descriptorVisibility2.mo5836c()));
        sb.append(" ");
        return true;
    }

    /* JADX INFO: renamed from: V */
    public boolean m24890V() {
        return this.f20837l.m25041y();
    }

    /* JADX INFO: renamed from: V0 */
    public final void m24891V0(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, StringBuilder sb) {
        List<TypeParameterDescriptor> listMo1816t = classifierDescriptorWithTypeParameters.mo1816t();
        Intrinsics.m19858e(listMo1816t, "getDeclaredTypeParameters(...)");
        List<TypeParameterDescriptor> parameters = classifierDescriptorWithTypeParameters.mo1811h().getParameters();
        Intrinsics.m19858e(parameters, "getParameters(...)");
        if (m24846D0() && classifierDescriptorWithTypeParameters.mo1791J() && parameters.size() > listMo1816t.size()) {
            sb.append(" /*captured type parameters: ");
            m24870N1(sb, parameters.subList(listMo1816t.size(), parameters.size()));
            sb.append("*/");
        }
    }

    /* JADX INFO: renamed from: V1 */
    public final void m24892V1(List<? extends TypeParameterDescriptor> list, StringBuilder sb) throws IOException {
        if (m24856I0()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
            for (KotlinType2 kotlinType2 : _Collections.m21909d0(upperBounds, 1)) {
                StringBuilder sb2 = new StringBuilder();
                Name2 name = typeParameterDescriptor.getName();
                Intrinsics.m19858e(name, "getName(...)");
                sb2.append(mo24806v(name, false));
                sb2.append(" : ");
                Intrinsics.m19856c(kotlinType2);
                sb2.append(mo24807w(kotlinType2));
                arrayList.add(sb2.toString());
            }
        }
        if (!arrayList.isEmpty()) {
            sb.append(" ");
            sb.append(m24935k1("where"));
            sb.append(" ");
            _Collections.m21929s0(arrayList, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
    }

    /* JADX INFO: renamed from: W */
    public Set<FqName> m24893W() {
        return this.f20837l.m25042z();
    }

    /* JADX INFO: renamed from: W0 */
    public final void m24894W0(ClassDescriptor classDescriptor, StringBuilder sb) throws IOException {
        ClassConstructorDescriptor classConstructorDescriptorMo1792O;
        boolean z9 = classDescriptor.mo1812j() == ClassKind.ENUM_ENTRY;
        if (!m24965x0()) {
            m24838U0(this, sb, classDescriptor, null, 2, null);
            List<ReceiverParameterDescriptor> listMo1787D0 = classDescriptor.mo1787D0();
            Intrinsics.m19858e(listMo1787D0, "getContextReceivers(...)");
            m24911c1(listMo1787D0, sb);
            if (!z9) {
                DescriptorVisibility2 visibility = classDescriptor.getVisibility();
                Intrinsics.m19858e(visibility, "getVisibility(...)");
                m24889U1(visibility, sb);
            }
            if ((classDescriptor.mo1812j() != ClassKind.INTERFACE || classDescriptor.mo1813k() != Modality.ABSTRACT) && (!classDescriptor.mo1812j().isSingleton() || classDescriptor.mo1813k() != Modality.FINAL)) {
                Modality modalityMo1813k = classDescriptor.mo1813k();
                Intrinsics.m19858e(modalityMo1813k, "getModality(...)");
                m24947o1(modalityMo1813k, sb, m24864L0(classDescriptor));
            }
            m24941m1(classDescriptor, sb);
            m24952q1(sb, m24913d0().contains(DescriptorRenderer3.INNER) && classDescriptor.mo1791J(), "inner");
            m24952q1(sb, m24913d0().contains(DescriptorRenderer3.DATA) && classDescriptor.mo1788E0(), "data");
            m24952q1(sb, m24913d0().contains(DescriptorRenderer3.INLINE) && classDescriptor.isInline(), "inline");
            m24952q1(sb, m24913d0().contains(DescriptorRenderer3.VALUE) && classDescriptor.mo1789G(), "value");
            m24952q1(sb, m24913d0().contains(DescriptorRenderer3.FUN) && classDescriptor.mo1819z(), "fun");
            m24897X0(classDescriptor, sb);
        }
        if (DescriptorUtils.m25329x(classDescriptor)) {
            m24902Z0(classDescriptor, sb);
        } else {
            if (!m24965x0()) {
                m24849E1(sb);
            }
            m24954r1(classDescriptor, sb, true);
        }
        if (z9) {
            return;
        }
        List<TypeParameterDescriptor> listMo1816t = classDescriptor.mo1816t();
        Intrinsics.m19858e(listMo1816t, "getDeclaredTypeParameters(...)");
        m24873O1(listMo1816t, sb, false);
        m24891V0(classDescriptor, sb);
        if (!classDescriptor.mo1812j().isSingleton() && m24882S() && (classConstructorDescriptorMo1792O = classDescriptor.mo1792O()) != null) {
            sb.append(" ");
            m24838U0(this, sb, classConstructorDescriptorMo1792O, null, 2, null);
            DescriptorVisibility2 visibility2 = classConstructorDescriptorMo1792O.getVisibility();
            Intrinsics.m19858e(visibility2, "getVisibility(...)");
            m24889U1(visibility2, sb);
            sb.append(m24935k1("constructor"));
            List<ValueParameterDescriptor> listMo3437i = classConstructorDescriptorMo1792O.mo3437i();
            Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
            m24884S1(listMo3437i, classConstructorDescriptorMo1792O.mo3430C(), sb);
        }
        m24851F1(classDescriptor, sb);
        m24892V1(listMo1816t, sb);
    }

    /* JADX INFO: renamed from: W1 */
    public final boolean m24895W1(KotlinType2 kotlinType2) {
        if (functionTypes.m4855p(kotlinType2)) {
            List<TypeProjection> listMo2483H0 = kotlinType2.mo2483H0();
            if (!(listMo2483H0 instanceof Collection) || !listMo2483H0.isEmpty()) {
                Iterator<T> it = listMo2483H0.iterator();
                while (it.hasNext()) {
                    if (((TypeProjection) it.next()).mo2575b()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public final DescriptorRendererImpl m24896X() {
        return (DescriptorRendererImpl) this.f20838m.getValue();
    }

    /* JADX INFO: renamed from: X0 */
    public final void m24897X0(ClassDescriptor classDescriptor, StringBuilder sb) {
        sb.append(m24935k1(DescriptorRenderer2.f20814a.m24820a(classDescriptor)));
    }

    /* JADX INFO: renamed from: X1 */
    public final boolean m24898X1(boolean z9) {
        int i9 = b.f20842b[m24925h0().ordinal()];
        if (i9 == 1) {
            return true;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!z9) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m24899Y() {
        return this.f20837l.m24993A();
    }

    /* JADX INFO: renamed from: Y0 */
    public String m24900Y0(ClassifierDescriptor klass) {
        Intrinsics.m19859f(klass, "klass");
        return ErrorUtils.m3456m(klass) ? klass.mo1811h().toString() : m24885T().mo24798a(klass, this);
    }

    /* JADX INFO: renamed from: Z */
    public boolean m24901Z() {
        return this.f20837l.m24994B();
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m24902Z0(DeclarationDescriptor declarationDescriptor, StringBuilder sb) {
        if (m24940m0()) {
            if (m24965x0()) {
                sb.append("companion object");
            }
            m24849E1(sb);
            DeclarationDescriptor declarationDescriptorMo1806b = declarationDescriptor.mo1806b();
            if (declarationDescriptorMo1806b != null) {
                sb.append("of ");
                Name2 name = declarationDescriptorMo1806b.getName();
                Intrinsics.m19858e(name, "getName(...)");
                sb.append(mo24806v(name, false));
            }
        }
        if (m24846D0() || !Intrinsics.m19854a(declarationDescriptor.getName(), SpecialNames.f19915d)) {
            if (!m24965x0()) {
                m24849E1(sb);
            }
            Name2 name2 = declarationDescriptor.getName();
            Intrinsics.m19858e(name2, "getName(...)");
            sb.append(mo24806v(name2, true));
        }
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: a */
    public void mo24903a(Set<FqName> set) {
        Intrinsics.m19859f(set, "<set-?>");
        this.f20837l.mo24903a(set);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m24904a0() {
        return this.f20837l.m24995C();
    }

    /* JADX INFO: renamed from: a1 */
    public final String m24905a1(AbstractC7384g<?> abstractC7384g) {
        Function1<AbstractC7384g<?>, String> function1M25005M = this.f20837l.m25005M();
        if (function1M25005M != null) {
            return function1M25005M.invoke(abstractC7384g);
        }
        if (abstractC7384g instanceof C7379b) {
            List<? extends AbstractC7384g<?>> listMo25656b = ((C7379b) abstractC7384g).mo25656b();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listMo25656b.iterator();
            while (it.hasNext()) {
                String strM24905a1 = m24905a1((AbstractC7384g) it.next());
                if (strM24905a1 != null) {
                    arrayList.add(strM24905a1);
                }
            }
            return _Collections.m21932v0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (abstractC7384g instanceof C7378a) {
            return Strings2.m7211s0(DescriptorRenderer2.m24801s(this, ((C7378a) abstractC7384g).mo25656b(), null, 2, null), "@");
        }
        if (!(abstractC7384g instanceof C7394q)) {
            return abstractC7384g.toString();
        }
        C7394q.b bVarMo25656b = ((C7394q) abstractC7384g).mo25656b();
        if (bVarMo25656b instanceof C7394q.b.a) {
            return ((C7394q.b.a) bVarMo25656b).m25686a() + "::class";
        }
        if (!(bVarMo25656b instanceof C7394q.b.C7906b)) {
            throw new NoWhenBranchMatchedException();
        }
        C7394q.b.C7906b c7906b = (C7394q.b.C7906b) bVarMo25656b;
        String strM23562b = c7906b.m25688b().m23551b().m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        for (int i9 = 0; i9 < c7906b.m25687a(); i9++) {
            strM23562b = "kotlin.Array<" + strM23562b + '>';
        }
        return strM23562b + "::class";
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: b */
    public void mo24906b(boolean z9) {
        this.f20837l.mo24906b(z9);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m24907b0() {
        return this.f20837l.m24996D();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    /* JADX INFO: renamed from: b1 */
    public final void m24908b1(ConstructorDescriptor constructorDescriptor, StringBuilder sb) throws IOException {
        boolean z9;
        ClassConstructorDescriptor classConstructorDescriptorMo1792O;
        m24838U0(this, sb, constructorDescriptor, null, 2, null);
        if (this.f20837l.m25012T() || constructorDescriptor.mo5818y().mo1813k() != Modality.SEALED) {
            DescriptorVisibility2 visibility = constructorDescriptor.getVisibility();
            Intrinsics.m19858e(visibility, "getVisibility(...)");
            if (m24889U1(visibility, sb)) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        m24938l1(constructorDescriptor, sb);
        boolean z10 = m24946o0() || !constructorDescriptor.mo5817x() || z9;
        if (z10) {
            sb.append(m24935k1("constructor"));
        }
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo1806b = constructorDescriptor.mo1806b();
        Intrinsics.m19858e(classifierDescriptorWithTypeParametersMo1806b, "getContainingDeclaration(...)");
        if (m24961v0()) {
            if (z10) {
                sb.append(" ");
            }
            m24954r1(classifierDescriptorWithTypeParametersMo1806b, sb, true);
            List<TypeParameterDescriptor> typeParameters = constructorDescriptor.getTypeParameters();
            Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
            m24873O1(typeParameters, sb, false);
        }
        List<ValueParameterDescriptor> listMo3437i = constructorDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        m24884S1(listMo3437i, constructorDescriptor.mo3430C(), sb);
        if (m24943n0() && !constructorDescriptor.mo5817x() && (classifierDescriptorWithTypeParametersMo1806b instanceof ClassDescriptor) && (classConstructorDescriptorMo1792O = ((ClassDescriptor) classifierDescriptorWithTypeParametersMo1806b).mo1792O()) != null) {
            List<ValueParameterDescriptor> listMo3437i2 = classConstructorDescriptorMo1792O.mo3437i();
            Intrinsics.m19858e(listMo3437i2, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo3437i2) {
                ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) obj;
                if (!valueParameterDescriptor.mo5816q0() && valueParameterDescriptor.mo5815g0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append(" : ");
                sb.append(m24935k1("this"));
                sb.append(_Collections.m21932v0(arrayList, ", ", "(", ")", 0, null, e.f20846e, 24, null));
            }
        }
        if (m24961v0()) {
            List<TypeParameterDescriptor> typeParameters2 = constructorDescriptor.getTypeParameters();
            Intrinsics.m19858e(typeParameters2, "getTypeParameters(...)");
            m24892V1(typeParameters2, sb);
        }
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: c */
    public void mo24909c(Set<? extends DescriptorRenderer3> set) {
        Intrinsics.m19859f(set, "<set-?>");
        this.f20837l.mo24909c(set);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m24910c0() {
        return this.f20837l.m24997E();
    }

    /* JADX INFO: renamed from: c1 */
    public final void m24911c1(List<? extends ReceiverParameterDescriptor> list, StringBuilder sb) {
        if (!list.isEmpty()) {
            sb.append("context(");
            int i9 = 0;
            for (ReceiverParameterDescriptor receiverParameterDescriptor : list) {
                int i10 = i9 + 1;
                m24886T0(sb, receiverParameterDescriptor, AnnotationUseSiteTarget.RECEIVER);
                KotlinType2 type = receiverParameterDescriptor.getType();
                Intrinsics.m19858e(type, "getType(...)");
                sb.append(m24920f1(type));
                if (i9 == Collections5.m22327o(list)) {
                    sb.append(") ");
                } else {
                    sb.append(", ");
                }
                i9 = i10;
            }
        }
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: d */
    public void mo24912d(DescriptorRenderer7 descriptorRenderer7) {
        Intrinsics.m19859f(descriptorRenderer7, "<set-?>");
        this.f20837l.mo24912d(descriptorRenderer7);
    }

    /* JADX INFO: renamed from: d0 */
    public Set<DescriptorRenderer3> m24913d0() {
        return this.f20837l.m24998F();
    }

    /* JADX INFO: renamed from: d1 */
    public final void m24914d1(StringBuilder sb, KotlinType2 kotlinType2) {
        m24838U0(this, sb, kotlinType2, null, 2, null);
        SpecialTypes4 specialTypes4 = kotlinType2 instanceof SpecialTypes4 ? (SpecialTypes4) kotlinType2 : null;
        KotlinType4 kotlinType4M2749V0 = specialTypes4 != null ? specialTypes4.m2749V0() : null;
        if (KotlinType3.m2544a(kotlinType2)) {
            if (TypeUtils2.m4685u(kotlinType2) && m24931j0()) {
                sb.append(m24917e1(ErrorUtils.f2803a.m3468p(kotlinType2)));
            } else {
                if (!(kotlinType2 instanceof ErrorType) || m24910c0()) {
                    sb.append(kotlinType2.mo2485J0().toString());
                } else {
                    sb.append(((ErrorType) kotlinType2).m3447S0());
                }
                sb.append(m24857I1(kotlinType2.mo2483H0()));
            }
        } else if (kotlinType2 instanceof StubTypes) {
            sb.append(((StubTypes) kotlinType2).m2641S0().toString());
        } else if (kotlinType4M2749V0 instanceof StubTypes) {
            sb.append(((StubTypes) kotlinType4M2749V0).m2641S0().toString());
        } else {
            m24836L1(this, sb, kotlinType2, null, 2, null);
        }
        if (kotlinType2.mo2486K0()) {
            sb.append(CallerData.f8635NA);
        }
        if (SpecialTypes2.m2565c(kotlinType2)) {
            sb.append(" & Any");
        }
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: e */
    public void mo24915e(boolean z9) {
        this.f20837l.mo24915e(z9);
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m24916e0() {
        return this.f20837l.m24999G();
    }

    /* JADX INFO: renamed from: e1 */
    public final String m24917e1(String str) {
        int i9 = b.f20841a[m24967y0().ordinal()];
        if (i9 == 1) {
            return str;
        }
        if (i9 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: f */
    public boolean mo24918f() {
        return this.f20837l.mo24918f();
    }

    /* JADX INFO: renamed from: f0 */
    public final DescriptorRendererOptionsImpl m24919f0() {
        return this.f20837l;
    }

    /* JADX INFO: renamed from: f1 */
    public final String m24920f1(KotlinType2 kotlinType2) {
        String strMo24807w = mo24807w(kotlinType2);
        if ((!m24895W1(kotlinType2) || TypeUtils.m2807l(kotlinType2)) && !(kotlinType2 instanceof SpecialTypes4)) {
            return strMo24807w;
        }
        return CoreConstants.LEFT_PARENTHESIS_CHAR + strMo24807w + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: g */
    public void mo24921g(boolean z9) {
        this.f20837l.mo24921g(z9);
    }

    /* JADX INFO: renamed from: g0 */
    public DescriptorRenderer6 m24922g0() {
        return this.f20837l.m25000H();
    }

    /* JADX INFO: renamed from: g1 */
    public final String m24923g1(List<Name2> list) {
        return m24868N(RenderingUtils.m25048c(list));
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: h */
    public void mo24924h(boolean z9) {
        this.f20837l.mo24924h(z9);
    }

    /* JADX INFO: renamed from: h0 */
    public DescriptorRenderer7 m24925h0() {
        return this.f20837l.m25001I();
    }

    /* JADX INFO: renamed from: h1 */
    public final void m24926h1(FunctionDescriptor functionDescriptor, StringBuilder sb) throws IOException {
        if (!m24965x0()) {
            if (!m24963w0()) {
                m24838U0(this, sb, functionDescriptor, null, 2, null);
                List<ReceiverParameterDescriptor> listMo3441m0 = functionDescriptor.mo3441m0();
                Intrinsics.m19858e(listMo3441m0, "getContextReceiverParameters(...)");
                m24911c1(listMo3441m0, sb);
                DescriptorVisibility2 visibility = functionDescriptor.getVisibility();
                Intrinsics.m19858e(visibility, "getVisibility(...)");
                m24889U1(visibility, sb);
                m24950p1(functionDescriptor, sb);
                if (m24899Y()) {
                    m24941m1(functionDescriptor, sb);
                }
                m24960u1(functionDescriptor, sb);
                if (m24899Y()) {
                    m24880R0(functionDescriptor, sb);
                } else {
                    m24853G1(functionDescriptor, sb);
                }
                m24938l1(functionDescriptor, sb);
                if (m24846D0()) {
                    if (functionDescriptor.mo5874u0()) {
                        sb.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (functionDescriptor.mo5872A0()) {
                        sb.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb.append(m24935k1("fun"));
            sb.append(" ");
            List<TypeParameterDescriptor> typeParameters = functionDescriptor.getTypeParameters();
            Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
            m24873O1(typeParameters, sb, true);
            m24843B1(functionDescriptor, sb);
        }
        m24954r1(functionDescriptor, sb, true);
        List<ValueParameterDescriptor> listMo3437i = functionDescriptor.mo3437i();
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        m24884S1(listMo3437i, functionDescriptor.mo3430C(), sb);
        m24845C1(functionDescriptor, sb);
        KotlinType2 returnType = functionDescriptor.getReturnType();
        if (!m24852G0() && (m24842B0() || returnType == null || !KotlinBuiltIns.m4864C0(returnType))) {
            sb.append(": ");
            sb.append(returnType == null ? "[NULL]" : mo24807w(returnType));
        }
        List<TypeParameterDescriptor> typeParameters2 = functionDescriptor.getTypeParameters();
        Intrinsics.m19858e(typeParameters2, "getTypeParameters(...)");
        m24892V1(typeParameters2, sb);
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: i */
    public void mo24927i(boolean z9) {
        this.f20837l.mo24927i(z9);
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m24928i0() {
        return this.f20837l.m25002J();
    }

    /* JADX INFO: renamed from: i1 */
    public final void m24929i1(StringBuilder sb, KotlinType2 kotlinType2) {
        Name2 name2M4843d;
        int length = sb.length();
        m24838U0(m24896X(), sb, kotlinType2, null, 2, null);
        boolean z9 = sb.length() != length;
        KotlinType2 kotlinType2M4850k = functionTypes.m4850k(kotlinType2);
        List<KotlinType2> listM4844e = functionTypes.m4844e(kotlinType2);
        if (!listM4844e.isEmpty()) {
            sb.append("context(");
            Iterator<KotlinType2> it = listM4844e.subList(0, Collections5.m22327o(listM4844e)).iterator();
            while (it.hasNext()) {
                m24956s1(sb, it.next());
                sb.append(", ");
            }
            m24956s1(sb, (KotlinType2) _Collections.m21934x0(listM4844e));
            sb.append(") ");
        }
        boolean zM4857r = functionTypes.m4857r(kotlinType2);
        boolean zMo2486K0 = kotlinType2.mo2486K0();
        boolean z10 = zMo2486K0 || (z9 && kotlinType2M4850k != null);
        if (z10) {
            if (zM4857r) {
                sb.insert(length, CoreConstants.LEFT_PARENTHESIS_CHAR);
            } else {
                if (z9) {
                    CharJVM.m6995c(_Strings.m6980j1(sb));
                    if (sb.charAt(Strings2.m7178W(sb) - 1) != ')') {
                        sb.insert(Strings2.m7178W(sb), "()");
                    }
                }
                sb.append("(");
            }
        }
        m24952q1(sb, zM4857r, "suspend");
        if (kotlinType2M4850k != null) {
            boolean z11 = (m24895W1(kotlinType2M4850k) && !kotlinType2M4850k.mo2486K0()) || m24861K0(kotlinType2M4850k) || (kotlinType2M4850k instanceof SpecialTypes4);
            if (z11) {
                sb.append("(");
            }
            m24956s1(sb, kotlinType2M4850k);
            if (z11) {
                sb.append(")");
            }
            sb.append(".");
        }
        sb.append("(");
        if (!functionTypes.m4853n(kotlinType2) || kotlinType2.mo2483H0().size() > 1) {
            int i9 = 0;
            for (TypeProjection typeProjection : functionTypes.m4852m(kotlinType2)) {
                int i10 = i9 + 1;
                if (i9 > 0) {
                    sb.append(", ");
                }
                if (m24928i0()) {
                    KotlinType2 type = typeProjection.getType();
                    Intrinsics.m19858e(type, "getType(...)");
                    name2M4843d = functionTypes.m4843d(type);
                } else {
                    name2M4843d = null;
                }
                if (name2M4843d != null) {
                    sb.append(mo24806v(name2M4843d, false));
                    sb.append(": ");
                }
                sb.append(mo24808x(typeProjection));
                i9 = i10;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        sb.append(m24865M());
        sb.append(" ");
        m24956s1(sb, functionTypes.m4851l(kotlinType2));
        if (z10) {
            sb.append(")");
        }
        if (zMo2486K0) {
            sb.append(CallerData.f8635NA);
        }
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: j */
    public void mo24930j(boolean z9) {
        this.f20837l.mo24930j(z9);
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m24931j0() {
        return this.f20837l.m25003K();
    }

    /* JADX INFO: renamed from: j1 */
    public final void m24932j1(VariableDescriptor variableDescriptor, StringBuilder sb) {
        AbstractC7384g<?> abstractC7384gMo3432U;
        String strM24905a1;
        if (!m24907b0() || (abstractC7384gMo3432U = variableDescriptor.mo3432U()) == null || (strM24905a1 = m24905a1(abstractC7384gMo3432U)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(m24868N(strM24905a1));
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: k */
    public void mo24933k(DescriptorRenderer9 descriptorRenderer9) {
        Intrinsics.m19859f(descriptorRenderer9, "<set-?>");
        this.f20837l.mo24933k(descriptorRenderer9);
    }

    /* JADX INFO: renamed from: k0 */
    public DescriptorRenderer8 m24934k0() {
        return this.f20837l.m25004L();
    }

    /* JADX INFO: renamed from: k1 */
    public final String m24935k1(String str) {
        int i9 = b.f20841a[m24967y0().ordinal()];
        if (i9 == 1) {
            return str;
        }
        if (i9 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (m24879R()) {
            return str;
        }
        return "<b>" + str + "</b>";
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: l */
    public void mo24936l(ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.m19859f(classifierNamePolicy, "<set-?>");
        this.f20837l.mo24936l(classifierNamePolicy);
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m24937l0() {
        return this.f20837l.m25006N();
    }

    /* JADX INFO: renamed from: l1 */
    public final void m24938l1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (m24913d0().contains(DescriptorRenderer3.MEMBER_KIND) && m24846D0() && callableMemberDescriptor.mo3439j() != CallableMemberDescriptor.a.DECLARATION) {
            sb.append("/*");
            sb.append(capitalizeDecapitalize.m5631f(callableMemberDescriptor.mo3439j().name()));
            sb.append("*/ ");
        }
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: m */
    public Set<FqName> mo24939m() {
        return this.f20837l.mo24939m();
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m24940m0() {
        return this.f20837l.m25007O();
    }

    /* JADX INFO: renamed from: m1 */
    public final void m24941m1(MemberDescriptor memberDescriptor, StringBuilder sb) {
        m24952q1(sb, memberDescriptor.isExternal(), "external");
        boolean z9 = false;
        m24952q1(sb, m24913d0().contains(DescriptorRenderer3.EXPECT) && memberDescriptor.mo1790I(), "expect");
        if (m24913d0().contains(DescriptorRenderer3.ACTUAL) && memberDescriptor.mo1786C0()) {
            z9 = true;
        }
        m24952q1(sb, z9, "actual");
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: n */
    public boolean mo24942n() {
        return this.f20837l.mo24942n();
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m24943n0() {
        return this.f20837l.m25008P();
    }

    /* JADX INFO: renamed from: n1 */
    public String m24944n1(String message) {
        Intrinsics.m19859f(message, "message");
        int i9 = b.f20841a[m24967y0().ordinal()];
        if (i9 == 1) {
            return message;
        }
        if (i9 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<i>" + message + "</i>";
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: o */
    public DescriptorRenderer mo24945o() {
        return this.f20837l.mo24945o();
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m24946o0() {
        return this.f20837l.m25009Q();
    }

    /* JADX INFO: renamed from: o1 */
    public final void m24947o1(Modality modality, StringBuilder sb, Modality modality2) {
        if (m24951q0() || modality != modality2) {
            m24952q1(sb, m24913d0().contains(DescriptorRenderer3.MODALITY), capitalizeDecapitalize.m5631f(modality.name()));
        }
    }

    @Override // p447t7.DescriptorRenderer4
    /* JADX INFO: renamed from: p */
    public void mo24948p(boolean z9) {
        this.f20837l.mo24948p(z9);
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m24949p0() {
        return this.f20837l.m25010R();
    }

    /* JADX INFO: renamed from: p1 */
    public final void m24950p1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (DescriptorUtils.m25302J(callableMemberDescriptor) && callableMemberDescriptor.mo1813k() == Modality.FINAL) {
            return;
        }
        if (m24922g0() == DescriptorRenderer6.RENDER_OVERRIDE && callableMemberDescriptor.mo1813k() == Modality.OPEN && m24872O0(callableMemberDescriptor)) {
            return;
        }
        Modality modalityMo1813k = callableMemberDescriptor.mo1813k();
        Intrinsics.m19858e(modalityMo1813k, "getModality(...)");
        m24947o1(modalityMo1813k, sb, m24864L0(callableMemberDescriptor));
    }

    @Override // p447t7.DescriptorRenderer2
    /* JADX INFO: renamed from: q */
    public String mo24802q(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m19859f(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb = new StringBuilder();
        declarationDescriptor.mo3422N(new a(), sb);
        if (m24848E0()) {
            m24860K(sb, declarationDescriptor);
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m24951q0() {
        return this.f20837l.m25011S();
    }

    /* JADX INFO: renamed from: q1 */
    public final void m24952q1(StringBuilder sb, boolean z9, String str) {
        if (z9) {
            sb.append(m24935k1(str));
            sb.append(" ");
        }
    }

    @Override // p447t7.DescriptorRenderer2
    /* JADX INFO: renamed from: r */
    public String mo24803r(AnnotationDescriptor annotation, AnnotationUseSiteTarget annotationUseSiteTarget) throws IOException {
        Intrinsics.m19859f(annotation, "annotation");
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (annotationUseSiteTarget != null) {
            sb.append(annotationUseSiteTarget.getRenderName() + CoreConstants.COLON_CHAR);
        }
        KotlinType2 type = annotation.getType();
        sb.append(mo24807w(type));
        if (m24901Z()) {
            List<String> listM24883S0 = m24883S0(annotation);
            if (m24904a0() || (!listM24883S0.isEmpty())) {
                _Collections.m21929s0(listM24883S0, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
            }
        }
        if (m24846D0() && (KotlinType3.m2544a(type) || (type.mo2485J0().mo1839w() instanceof NotFoundClasses.b))) {
            sb.append(" /* annotation class not found */");
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m24953r0() {
        return this.f20837l.m25012T();
    }

    /* JADX INFO: renamed from: r1 */
    public final void m24954r1(DeclarationDescriptor declarationDescriptor, StringBuilder sb, boolean z9) {
        Name2 name = declarationDescriptor.getName();
        Intrinsics.m19858e(name, "getName(...)");
        sb.append(mo24806v(name, z9));
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m24955s0() {
        return this.f20837l.m25013U();
    }

    /* JADX INFO: renamed from: s1 */
    public final void m24956s1(StringBuilder sb, KotlinType2 kotlinType2) {
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        SpecialTypes3 specialTypes3 = kotlinType5Mo2526M0 instanceof SpecialTypes3 ? (SpecialTypes3) kotlinType5Mo2526M0 : null;
        if (specialTypes3 == null) {
            m24958t1(sb, kotlinType2);
            return;
        }
        if (m24957t0()) {
            m24958t1(sb, specialTypes3.m2604T());
            return;
        }
        m24958t1(sb, specialTypes3.m2605V0());
        if (m24959u0()) {
            m24875P0(sb, specialTypes3);
        }
    }

    @Override // p447t7.DescriptorRenderer2
    /* JADX INFO: renamed from: t */
    public String mo24804t(String lowerRendered, String upperRendered, KotlinBuiltIns builtIns) {
        Intrinsics.m19859f(lowerRendered, "lowerRendered");
        Intrinsics.m19859f(upperRendered, "upperRendered");
        Intrinsics.m19859f(builtIns, "builtIns");
        if (RenderingUtils.m25051f(lowerRendered, upperRendered)) {
            if (!StringsJVM.m7134K(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return CoreConstants.LEFT_PARENTHESIS_CHAR + lowerRendered + ")!";
        }
        ClassifierNamePolicy classifierNamePolicyM24885T = m24885T();
        ClassDescriptor classDescriptorM4940w = builtIns.m4940w();
        Intrinsics.m19858e(classDescriptorM4940w, "getCollection(...)");
        String strM7183Y0 = Strings2.m7183Y0(classifierNamePolicyM24885T.mo24798a(classDescriptorM4940w, this), "Collection", null, 2, null);
        String strM25049d = RenderingUtils.m25049d(lowerRendered, strM7183Y0 + "Mutable", upperRendered, strM7183Y0, strM7183Y0 + CoreConstants.LEFT_PARENTHESIS_CHAR + "Mutable" + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        if (strM25049d != null) {
            return strM25049d;
        }
        String strM25049d2 = RenderingUtils.m25049d(lowerRendered, strM7183Y0 + "MutableMap.MutableEntry", upperRendered, strM7183Y0 + "Map.Entry", strM7183Y0 + "(Mutable)Map.(Mutable)Entry");
        if (strM25049d2 != null) {
            return strM25049d2;
        }
        ClassifierNamePolicy classifierNamePolicyM24885T2 = m24885T();
        ClassDescriptor classDescriptorM4927j = builtIns.m4927j();
        Intrinsics.m19858e(classDescriptorM4927j, "getArray(...)");
        String strM7183Y1 = Strings2.m7183Y0(classifierNamePolicyM24885T2.mo24798a(classDescriptorM4927j, this), "Array", null, 2, null);
        String strM25049d3 = RenderingUtils.m25049d(lowerRendered, strM7183Y1 + m24868N("Array<"), upperRendered, strM7183Y1 + m24868N("Array<out "), strM7183Y1 + m24868N("Array<(out) "));
        if (strM25049d3 != null) {
            return strM25049d3;
        }
        return CoreConstants.LEFT_PARENTHESIS_CHAR + lowerRendered + CallerDataConverter.DEFAULT_RANGE_DELIMITER + upperRendered + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m24957t0() {
        return this.f20837l.m25014V();
    }

    /* JADX INFO: renamed from: t1 */
    public final void m24958t1(StringBuilder sb, KotlinType2 kotlinType2) {
        if ((kotlinType2 instanceof KotlinType6) && mo24942n() && !((KotlinType6) kotlinType2).mo2548O0()) {
            sb.append("<Not computed yet>");
            return;
        }
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        if (kotlinType5Mo2526M0 instanceof KotlinType) {
            sb.append(((KotlinType) kotlinType5Mo2526M0).mo2490T0(this, this));
        } else if (kotlinType5Mo2526M0 instanceof KotlinType4) {
            m24847D1(sb, (KotlinType4) kotlinType5Mo2526M0);
        }
    }

    @Override // p447t7.DescriptorRenderer2
    /* JADX INFO: renamed from: u */
    public String mo24805u(FqNameUnsafe fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        List<Name2> listM23579h = fqName.m23579h();
        Intrinsics.m19858e(listM23579h, "pathSegments(...)");
        return m24923g1(listM23579h);
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m24959u0() {
        return this.f20837l.m25015W();
    }

    /* JADX INFO: renamed from: u1 */
    public final void m24960u1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (m24913d0().contains(DescriptorRenderer3.OVERRIDE) && m24872O0(callableMemberDescriptor) && m24922g0() != DescriptorRenderer6.RENDER_OPEN) {
            m24952q1(sb, true, "override");
            if (m24846D0()) {
                sb.append("/*");
                sb.append(callableMemberDescriptor.mo3434e().size());
                sb.append("*/ ");
            }
        }
    }

    @Override // p447t7.DescriptorRenderer2
    /* JADX INFO: renamed from: v */
    public String mo24806v(Name2 name, boolean z9) {
        Intrinsics.m19859f(name, "name");
        String strM24868N = m24868N(RenderingUtils.m25047b(name));
        if (!m24879R() || m24967y0() != DescriptorRenderer9.HTML || !z9) {
            return strM24868N;
        }
        return "<b>" + strM24868N + "</b>";
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m24961v0() {
        return this.f20837l.m25016X();
    }

    /* JADX INFO: renamed from: v1 */
    public final void m24962v1(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder sb) {
        m24964w1(packageFragmentDescriptor.mo5767d(), "package-fragment", sb);
        if (mo24942n()) {
            sb.append(" in ");
            m24954r1(packageFragmentDescriptor.mo1806b(), sb, false);
        }
    }

    @Override // p447t7.DescriptorRenderer2
    /* JADX INFO: renamed from: w */
    public String mo24807w(KotlinType2 type) {
        Intrinsics.m19859f(type, "type");
        StringBuilder sb = new StringBuilder();
        m24956s1(sb, m24969z0().invoke(type));
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m24963w0() {
        return this.f20837l.m25017Y();
    }

    /* JADX INFO: renamed from: w1 */
    public final void m24964w1(FqName fqName, String str, StringBuilder sb) {
        sb.append(m24935k1(str));
        FqNameUnsafe fqNameUnsafeM23570j = fqName.m23570j();
        Intrinsics.m19858e(fqNameUnsafeM23570j, "toUnsafe(...)");
        String strMo24805u = mo24805u(fqNameUnsafeM23570j);
        if (strMo24805u.length() > 0) {
            sb.append(" ");
            sb.append(strMo24805u);
        }
    }

    @Override // p447t7.DescriptorRenderer2
    /* JADX INFO: renamed from: x */
    public String mo24808x(TypeProjection typeProjection) throws IOException {
        Intrinsics.m19859f(typeProjection, "typeProjection");
        StringBuilder sb = new StringBuilder();
        m24863L(sb, CollectionsJVM.m22317e(typeProjection));
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m24965x0() {
        return this.f20837l.m25018Z();
    }

    /* JADX INFO: renamed from: x1 */
    public final void m24966x1(PackageViewDescriptor packageViewDescriptor, StringBuilder sb) {
        m24964w1(packageViewDescriptor.mo5774d(), "package", sb);
        if (mo24942n()) {
            sb.append(" in context of ");
            m24954r1(packageViewDescriptor.mo5776s0(), sb, false);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public DescriptorRenderer9 m24967y0() {
        return this.f20837l.m25019a0();
    }

    /* JADX INFO: renamed from: y1 */
    public final void m24968y1(StringBuilder sb, typeParameterUtils typeparameterutils) {
        typeParameterUtils typeparameterutilsM5779c = typeparameterutils.m5779c();
        if (typeparameterutilsM5779c != null) {
            m24968y1(sb, typeparameterutilsM5779c);
            sb.append(CoreConstants.DOT);
            Name2 name = typeparameterutils.m5778b().getName();
            Intrinsics.m19858e(name, "getName(...)");
            sb.append(mo24806v(name, false));
        } else {
            TypeConstructor typeConstructorMo1811h = typeparameterutils.m5778b().mo1811h();
            Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
            sb.append(m24859J1(typeConstructorMo1811h));
        }
        sb.append(m24857I1(typeparameterutils.m5777a()));
    }

    /* JADX INFO: renamed from: z0 */
    public Function1<KotlinType2, KotlinType2> m24969z0() {
        return this.f20837l.m25020b0();
    }

    /* JADX INFO: renamed from: z1 */
    public final void m24970z1(PropertyDescriptor2 propertyDescriptor2, StringBuilder sb) throws IOException {
        if (!m24965x0()) {
            if (!m24963w0()) {
                m24841A1(propertyDescriptor2, sb);
                List<ReceiverParameterDescriptor> listMo3441m0 = propertyDescriptor2.mo3441m0();
                Intrinsics.m19858e(listMo3441m0, "getContextReceiverParameters(...)");
                m24911c1(listMo3441m0, sb);
                DescriptorVisibility2 visibility = propertyDescriptor2.getVisibility();
                Intrinsics.m19858e(visibility, "getVisibility(...)");
                m24889U1(visibility, sb);
                boolean z9 = false;
                m24952q1(sb, m24913d0().contains(DescriptorRenderer3.CONST) && propertyDescriptor2.isConst(), "const");
                m24941m1(propertyDescriptor2, sb);
                m24950p1(propertyDescriptor2, sb);
                m24960u1(propertyDescriptor2, sb);
                if (m24913d0().contains(DescriptorRenderer3.LATEINIT) && propertyDescriptor2.mo3442o0()) {
                    z9 = true;
                }
                m24952q1(sb, z9, "lateinit");
                m24938l1(propertyDescriptor2, sb);
            }
            m24837Q1(this, propertyDescriptor2, sb, false, 4, null);
            List<TypeParameterDescriptor> typeParameters = propertyDescriptor2.getTypeParameters();
            Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
            m24873O1(typeParameters, sb, true);
            m24843B1(propertyDescriptor2, sb);
        }
        m24954r1(propertyDescriptor2, sb, true);
        sb.append(": ");
        KotlinType2 type = propertyDescriptor2.getType();
        Intrinsics.m19858e(type, "getType(...)");
        sb.append(mo24807w(type));
        m24845C1(propertyDescriptor2, sb);
        m24932j1(propertyDescriptor2, sb);
        List<TypeParameterDescriptor> typeParameters2 = propertyDescriptor2.getTypeParameters();
        Intrinsics.m19858e(typeParameters2, "getTypeParameters(...)");
        m24892V1(typeParameters2, sb);
    }
}
