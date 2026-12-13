package p401l8;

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
import p009A8.IntersectionTypeConstructor;
import p009A8.KotlinType;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinType6;
import p009A8.SpecialTypes2;
import p009A8.SpecialTypes3;
import p009A8.SpecialTypes4;
import p009A8.StubTypes;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeUtils;
import p009A8.Variance;
import p029C8.ErrorType;
import p029C8.ErrorTypeConstructor;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p068G7.StandardNames;
import p068G7.functionTypes;
import p089I8.capitalizeDecapitalize;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DeclarationDescriptorWithSource;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FieldDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.MemberDescriptor;
import p098J7.Modality;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageViewDescriptor;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.PropertySetterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.VariableDescriptor;
import p098J7.typeParameterUtils;
import p098J7.typeParameterUtils3;
import p108K7.AnnotationDescriptor;
import p108K7.AnnotationUseSiteTarget;
import p108K7.Annotations2;
import p139N8.CharJVM;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p334f7._Sets;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p368i8.SpecialNames;
import p412m8.DescriptorUtils;
import p434o8.AbstractC9874g;
import p434o8.C9868a;
import p434o8.C9869b;
import p434o8.C9884q;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: l8.d, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRendererImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DescriptorRendererImpl extends DescriptorRenderer2 implements DescriptorRenderer4 {

    /* JADX INFO: renamed from: l */
    public final DescriptorRendererOptionsImpl f37043l;

    /* JADX INFO: renamed from: m */
    public final Lazy5 f37044m;

    /* JADX INFO: renamed from: l8.d$a */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public final class a implements DeclarationDescriptorVisitor<Unit, StringBuilder> {

        /* JADX INFO: renamed from: l8.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
        public /* synthetic */ class C11612a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f37046a;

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
                f37046a = iArr;
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: A */
        public void m34572A(ValueParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34482R1(descriptor, true, builder, true);
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Unit mo6943a(ClassDescriptor classDescriptor, StringBuilder sb) throws IOException {
            m34573n(classDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ Unit mo6944b(ModuleDescriptor moduleDescriptor, StringBuilder sb) {
            m34576q(moduleDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Unit mo2076c(ConstructorDescriptor constructorDescriptor, StringBuilder sb) throws IOException {
            m34574o(constructorDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ Unit mo6945d(TypeParameterDescriptor typeParameterDescriptor, StringBuilder sb) {
            m34585z(typeParameterDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ Unit mo6946e(TypeAliasDescriptor typeAliasDescriptor, StringBuilder sb) {
            m34584y(typeAliasDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ Unit mo6947f(ReceiverParameterDescriptor receiverParameterDescriptor, StringBuilder sb) {
            m34583x(receiverParameterDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ Unit mo6948g(PackageViewDescriptor packageViewDescriptor, StringBuilder sb) {
            m34578s(packageViewDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ Unit mo1951h(PropertyDescriptor2 propertyDescriptor2, StringBuilder sb) throws IOException {
            m34580u(propertyDescriptor2, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: i */
        public /* bridge */ /* synthetic */ Unit mo6949i(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder sb) {
            m34577r(packageFragmentDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: j */
        public /* bridge */ /* synthetic */ Unit mo6950j(ValueParameterDescriptor valueParameterDescriptor, StringBuilder sb) {
            m34572A(valueParameterDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Unit mo6951k(PropertySetterDescriptor propertySetterDescriptor, StringBuilder sb) throws IOException {
            m34582w(propertySetterDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ Unit mo1952l(FunctionDescriptor functionDescriptor, StringBuilder sb) throws IOException {
            m34575p(functionDescriptor, sb);
            return Unit.f31232a;
        }

        @Override // p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ Unit mo6952m(PropertyGetterDescriptor propertyGetterDescriptor, StringBuilder sb) throws IOException {
            m34581v(propertyGetterDescriptor, sb);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: n */
        public void m34573n(ClassDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34495W0(descriptor, builder);
        }

        /* JADX INFO: renamed from: o */
        public void m34574o(ConstructorDescriptor constructorDescriptor, StringBuilder builder) throws IOException {
            Intrinsics3.m34267g(constructorDescriptor, "constructorDescriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34509b1(constructorDescriptor, builder);
        }

        /* JADX INFO: renamed from: p */
        public void m34575p(FunctionDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34527h1(descriptor, builder);
        }

        /* JADX INFO: renamed from: q */
        public void m34576q(ModuleDescriptor descriptor, StringBuilder builder) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34555r1(descriptor, builder, true);
        }

        /* JADX INFO: renamed from: r */
        public void m34577r(PackageFragmentDescriptor descriptor, StringBuilder builder) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34563v1(descriptor, builder);
        }

        /* JADX INFO: renamed from: s */
        public void m34578s(PackageViewDescriptor descriptor, StringBuilder builder) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34567x1(descriptor, builder);
        }

        /* JADX INFO: renamed from: t */
        public final void m34579t(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb, String str) throws IOException {
            int i10 = C11612a.f37046a[DescriptorRendererImpl.this.m34535k0().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                m34575p(propertyAccessorDescriptor, sb);
                return;
            }
            DescriptorRendererImpl.this.m34479Q0(propertyAccessorDescriptor, sb);
            sb.append(str + " for ");
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            PropertyDescriptor2 propertyDescriptor2Mo6897v0 = propertyAccessorDescriptor.mo6897v0();
            Intrinsics3.m34266f(propertyDescriptor2Mo6897v0, "getCorrespondingProperty(...)");
            descriptorRendererImpl.m34571z1(propertyDescriptor2Mo6897v0, sb);
        }

        /* JADX INFO: renamed from: u */
        public void m34580u(PropertyDescriptor2 descriptor, StringBuilder builder) throws IOException {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34571z1(descriptor, builder);
        }

        /* JADX INFO: renamed from: v */
        public void m34581v(PropertyGetterDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            m34579t(descriptor, builder, "getter");
        }

        /* JADX INFO: renamed from: w */
        public void m34582w(PropertySetterDescriptor descriptor, StringBuilder builder) throws IOException {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            m34579t(descriptor, builder, "setter");
        }

        /* JADX INFO: renamed from: x */
        public void m34583x(ReceiverParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            builder.append(descriptor.getName());
        }

        /* JADX INFO: renamed from: y */
        public void m34584y(TypeAliasDescriptor descriptor, StringBuilder builder) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34456H1(descriptor, builder);
        }

        /* JADX INFO: renamed from: z */
        public void m34585z(TypeParameterDescriptor descriptor, StringBuilder builder) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(builder, "builder");
            DescriptorRendererImpl.this.m34468M1(descriptor, builder, true);
        }
    }

    /* JADX INFO: renamed from: l8.d$b */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37047a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f37048b;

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
            f37047a = iArr;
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
            f37048b = iArr2;
        }
    }

    /* JADX INFO: renamed from: l8.d$c */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class c extends Lambda implements Function1<TypeProjection, CharSequence> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(TypeProjection it) {
            Intrinsics3.m34267g(it, "it");
            if (it.mo345b()) {
                return "*";
            }
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            KotlinType2 type = it.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            String strMo34408w = descriptorRendererImpl.mo34408w(type);
            if (it.mo344a() == Variance.INVARIANT) {
                return strMo34408w;
            }
            return it.mo344a() + ' ' + strMo34408w;
        }
    }

    /* JADX INFO: renamed from: l8.d$d */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class d extends Lambda implements InterfaceC10177a<DescriptorRendererImpl> {

        /* JADX INFO: renamed from: l8.d$d$a */
        /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
        public static final class a extends Lambda implements Function1<DescriptorRenderer4, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f37051e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m34588a(DescriptorRenderer4 withOptions) {
                Intrinsics3.m34267g(withOptions, "$this$withOptions");
                withOptions.mo34507b(_Sets.m28329l(withOptions.mo34540m(), Collections4.m28627p(StandardNames.a.f2758C, StandardNames.a.f2760D)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
                m34588a(descriptorRenderer4);
                return Unit.f31232a;
            }
        }

        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DescriptorRendererImpl invoke() {
            DescriptorRenderer2 descriptorRenderer2M34410y = DescriptorRendererImpl.this.m34410y(a.f37051e);
            Intrinsics3.m34265e(descriptorRenderer2M34410y, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
            return (DescriptorRendererImpl) descriptorRenderer2M34410y;
        }
    }

    /* JADX INFO: renamed from: l8.d$e */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class e extends Lambda implements Function1<ValueParameterDescriptor, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final e f37052e = new e();

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ValueParameterDescriptor valueParameterDescriptor) {
            return "";
        }
    }

    /* JADX INFO: renamed from: l8.d$f */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class f extends Lambda implements Function1<KotlinType2, CharSequence> {
        public f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(KotlinType2 kotlinType2) {
            DescriptorRendererImpl descriptorRendererImpl = DescriptorRendererImpl.this;
            Intrinsics3.m34264d(kotlinType2);
            return descriptorRendererImpl.mo34408w(kotlinType2);
        }
    }

    /* JADX INFO: renamed from: l8.d$g */
    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final class g extends Lambda implements Function1<KotlinType2, Object> {

        /* JADX INFO: renamed from: e */
        public static final g f37054e = new g();

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(KotlinType2 it) {
            Intrinsics3.m34267g(it, "it");
            return it instanceof StubTypes ? ((StubTypes) it).m412S0() : it;
        }
    }

    public DescriptorRendererImpl(DescriptorRendererOptionsImpl options) {
        Intrinsics3.m34267g(options, "options");
        this.f37043l = options;
        options.m34631l0();
        this.f37044m = LazyJVM.m27662b(new d());
    }

    /* JADX INFO: renamed from: L1 */
    public static /* synthetic */ void m34437L1(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb, KotlinType2 kotlinType2, TypeConstructor typeConstructor, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            typeConstructor = kotlinType2.mo253J0();
        }
        descriptorRendererImpl.m34463K1(sb, kotlinType2, typeConstructor);
    }

    /* JADX INFO: renamed from: Q1 */
    public static /* synthetic */ void m34438Q1(DescriptorRendererImpl descriptorRendererImpl, VariableDescriptor variableDescriptor, StringBuilder sb, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        descriptorRendererImpl.m34477P1(variableDescriptor, sb, z9);
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ void m34439U0(DescriptorRendererImpl descriptorRendererImpl, StringBuilder sb, Annotations2 annotations2, AnnotationUseSiteTarget annotationUseSiteTarget, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        descriptorRendererImpl.m34487T0(sb, annotations2, annotationUseSiteTarget);
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m34441A0() {
        return this.f37043l.m34622c0();
    }

    /* JADX INFO: renamed from: A1 */
    public final void m34442A1(PropertyDescriptor2 propertyDescriptor2, StringBuilder sb) {
        if (m34514d0().contains(DescriptorRenderer3.ANNOTATIONS)) {
            m34439U0(this, sb, propertyDescriptor2, null, 2, null);
            FieldDescriptor fieldDescriptorMo1445i0 = propertyDescriptor2.mo1445i0();
            if (fieldDescriptorMo1445i0 != null) {
                m34487T0(sb, fieldDescriptorMo1445i0, AnnotationUseSiteTarget.FIELD);
            }
            FieldDescriptor fieldDescriptorMo1443f0 = propertyDescriptor2.mo1443f0();
            if (fieldDescriptorMo1443f0 != null) {
                m34487T0(sb, fieldDescriptorMo1443f0, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
            }
            if (m34535k0() == DescriptorRenderer8.NONE) {
                PropertyGetterDescriptor getter = propertyDescriptor2.getGetter();
                if (getter != null) {
                    m34487T0(sb, getter, AnnotationUseSiteTarget.PROPERTY_GETTER);
                }
                PropertySetterDescriptor setter = propertyDescriptor2.getSetter();
                if (setter != null) {
                    m34487T0(sb, setter, AnnotationUseSiteTarget.PROPERTY_SETTER);
                    List<ValueParameterDescriptor> listMo1444i = setter.mo1444i();
                    Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) _Collections.m28179M0(listMo1444i);
                    Intrinsics3.m34264d(valueParameterDescriptor);
                    m34487T0(sb, valueParameterDescriptor, AnnotationUseSiteTarget.SETTER_PARAMETER);
                }
            }
        }
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m34443B0() {
        return this.f37043l.m34623d0();
    }

    /* JADX INFO: renamed from: B1 */
    public final void m34444B1(CallableDescriptor callableDescriptor, StringBuilder sb) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = callableDescriptor.mo1442e0();
        if (receiverParameterDescriptorMo1442e0 != null) {
            m34487T0(sb, receiverParameterDescriptorMo1442e0, AnnotationUseSiteTarget.RECEIVER);
            KotlinType2 type = receiverParameterDescriptorMo1442e0.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            sb.append(m34521f1(type));
            sb.append(".");
        }
    }

    /* JADX INFO: renamed from: C0 */
    public DescriptorRenderer2.l m34445C0() {
        return this.f37043l.m34624e0();
    }

    /* JADX INFO: renamed from: C1 */
    public final void m34446C1(CallableDescriptor callableDescriptor, StringBuilder sb) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0;
        if (m34538l0() && (receiverParameterDescriptorMo1442e0 = callableDescriptor.mo1442e0()) != null) {
            sb.append(" on ");
            KotlinType2 type = receiverParameterDescriptorMo1442e0.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            sb.append(mo34408w(type));
        }
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m34447D0() {
        return this.f37043l.m34625f0();
    }

    /* JADX INFO: renamed from: D1 */
    public final void m34448D1(StringBuilder sb, KotlinType4 kotlinType4) {
        if (Intrinsics3.m34262b(kotlinType4, TypeUtils.f420b) || TypeUtils.m579k(kotlinType4)) {
            sb.append("???");
            return;
        }
        if (ErrorUtils.m1472o(kotlinType4)) {
            if (!m34441A0()) {
                sb.append("???");
                return;
            }
            TypeConstructor typeConstructorMo253J0 = kotlinType4.mo253J0();
            Intrinsics3.m34265e(typeConstructorMo253J0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb.append(m34518e1(((ErrorTypeConstructor) typeConstructorMo253J0).m1467d(0)));
            return;
        }
        if (KotlinType3.m314a(kotlinType4)) {
            m34515d1(sb, kotlinType4);
        } else if (m34496W1(kotlinType4)) {
            m34530i1(sb, kotlinType4);
        } else {
            m34515d1(sb, kotlinType4);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m34449E0() {
        return this.f37043l.m34626g0();
    }

    /* JADX INFO: renamed from: E1 */
    public final void m34450E1(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    /* JADX INFO: renamed from: F0 */
    public boolean m34451F0() {
        return this.f37043l.m34627h0();
    }

    /* JADX INFO: renamed from: F1 */
    public final void m34452F1(ClassDescriptor classDescriptor, StringBuilder sb) throws IOException {
        if (m34455H0() || KotlinBuiltIns.m3946n0(classDescriptor.mo6912r())) {
            return;
        }
        Collection<KotlinType2> collectionMo288p = classDescriptor.mo4437h().mo288p();
        Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
        if (collectionMo288p.isEmpty()) {
            return;
        }
        if (collectionMo288p.size() == 1 && KotlinBuiltIns.m3931b0(collectionMo288p.iterator().next())) {
            return;
        }
        m34450E1(sb);
        sb.append(": ");
        _Collections.m28220r0(collectionMo288p, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new f());
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m34453G0() {
        return this.f37043l.m34628i0();
    }

    /* JADX INFO: renamed from: G1 */
    public final void m34454G1(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        m34553q1(sb, functionDescriptor.isSuspend(), "suspend");
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m34455H0() {
        return this.f37043l.m34629j0();
    }

    /* JADX INFO: renamed from: H1 */
    public final void m34456H1(TypeAliasDescriptor typeAliasDescriptor, StringBuilder sb) {
        m34439U0(this, sb, typeAliasDescriptor, null, 2, null);
        DescriptorVisibility2 visibility = typeAliasDescriptor.getVisibility();
        Intrinsics3.m34266f(visibility, "getVisibility(...)");
        m34490U1(visibility, sb);
        m34542m1(typeAliasDescriptor, sb);
        sb.append(m34536k1("typealias"));
        sb.append(" ");
        m34555r1(typeAliasDescriptor, sb, true);
        List<TypeParameterDescriptor> listMo4440t = typeAliasDescriptor.mo4440t();
        Intrinsics3.m34266f(listMo4440t, "getDeclaredTypeParameters(...)");
        m34474O1(listMo4440t, sb, false);
        m34492V0(typeAliasDescriptor, sb);
        sb.append(" = ");
        sb.append(mo34408w(typeAliasDescriptor.mo6920a0()));
    }

    /* JADX INFO: renamed from: I0 */
    public boolean m34457I0() {
        return this.f37043l.m34630k0();
    }

    /* JADX INFO: renamed from: I1 */
    public String m34458I1(List<? extends TypeProjection> typeArguments) throws IOException {
        Intrinsics3.m34267g(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m34470N0());
        m34464L(sb, typeArguments);
        sb.append(m34459J0());
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: J0 */
    public final String m34459J0() {
        return m34469N(">");
    }

    /* JADX INFO: renamed from: J1 */
    public String m34460J1(TypeConstructor typeConstructor) {
        Intrinsics3.m34267g(typeConstructor, "typeConstructor");
        ClassifierDescriptor classifierDescriptorMo290r = typeConstructor.mo290r();
        if ((classifierDescriptorMo290r instanceof TypeParameterDescriptor) || (classifierDescriptorMo290r instanceof ClassDescriptor) || (classifierDescriptorMo290r instanceof TypeAliasDescriptor)) {
            return m34501Y0(classifierDescriptorMo290r);
        }
        if (classifierDescriptorMo290r == null) {
            return typeConstructor instanceof IntersectionTypeConstructor ? ((IntersectionTypeConstructor) typeConstructor).m284f(g.f37054e) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + classifierDescriptorMo290r.getClass()).toString());
    }

    /* JADX INFO: renamed from: K */
    public final void m34461K(StringBuilder sb, DeclarationDescriptor declarationDescriptor) {
        DeclarationDescriptor declarationDescriptorMo1427b;
        String name;
        if ((declarationDescriptor instanceof PackageFragmentDescriptor) || (declarationDescriptor instanceof PackageViewDescriptor) || (declarationDescriptorMo1427b = declarationDescriptor.mo1427b()) == null || (declarationDescriptorMo1427b instanceof ModuleDescriptor)) {
            return;
        }
        sb.append(" ");
        sb.append(m34545n1("defined in"));
        sb.append(" ");
        FqNameUnsafe fqNameUnsafeM35191m = DescriptorUtils.m35191m(declarationDescriptorMo1427b);
        Intrinsics3.m34266f(fqNameUnsafeM35191m, "getFqName(...)");
        sb.append(fqNameUnsafeM35191m.m29879e() ? "root package" : mo34406u(fqNameUnsafeM35191m));
        if (m34451F0() && (declarationDescriptorMo1427b instanceof PackageFragmentDescriptor) && (declarationDescriptor instanceof DeclarationDescriptorWithSource) && (name = ((DeclarationDescriptorWithSource) declarationDescriptor).getSource().mo6905a().getName()) != null) {
            sb.append(" ");
            sb.append(m34545n1("in file"));
            sb.append(" ");
            sb.append(name);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final boolean m34462K0(KotlinType2 kotlinType2) {
        return functionTypes.m3916r(kotlinType2) || !kotlinType2.getAnnotations().isEmpty();
    }

    /* JADX INFO: renamed from: K1 */
    public final void m34463K1(StringBuilder sb, KotlinType2 kotlinType2, TypeConstructor typeConstructor) {
        typeParameterUtils typeparameterutilsM6922a = typeParameterUtils3.m6922a(kotlinType2);
        if (typeparameterutilsM6922a != null) {
            m34569y1(sb, typeparameterutilsM6922a);
        } else {
            sb.append(m34460J1(typeConstructor));
            sb.append(m34458I1(kotlinType2.mo251H0()));
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m34464L(StringBuilder sb, List<? extends TypeProjection> list) throws IOException {
        _Collections.m28220r0(list, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new c());
    }

    /* JADX INFO: renamed from: L0 */
    public final Modality m34465L0(MemberDescriptor memberDescriptor) {
        if (memberDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) memberDescriptor).mo4438j() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        DeclarationDescriptor declarationDescriptorMo1427b = memberDescriptor.mo1427b();
        ClassDescriptor classDescriptor = declarationDescriptorMo1427b instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorMo1427b : null;
        if (classDescriptor == null) {
            return Modality.FINAL;
        }
        if (!(memberDescriptor instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
        }
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) memberDescriptor;
        Collection<? extends CallableMemberDescriptor> collectionMo1441e = callableMemberDescriptor.mo1441e();
        Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
        if ((!collectionMo1441e.isEmpty()) && classDescriptor.mo1448k() != Modality.FINAL) {
            return Modality.OPEN;
        }
        if (classDescriptor.mo4438j() != ClassKind.INTERFACE || Intrinsics3.m34262b(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f5885a)) {
            return Modality.FINAL;
        }
        Modality modalityMo1448k = callableMemberDescriptor.mo1448k();
        Modality modality = Modality.ABSTRACT;
        return modalityMo1448k == modality ? modality : Modality.OPEN;
    }

    /* JADX INFO: renamed from: M */
    public final String m34466M() {
        int i10 = b.f37047a[m34568y0().ordinal()];
        if (i10 == 1) {
            return m34469N("->");
        }
        if (i10 == 2) {
            return "&rarr;";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m34467M0(AnnotationDescriptor annotationDescriptor) {
        return Intrinsics3.m34262b(annotationDescriptor.mo7209d(), StandardNames.a.f2762E);
    }

    /* JADX INFO: renamed from: M1 */
    public final void m34468M1(TypeParameterDescriptor typeParameterDescriptor, StringBuilder sb, boolean z9) {
        if (z9) {
            sb.append(m34470N0());
        }
        if (m34447D0()) {
            sb.append("/*");
            sb.append(typeParameterDescriptor.mo6909f());
            sb.append("*/ ");
        }
        m34553q1(sb, typeParameterDescriptor.mo6907D(), "reified");
        String label = typeParameterDescriptor.mo6911n().getLabel();
        boolean z10 = true;
        m34553q1(sb, label.length() > 0, label);
        m34439U0(this, sb, typeParameterDescriptor, null, 2, null);
        m34555r1(typeParameterDescriptor, sb, z9);
        int size = typeParameterDescriptor.getUpperBounds().size();
        if ((size > 1 && !z9) || size == 1) {
            KotlinType2 next = typeParameterDescriptor.getUpperBounds().iterator().next();
            if (!KotlinBuiltIns.m3942j0(next)) {
                sb.append(" : ");
                Intrinsics3.m34264d(next);
                sb.append(mo34408w(next));
            }
        } else if (z9) {
            for (KotlinType2 kotlinType2 : typeParameterDescriptor.getUpperBounds()) {
                if (!KotlinBuiltIns.m3942j0(kotlinType2)) {
                    if (z10) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    Intrinsics3.m34264d(kotlinType2);
                    sb.append(mo34408w(kotlinType2));
                    z10 = false;
                }
            }
        }
        if (z9) {
            sb.append(m34459J0());
        }
    }

    /* JADX INFO: renamed from: N */
    public final String m34469N(String str) {
        return m34568y0().escape(str);
    }

    /* JADX INFO: renamed from: N0 */
    public final String m34470N0() {
        return m34469N("<");
    }

    /* JADX INFO: renamed from: N1 */
    public final void m34471N1(StringBuilder sb, List<? extends TypeParameterDescriptor> list) {
        Iterator<? extends TypeParameterDescriptor> it = list.iterator();
        while (it.hasNext()) {
            m34468M1(it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public boolean m34472O() {
        return this.f37043l.m34635r();
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m34473O0(CallableMemberDescriptor callableMemberDescriptor) {
        return !callableMemberDescriptor.mo1441e().isEmpty();
    }

    /* JADX INFO: renamed from: O1 */
    public final void m34474O1(List<? extends TypeParameterDescriptor> list, StringBuilder sb, boolean z9) {
        if (!m34457I0() && (!list.isEmpty())) {
            sb.append(m34470N0());
            m34471N1(sb, list);
            sb.append(m34459J0());
            if (z9) {
                sb.append(" ");
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public boolean m34475P() {
        return this.f37043l.m34636s();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m34476P0(StringBuilder sb, SpecialTypes3 specialTypes3) {
        DescriptorRenderer9 descriptorRenderer9M34568y0 = m34568y0();
        DescriptorRenderer9 descriptorRenderer9 = DescriptorRenderer9.HTML;
        if (descriptorRenderer9M34568y0 == descriptorRenderer9) {
            sb.append("<font color=\"808080\"><i>");
        }
        sb.append(" /* = ");
        m34559t1(sb, specialTypes3.m374S());
        sb.append(" */");
        if (m34568y0() == descriptorRenderer9) {
            sb.append("</i></font>");
        }
    }

    /* JADX INFO: renamed from: P1 */
    public final void m34477P1(VariableDescriptor variableDescriptor, StringBuilder sb, boolean z9) {
        if (z9 || !(variableDescriptor instanceof ValueParameterDescriptor)) {
            sb.append(m34536k1(variableDescriptor.mo1440c0() ? "var" : "val"));
            sb.append(" ");
        }
    }

    /* JADX INFO: renamed from: Q */
    public Function1<AnnotationDescriptor, Boolean> m34478Q() {
        return this.f37043l.m34637t();
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m34479Q0(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder sb) {
        m34542m1(propertyAccessorDescriptor, sb);
    }

    /* JADX INFO: renamed from: R */
    public boolean m34480R() {
        return this.f37043l.m34638u();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX INFO: renamed from: R0 */
    public final void m34481R0(FunctionDescriptor functionDescriptor, StringBuilder sb) {
        boolean z9;
        boolean z10 = false;
        if (functionDescriptor.isOperator()) {
            Collection<? extends FunctionDescriptor> collectionMo1441e = functionDescriptor.mo1441e();
            Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
            if (!collectionMo1441e.isEmpty()) {
                Iterator<T> it = collectionMo1441e.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((FunctionDescriptor) it.next()).isOperator()) {
                            if (!m34475P()) {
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
            Collection<? extends FunctionDescriptor> collectionMo1441e2 = functionDescriptor.mo1441e();
            Intrinsics3.m34266f(collectionMo1441e2, "getOverriddenDescriptors(...)");
            if (collectionMo1441e2.isEmpty()) {
                z10 = true;
            } else {
                Iterator<T> it2 = collectionMo1441e2.iterator();
                while (it2.hasNext()) {
                    if (((FunctionDescriptor) it2.next()).isInfix()) {
                        if (m34475P()) {
                            break;
                        }
                    }
                }
                z10 = true;
            }
        }
        m34553q1(sb, functionDescriptor.mo4447M(), "tailrec");
        m34454G1(functionDescriptor, sb);
        m34553q1(sb, functionDescriptor.isInline(), "inline");
        m34553q1(sb, z10, "infix");
        m34553q1(sb, z9, "operator");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX INFO: renamed from: R1 */
    public final void m34482R1(ValueParameterDescriptor valueParameterDescriptor, boolean z9, StringBuilder sb, boolean z10) {
        boolean z11;
        if (z10) {
            sb.append(m34536k1("value-parameter"));
            sb.append(" ");
        }
        if (m34447D0()) {
            sb.append("/*");
            sb.append(valueParameterDescriptor.mo6936f());
            sb.append("*/ ");
        }
        m34439U0(this, sb, valueParameterDescriptor, null, 2, null);
        m34553q1(sb, valueParameterDescriptor.mo6934W(), "crossinline");
        m34553q1(sb, valueParameterDescriptor.mo6933U(), "noinline");
        if (m34556s0()) {
            CallableDescriptor callableDescriptorMo1427b = valueParameterDescriptor.mo1427b();
            ClassConstructorDescriptor classConstructorDescriptor = callableDescriptorMo1427b instanceof ClassConstructorDescriptor ? (ClassConstructorDescriptor) callableDescriptorMo1427b : null;
            if (classConstructorDescriptor != null) {
                z11 = classConstructorDescriptor.mo6938y();
            }
        }
        boolean z12 = z11;
        if (z12) {
            m34553q1(sb, m34472O(), "actual");
        }
        m34488T1(valueParameterDescriptor, z9, sb, z10, z12);
        if (m34489U() != null) {
            if (mo34543n() ? valueParameterDescriptor.mo6937m0() : DescriptorUtils2.m37630c(valueParameterDescriptor)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" = ");
                Function1<ValueParameterDescriptor, String> function1M34489U = m34489U();
                Intrinsics3.m34264d(function1M34489U);
                sb2.append(function1M34489U.invoke(valueParameterDescriptor));
                sb.append(sb2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public boolean m34483S() {
        return this.f37043l.m34639v();
    }

    /* JADX INFO: renamed from: S0 */
    public final List<String> m34484S0(AnnotationDescriptor annotationDescriptor) {
        ClassConstructorDescriptor classConstructorDescriptorMo4424N;
        List<ValueParameterDescriptor> listMo1444i;
        Map<Name2, AbstractC9874g<?>> mapMo7208a = annotationDescriptor.mo7208a();
        List listM28624m = null;
        ClassDescriptor classDescriptorM37636i = m34550p0() ? DescriptorUtils2.m37636i(annotationDescriptor) : null;
        if (classDescriptorM37636i != null && (classConstructorDescriptorMo4424N = classDescriptorM37636i.mo4424N()) != null && (listMo1444i = classConstructorDescriptorMo4424N.mo1444i()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo1444i) {
                if (((ValueParameterDescriptor) obj).mo6937m0()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ValueParameterDescriptor) it.next()).getName());
            }
            listM28624m = arrayList2;
        }
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM28624m) {
            Name2 name2 = (Name2) obj2;
            Intrinsics3.m34264d(name2);
            if (!mapMo7208a.containsKey(name2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Name2) it2.next()).m29900d() + " = ...");
        }
        Set<Map.Entry<Name2, AbstractC9874g<?>>> setEntrySet = mapMo7208a.entrySet();
        ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(setEntrySet, 10));
        Iterator<T> it3 = setEntrySet.iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            Name2 name3 = (Name2) entry.getKey();
            AbstractC9874g<?> abstractC9874g = (AbstractC9874g) entry.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(name3.m29900d());
            sb.append(" = ");
            sb.append(!listM28624m.contains(name3) ? m34506a1(abstractC9874g) : "...");
            arrayList5.add(sb.toString());
        }
        return _Collections.m28183Q0(_Collections.m28174H0(arrayList4, arrayList5));
    }

    /* JADX INFO: renamed from: S1 */
    public final void m34485S1(Collection<? extends ValueParameterDescriptor> collection, boolean z9, StringBuilder sb) {
        boolean zM34499X1 = m34499X1(z9);
        int size = collection.size();
        m34445C0().mo34424b(size, sb);
        int i10 = 0;
        for (ValueParameterDescriptor valueParameterDescriptor : collection) {
            m34445C0().mo34423a(valueParameterDescriptor, i10, size, sb);
            m34482R1(valueParameterDescriptor, zM34499X1, sb, false);
            m34445C0().mo34425c(valueParameterDescriptor, i10, size, sb);
            i10++;
        }
        m34445C0().mo34426d(size, sb);
    }

    /* JADX INFO: renamed from: T */
    public ClassifierNamePolicy m34486T() {
        return this.f37043l.m34640w();
    }

    /* JADX INFO: renamed from: T0 */
    public final void m34487T0(StringBuilder sb, Annotations2 annotations2, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (m34514d0().contains(DescriptorRenderer3.ANNOTATIONS)) {
            Set<FqName> setMo34540m = annotations2 instanceof KotlinType2 ? mo34540m() : m34494W();
            Function1<AnnotationDescriptor, Boolean> function1M34478Q = m34478Q();
            for (AnnotationDescriptor annotationDescriptor : annotations2.getAnnotations()) {
                if (!_Collections.m28197b0(setMo34540m, annotationDescriptor.mo7209d()) && !m34467M0(annotationDescriptor) && (function1M34478Q == null || function1M34478Q.invoke(annotationDescriptor).booleanValue())) {
                    sb.append(mo34404r(annotationDescriptor, annotationUseSiteTarget));
                    if (m34491V()) {
                        sb.append('\n');
                        Intrinsics3.m34266f(sb, "append(...)");
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: T1 */
    public final void m34488T1(VariableDescriptor variableDescriptor, boolean z9, StringBuilder sb, boolean z10, boolean z11) {
        KotlinType2 type = variableDescriptor.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        ValueParameterDescriptor valueParameterDescriptor = variableDescriptor instanceof ValueParameterDescriptor ? (ValueParameterDescriptor) variableDescriptor : null;
        KotlinType2 kotlinType2Mo6935d0 = valueParameterDescriptor != null ? valueParameterDescriptor.mo6935d0() : null;
        KotlinType2 kotlinType2 = kotlinType2Mo6935d0 == null ? type : kotlinType2Mo6935d0;
        m34553q1(sb, kotlinType2Mo6935d0 != null, "vararg");
        if (z11 || (z10 && !m34566x0())) {
            m34477P1(variableDescriptor, sb, z11);
        }
        if (z9) {
            m34555r1(variableDescriptor, sb, z10);
            sb.append(": ");
        }
        sb.append(mo34408w(kotlinType2));
        m34533j1(variableDescriptor, sb);
        if (!m34447D0() || kotlinType2Mo6935d0 == null) {
            return;
        }
        sb.append(" /*");
        sb.append(mo34408w(type));
        sb.append("*/");
    }

    /* JADX INFO: renamed from: U */
    public Function1<ValueParameterDescriptor, String> m34489U() {
        return this.f37043l.m34641x();
    }

    /* JADX INFO: renamed from: U1 */
    public final boolean m34490U1(DescriptorVisibility2 descriptorVisibility2, StringBuilder sb) {
        if (!m34514d0().contains(DescriptorRenderer3.VISIBILITY)) {
            return false;
        }
        if (m34517e0()) {
            descriptorVisibility2 = descriptorVisibility2.mo6958f();
        }
        if (!m34554r0() && Intrinsics3.m34262b(descriptorVisibility2, DescriptorVisibilities.f5896l)) {
            return false;
        }
        sb.append(m34536k1(descriptorVisibility2.mo6957c()));
        sb.append(" ");
        return true;
    }

    /* JADX INFO: renamed from: V */
    public boolean m34491V() {
        return this.f37043l.m34642y();
    }

    /* JADX INFO: renamed from: V0 */
    public final void m34492V0(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, StringBuilder sb) {
        List<TypeParameterDescriptor> listMo4440t = classifierDescriptorWithTypeParameters.mo4440t();
        Intrinsics3.m34266f(listMo4440t, "getDeclaredTypeParameters(...)");
        List<TypeParameterDescriptor> parameters = classifierDescriptorWithTypeParameters.mo4437h().getParameters();
        Intrinsics3.m34266f(parameters, "getParameters(...)");
        if (m34447D0() && classifierDescriptorWithTypeParameters.mo4423K() && parameters.size() > listMo4440t.size()) {
            sb.append(" /*captured type parameters: ");
            m34471N1(sb, parameters.subList(listMo4440t.size(), parameters.size()));
            sb.append("*/");
        }
    }

    /* JADX INFO: renamed from: V1 */
    public final void m34493V1(List<? extends TypeParameterDescriptor> list, StringBuilder sb) throws IOException {
        if (m34457I0()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        for (TypeParameterDescriptor typeParameterDescriptor : list) {
            List<KotlinType2> upperBounds = typeParameterDescriptor.getUpperBounds();
            Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
            for (KotlinType2 kotlinType2 : _Collections.m28201d0(upperBounds, 1)) {
                StringBuilder sb2 = new StringBuilder();
                Name2 name = typeParameterDescriptor.getName();
                Intrinsics3.m34266f(name, "getName(...)");
                sb2.append(mo34407v(name, false));
                sb2.append(" : ");
                Intrinsics3.m34264d(kotlinType2);
                sb2.append(mo34408w(kotlinType2));
                arrayList.add(sb2.toString());
            }
        }
        if (!arrayList.isEmpty()) {
            sb.append(" ");
            sb.append(m34536k1("where"));
            sb.append(" ");
            _Collections.m28220r0(arrayList, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        }
    }

    /* JADX INFO: renamed from: W */
    public Set<FqName> m34494W() {
        return this.f37043l.m34643z();
    }

    /* JADX INFO: renamed from: W0 */
    public final void m34495W0(ClassDescriptor classDescriptor, StringBuilder sb) throws IOException {
        ClassConstructorDescriptor classConstructorDescriptorMo4424N;
        boolean z9 = classDescriptor.mo4438j() == ClassKind.ENUM_ENTRY;
        if (!m34566x0()) {
            m34439U0(this, sb, classDescriptor, null, 2, null);
            List<ReceiverParameterDescriptor> listMo6913D0 = classDescriptor.mo6913D0();
            Intrinsics3.m34266f(listMo6913D0, "getContextReceivers(...)");
            m34512c1(listMo6913D0, sb);
            if (!z9) {
                DescriptorVisibility2 visibility = classDescriptor.getVisibility();
                Intrinsics3.m34266f(visibility, "getVisibility(...)");
                m34490U1(visibility, sb);
            }
            if ((classDescriptor.mo4438j() != ClassKind.INTERFACE || classDescriptor.mo1448k() != Modality.ABSTRACT) && (!classDescriptor.mo4438j().isSingleton() || classDescriptor.mo1448k() != Modality.FINAL)) {
                Modality modalityMo1448k = classDescriptor.mo1448k();
                Intrinsics3.m34266f(modalityMo1448k, "getModality(...)");
                m34548o1(modalityMo1448k, sb, m34465L0(classDescriptor));
            }
            m34542m1(classDescriptor, sb);
            m34553q1(sb, m34514d0().contains(DescriptorRenderer3.INNER) && classDescriptor.mo4423K(), "inner");
            m34553q1(sb, m34514d0().contains(DescriptorRenderer3.DATA) && classDescriptor.mo4421E0(), "data");
            m34553q1(sb, m34514d0().contains(DescriptorRenderer3.INLINE) && classDescriptor.isInline(), "inline");
            m34553q1(sb, m34514d0().contains(DescriptorRenderer3.VALUE) && classDescriptor.mo4422I(), "value");
            m34553q1(sb, m34514d0().contains(DescriptorRenderer3.FUN) && classDescriptor.mo4420B(), "fun");
            m34498X0(classDescriptor, sb);
        }
        if (DescriptorUtils.m35202x(classDescriptor)) {
            m34503Z0(classDescriptor, sb);
        } else {
            if (!m34566x0()) {
                m34450E1(sb);
            }
            m34555r1(classDescriptor, sb, true);
        }
        if (z9) {
            return;
        }
        List<TypeParameterDescriptor> listMo4440t = classDescriptor.mo4440t();
        Intrinsics3.m34266f(listMo4440t, "getDeclaredTypeParameters(...)");
        m34474O1(listMo4440t, sb, false);
        m34492V0(classDescriptor, sb);
        if (!classDescriptor.mo4438j().isSingleton() && m34483S() && (classConstructorDescriptorMo4424N = classDescriptor.mo4424N()) != null) {
            sb.append(" ");
            m34439U0(this, sb, classConstructorDescriptorMo4424N, null, 2, null);
            DescriptorVisibility2 visibility2 = classConstructorDescriptorMo4424N.getVisibility();
            Intrinsics3.m34266f(visibility2, "getVisibility(...)");
            m34490U1(visibility2, sb);
            sb.append(m34536k1("constructor"));
            List<ValueParameterDescriptor> listMo1444i = classConstructorDescriptorMo4424N.mo1444i();
            Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
            m34485S1(listMo1444i, classConstructorDescriptorMo4424N.mo1435E(), sb);
        }
        m34452F1(classDescriptor, sb);
        m34493V1(listMo4440t, sb);
    }

    /* JADX INFO: renamed from: W1 */
    public final boolean m34496W1(KotlinType2 kotlinType2) {
        if (functionTypes.m3914p(kotlinType2)) {
            List<TypeProjection> listMo251H0 = kotlinType2.mo251H0();
            if (!(listMo251H0 instanceof Collection) || !listMo251H0.isEmpty()) {
                Iterator<T> it = listMo251H0.iterator();
                while (it.hasNext()) {
                    if (((TypeProjection) it.next()).mo345b()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public final DescriptorRendererImpl m34497X() {
        return (DescriptorRendererImpl) this.f37044m.getValue();
    }

    /* JADX INFO: renamed from: X0 */
    public final void m34498X0(ClassDescriptor classDescriptor, StringBuilder sb) {
        sb.append(m34536k1(DescriptorRenderer2.f37020a.m34421a(classDescriptor)));
    }

    /* JADX INFO: renamed from: X1 */
    public final boolean m34499X1(boolean z9) {
        int i10 = b.f37048b[m34526h0().ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!z9) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m34500Y() {
        return this.f37043l.m34594A();
    }

    /* JADX INFO: renamed from: Y0 */
    public String m34501Y0(ClassifierDescriptor klass) {
        Intrinsics3.m34267g(klass, "klass");
        return ErrorUtils.m1471m(klass) ? klass.mo4437h().toString() : m34486T().mo34399a(klass, this);
    }

    /* JADX INFO: renamed from: Z */
    public boolean m34502Z() {
        return this.f37043l.m34595B();
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m34503Z0(DeclarationDescriptor declarationDescriptor, StringBuilder sb) {
        if (m34541m0()) {
            if (m34566x0()) {
                sb.append("companion object");
            }
            m34450E1(sb);
            DeclarationDescriptor declarationDescriptorMo1427b = declarationDescriptor.mo1427b();
            if (declarationDescriptorMo1427b != null) {
                sb.append("of ");
                Name2 name = declarationDescriptorMo1427b.getName();
                Intrinsics3.m34266f(name, "getName(...)");
                sb.append(mo34407v(name, false));
            }
        }
        if (m34447D0() || !Intrinsics3.m34262b(declarationDescriptor.getName(), SpecialNames.f33777d)) {
            if (!m34566x0()) {
                m34450E1(sb);
            }
            Name2 name2 = declarationDescriptor.getName();
            Intrinsics3.m34266f(name2, "getName(...)");
            sb.append(mo34407v(name2, true));
        }
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: a */
    public void mo34504a(DescriptorRenderer7 descriptorRenderer7) {
        Intrinsics3.m34267g(descriptorRenderer7, "<set-?>");
        this.f37043l.mo34504a(descriptorRenderer7);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m34505a0() {
        return this.f37043l.m34596C();
    }

    /* JADX INFO: renamed from: a1 */
    public final String m34506a1(AbstractC9874g<?> abstractC9874g) {
        Function1<AbstractC9874g<?>, String> function1M34606M = this.f37043l.m34606M();
        if (function1M34606M != null) {
            return function1M34606M.invoke(abstractC9874g);
        }
        if (abstractC9874g instanceof C9869b) {
            List<? extends AbstractC9874g<?>> listMo36799b = ((C9869b) abstractC9874g).mo36799b();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listMo36799b.iterator();
            while (it.hasNext()) {
                String strM34506a1 = m34506a1((AbstractC9874g) it.next());
                if (strM34506a1 != null) {
                    arrayList.add(strM34506a1);
                }
            }
            return _Collections.m28223u0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (abstractC9874g instanceof C9868a) {
            return Strings2.m9065s0(DescriptorRenderer2.m34402s(this, ((C9868a) abstractC9874g).mo36799b(), null, 2, null), "@");
        }
        if (!(abstractC9874g instanceof C9884q)) {
            return abstractC9874g.toString();
        }
        C9884q.b bVarMo36799b = ((C9884q) abstractC9874g).mo36799b();
        if (bVarMo36799b instanceof C9884q.b.a) {
            return ((C9884q.b.a) bVarMo36799b).m36829a() + "::class";
        }
        if (!(bVarMo36799b instanceof C9884q.b.C11671b)) {
            throw new NoWhenBranchMatchedException();
        }
        C9884q.b.C11671b c11671b = (C9884q.b.C11671b) bVarMo36799b;
        String strM29865b = c11671b.m36831b().m29854b().m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        for (int i10 = 0; i10 < c11671b.m36830a(); i10++) {
            strM29865b = "kotlin.Array<" + strM29865b + '>';
        }
        return strM29865b + "::class";
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: b */
    public void mo34507b(Set<FqName> set) {
        Intrinsics3.m34267g(set, "<set-?>");
        this.f37043l.mo34507b(set);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m34508b0() {
        return this.f37043l.m34597D();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    /* JADX INFO: renamed from: b1 */
    public final void m34509b1(ConstructorDescriptor constructorDescriptor, StringBuilder sb) throws IOException {
        boolean z9;
        ClassConstructorDescriptor classConstructorDescriptorMo4424N;
        m34439U0(this, sb, constructorDescriptor, null, 2, null);
        if (this.f37043l.m34613T() || constructorDescriptor.mo6939z().mo1448k() != Modality.SEALED) {
            DescriptorVisibility2 visibility = constructorDescriptor.getVisibility();
            Intrinsics3.m34266f(visibility, "getVisibility(...)");
            if (m34490U1(visibility, sb)) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        m34539l1(constructorDescriptor, sb);
        boolean z10 = m34547o0() || !constructorDescriptor.mo6938y() || z9;
        if (z10) {
            sb.append(m34536k1("constructor"));
        }
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo1427b = constructorDescriptor.mo1427b();
        Intrinsics3.m34266f(classifierDescriptorWithTypeParametersMo1427b, "getContainingDeclaration(...)");
        if (m34562v0()) {
            if (z10) {
                sb.append(" ");
            }
            m34555r1(classifierDescriptorWithTypeParametersMo1427b, sb, true);
            List<TypeParameterDescriptor> typeParameters = constructorDescriptor.getTypeParameters();
            Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
            m34474O1(typeParameters, sb, false);
        }
        List<ValueParameterDescriptor> listMo1444i = constructorDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        m34485S1(listMo1444i, constructorDescriptor.mo1435E(), sb);
        if (m34544n0() && !constructorDescriptor.mo6938y() && (classifierDescriptorWithTypeParametersMo1427b instanceof ClassDescriptor) && (classConstructorDescriptorMo4424N = ((ClassDescriptor) classifierDescriptorWithTypeParametersMo1427b).mo4424N()) != null) {
            List<ValueParameterDescriptor> listMo1444i2 = classConstructorDescriptorMo4424N.mo1444i();
            Intrinsics3.m34266f(listMo1444i2, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo1444i2) {
                ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) obj;
                if (!valueParameterDescriptor.mo6937m0() && valueParameterDescriptor.mo6935d0() == null) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append(" : ");
                sb.append(m34536k1("this"));
                sb.append(_Collections.m28223u0(arrayList, ", ", "(", ")", 0, null, e.f37052e, 24, null));
            }
        }
        if (m34562v0()) {
            List<TypeParameterDescriptor> typeParameters2 = constructorDescriptor.getTypeParameters();
            Intrinsics3.m34266f(typeParameters2, "getTypeParameters(...)");
            m34493V1(typeParameters2, sb);
        }
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: c */
    public void mo34510c(boolean z9) {
        this.f37043l.mo34510c(z9);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m34511c0() {
        return this.f37043l.m34598E();
    }

    /* JADX INFO: renamed from: c1 */
    public final void m34512c1(List<? extends ReceiverParameterDescriptor> list, StringBuilder sb) {
        if (!list.isEmpty()) {
            sb.append("context(");
            int i10 = 0;
            for (ReceiverParameterDescriptor receiverParameterDescriptor : list) {
                int i11 = i10 + 1;
                m34487T0(sb, receiverParameterDescriptor, AnnotationUseSiteTarget.RECEIVER);
                KotlinType2 type = receiverParameterDescriptor.getType();
                Intrinsics3.m34266f(type, "getType(...)");
                sb.append(m34521f1(type));
                if (i10 == Collections4.m28626o(list)) {
                    sb.append(") ");
                } else {
                    sb.append(", ");
                }
                i10 = i11;
            }
        }
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: d */
    public void mo34513d(Set<? extends DescriptorRenderer3> set) {
        Intrinsics3.m34267g(set, "<set-?>");
        this.f37043l.mo34513d(set);
    }

    /* JADX INFO: renamed from: d0 */
    public Set<DescriptorRenderer3> m34514d0() {
        return this.f37043l.m34599F();
    }

    /* JADX INFO: renamed from: d1 */
    public final void m34515d1(StringBuilder sb, KotlinType2 kotlinType2) {
        m34439U0(this, sb, kotlinType2, null, 2, null);
        SpecialTypes4 specialTypes4 = kotlinType2 instanceof SpecialTypes4 ? (SpecialTypes4) kotlinType2 : null;
        KotlinType4 kotlinType4M522V0 = specialTypes4 != null ? specialTypes4.m522V0() : null;
        if (KotlinType3.m314a(kotlinType2)) {
            if (TypeUtils2.m3314u(kotlinType2) && m34532j0()) {
                sb.append(m34518e1(ErrorUtils.f890a.m1483p(kotlinType2)));
            } else {
                if (!(kotlinType2 instanceof ErrorType) || m34511c0()) {
                    sb.append(kotlinType2.mo253J0().toString());
                } else {
                    sb.append(((ErrorType) kotlinType2).m1462S0());
                }
                sb.append(m34458I1(kotlinType2.mo251H0()));
            }
        } else if (kotlinType2 instanceof StubTypes) {
            sb.append(((StubTypes) kotlinType2).m412S0().toString());
        } else if (kotlinType4M522V0 instanceof StubTypes) {
            sb.append(((StubTypes) kotlinType4M522V0).m412S0().toString());
        } else {
            m34437L1(this, sb, kotlinType2, null, 2, null);
        }
        if (kotlinType2.mo254K0()) {
            sb.append(CallerData.f14938NA);
        }
        if (SpecialTypes2.m335c(kotlinType2)) {
            sb.append(" & Any");
        }
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: e */
    public void mo34516e(boolean z9) {
        this.f37043l.mo34516e(z9);
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m34517e0() {
        return this.f37043l.m34600G();
    }

    /* JADX INFO: renamed from: e1 */
    public final String m34518e1(String str) {
        int i10 = b.f37047a[m34568y0().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: f */
    public boolean mo34519f() {
        return this.f37043l.mo34519f();
    }

    /* JADX INFO: renamed from: f0 */
    public final DescriptorRendererOptionsImpl m34520f0() {
        return this.f37043l;
    }

    /* JADX INFO: renamed from: f1 */
    public final String m34521f1(KotlinType2 kotlinType2) {
        String strMo34408w = mo34408w(kotlinType2);
        if ((!m34496W1(kotlinType2) || TypeUtils.m580l(kotlinType2)) && !(kotlinType2 instanceof SpecialTypes4)) {
            return strMo34408w;
        }
        return CoreConstants.LEFT_PARENTHESIS_CHAR + strMo34408w + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: g */
    public void mo34522g(boolean z9) {
        this.f37043l.mo34522g(z9);
    }

    /* JADX INFO: renamed from: g0 */
    public DescriptorRenderer6 m34523g0() {
        return this.f37043l.m34601H();
    }

    /* JADX INFO: renamed from: g1 */
    public final String m34524g1(List<Name2> list) {
        return m34469N(RenderingUtils.m34650c(list));
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: h */
    public void mo34525h(boolean z9) {
        this.f37043l.mo34525h(z9);
    }

    /* JADX INFO: renamed from: h0 */
    public DescriptorRenderer7 m34526h0() {
        return this.f37043l.m34602I();
    }

    /* JADX INFO: renamed from: h1 */
    public final void m34527h1(FunctionDescriptor functionDescriptor, StringBuilder sb) throws IOException {
        if (!m34566x0()) {
            if (!m34564w0()) {
                m34439U0(this, sb, functionDescriptor, null, 2, null);
                List<ReceiverParameterDescriptor> listMo1447j0 = functionDescriptor.mo1447j0();
                Intrinsics3.m34266f(listMo1447j0, "getContextReceiverParameters(...)");
                m34512c1(listMo1447j0, sb);
                DescriptorVisibility2 visibility = functionDescriptor.getVisibility();
                Intrinsics3.m34266f(visibility, "getVisibility(...)");
                m34490U1(visibility, sb);
                m34551p1(functionDescriptor, sb);
                if (m34500Y()) {
                    m34542m1(functionDescriptor, sb);
                }
                m34561u1(functionDescriptor, sb);
                if (m34500Y()) {
                    m34481R0(functionDescriptor, sb);
                } else {
                    m34454G1(functionDescriptor, sb);
                }
                m34539l1(functionDescriptor, sb);
                if (m34447D0()) {
                    if (functionDescriptor.mo6994q0()) {
                        sb.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (functionDescriptor.mo6995w0()) {
                        sb.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb.append(m34536k1("fun"));
            sb.append(" ");
            List<TypeParameterDescriptor> typeParameters = functionDescriptor.getTypeParameters();
            Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
            m34474O1(typeParameters, sb, true);
            m34444B1(functionDescriptor, sb);
        }
        m34555r1(functionDescriptor, sb, true);
        List<ValueParameterDescriptor> listMo1444i = functionDescriptor.mo1444i();
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        m34485S1(listMo1444i, functionDescriptor.mo1435E(), sb);
        m34446C1(functionDescriptor, sb);
        KotlinType2 returnType = functionDescriptor.getReturnType();
        if (!m34453G0() && (m34443B0() || returnType == null || !KotlinBuiltIns.m3923C0(returnType))) {
            sb.append(": ");
            sb.append(returnType == null ? "[NULL]" : mo34408w(returnType));
        }
        List<TypeParameterDescriptor> typeParameters2 = functionDescriptor.getTypeParameters();
        Intrinsics3.m34266f(typeParameters2, "getTypeParameters(...)");
        m34493V1(typeParameters2, sb);
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: i */
    public void mo34528i(boolean z9) {
        this.f37043l.mo34528i(z9);
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m34529i0() {
        return this.f37043l.m34603J();
    }

    /* JADX INFO: renamed from: i1 */
    public final void m34530i1(StringBuilder sb, KotlinType2 kotlinType2) {
        Name2 name2M3902d;
        int length = sb.length();
        m34439U0(m34497X(), sb, kotlinType2, null, 2, null);
        boolean z9 = sb.length() != length;
        KotlinType2 kotlinType2M3909k = functionTypes.m3909k(kotlinType2);
        List<KotlinType2> listM3903e = functionTypes.m3903e(kotlinType2);
        if (!listM3903e.isEmpty()) {
            sb.append("context(");
            Iterator<KotlinType2> it = listM3903e.subList(0, Collections4.m28626o(listM3903e)).iterator();
            while (it.hasNext()) {
                m34557s1(sb, it.next());
                sb.append(", ");
            }
            m34557s1(sb, (KotlinType2) _Collections.m28225w0(listM3903e));
            sb.append(") ");
        }
        boolean zM3916r = functionTypes.m3916r(kotlinType2);
        boolean zMo254K0 = kotlinType2.mo254K0();
        boolean z10 = zMo254K0 || (z9 && kotlinType2M3909k != null);
        if (z10) {
            if (zM3916r) {
                sb.insert(length, CoreConstants.LEFT_PARENTHESIS_CHAR);
            } else {
                if (z9) {
                    CharJVM.m8844c(_Strings.m8828k1(sb));
                    if (sb.charAt(Strings2.m9032W(sb) - 1) != ')') {
                        sb.insert(Strings2.m9032W(sb), "()");
                    }
                }
                sb.append("(");
            }
        }
        m34553q1(sb, zM3916r, "suspend");
        if (kotlinType2M3909k != null) {
            boolean z11 = (m34496W1(kotlinType2M3909k) && !kotlinType2M3909k.mo254K0()) || m34462K0(kotlinType2M3909k) || (kotlinType2M3909k instanceof SpecialTypes4);
            if (z11) {
                sb.append("(");
            }
            m34557s1(sb, kotlinType2M3909k);
            if (z11) {
                sb.append(")");
            }
            sb.append(".");
        }
        sb.append("(");
        if (!functionTypes.m3912n(kotlinType2) || kotlinType2.mo251H0().size() > 1) {
            int i10 = 0;
            for (TypeProjection typeProjection : functionTypes.m3911m(kotlinType2)) {
                int i11 = i10 + 1;
                if (i10 > 0) {
                    sb.append(", ");
                }
                if (m34529i0()) {
                    KotlinType2 type = typeProjection.getType();
                    Intrinsics3.m34266f(type, "getType(...)");
                    name2M3902d = functionTypes.m3902d(type);
                } else {
                    name2M3902d = null;
                }
                if (name2M3902d != null) {
                    sb.append(mo34407v(name2M3902d, false));
                    sb.append(": ");
                }
                sb.append(mo34409x(typeProjection));
                i10 = i11;
            }
        } else {
            sb.append("???");
        }
        sb.append(") ");
        sb.append(m34466M());
        sb.append(" ");
        m34557s1(sb, functionTypes.m3910l(kotlinType2));
        if (z10) {
            sb.append(")");
        }
        if (zMo254K0) {
            sb.append(CallerData.f14938NA);
        }
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: j */
    public void mo34531j(boolean z9) {
        this.f37043l.mo34531j(z9);
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m34532j0() {
        return this.f37043l.m34604K();
    }

    /* JADX INFO: renamed from: j1 */
    public final void m34533j1(VariableDescriptor variableDescriptor, StringBuilder sb) {
        AbstractC9874g<?> abstractC9874gMo1438T;
        String strM34506a1;
        if (!m34508b0() || (abstractC9874gMo1438T = variableDescriptor.mo1438T()) == null || (strM34506a1 = m34506a1(abstractC9874gMo1438T)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(m34469N(strM34506a1));
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: k */
    public void mo34534k(DescriptorRenderer9 descriptorRenderer9) {
        Intrinsics3.m34267g(descriptorRenderer9, "<set-?>");
        this.f37043l.mo34534k(descriptorRenderer9);
    }

    /* JADX INFO: renamed from: k0 */
    public DescriptorRenderer8 m34535k0() {
        return this.f37043l.m34605L();
    }

    /* JADX INFO: renamed from: k1 */
    public final String m34536k1(String str) {
        int i10 = b.f37047a[m34568y0().ordinal()];
        if (i10 == 1) {
            return str;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (m34480R()) {
            return str;
        }
        return "<b>" + str + "</b>";
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: l */
    public void mo34537l(ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics3.m34267g(classifierNamePolicy, "<set-?>");
        this.f37043l.mo34537l(classifierNamePolicy);
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m34538l0() {
        return this.f37043l.m34607N();
    }

    /* JADX INFO: renamed from: l1 */
    public final void m34539l1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (m34514d0().contains(DescriptorRenderer3.MEMBER_KIND) && m34447D0() && callableMemberDescriptor.mo1446j() != CallableMemberDescriptor.a.DECLARATION) {
            sb.append("/*");
            sb.append(capitalizeDecapitalize.m6482f(callableMemberDescriptor.mo1446j().name()));
            sb.append("*/ ");
        }
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: m */
    public Set<FqName> mo34540m() {
        return this.f37043l.mo34540m();
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m34541m0() {
        return this.f37043l.m34608O();
    }

    /* JADX INFO: renamed from: m1 */
    public final void m34542m1(MemberDescriptor memberDescriptor, StringBuilder sb) {
        m34553q1(sb, memberDescriptor.isExternal(), "external");
        boolean z9 = false;
        m34553q1(sb, m34514d0().contains(DescriptorRenderer3.EXPECT) && memberDescriptor.mo1436J(), "expect");
        if (m34514d0().contains(DescriptorRenderer3.ACTUAL) && memberDescriptor.mo1451y0()) {
            z9 = true;
        }
        m34553q1(sb, z9, "actual");
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: n */
    public boolean mo34543n() {
        return this.f37043l.mo34543n();
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m34544n0() {
        return this.f37043l.m34609P();
    }

    /* JADX INFO: renamed from: n1 */
    public String m34545n1(String message) {
        Intrinsics3.m34267g(message, "message");
        int i10 = b.f37047a[m34568y0().ordinal()];
        if (i10 == 1) {
            return message;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<i>" + message + "</i>";
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: o */
    public DescriptorRenderer mo34546o() {
        return this.f37043l.mo34546o();
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m34547o0() {
        return this.f37043l.m34610Q();
    }

    /* JADX INFO: renamed from: o1 */
    public final void m34548o1(Modality modality, StringBuilder sb, Modality modality2) {
        if (m34552q0() || modality != modality2) {
            m34553q1(sb, m34514d0().contains(DescriptorRenderer3.MODALITY), capitalizeDecapitalize.m6482f(modality.name()));
        }
    }

    @Override // p401l8.DescriptorRenderer4
    /* JADX INFO: renamed from: p */
    public void mo34549p(boolean z9) {
        this.f37043l.mo34549p(z9);
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m34550p0() {
        return this.f37043l.m34611R();
    }

    /* JADX INFO: renamed from: p1 */
    public final void m34551p1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (DescriptorUtils.m35175J(callableMemberDescriptor) && callableMemberDescriptor.mo1448k() == Modality.FINAL) {
            return;
        }
        if (m34523g0() == DescriptorRenderer6.RENDER_OVERRIDE && callableMemberDescriptor.mo1448k() == Modality.OPEN && m34473O0(callableMemberDescriptor)) {
            return;
        }
        Modality modalityMo1448k = callableMemberDescriptor.mo1448k();
        Intrinsics3.m34266f(modalityMo1448k, "getModality(...)");
        m34548o1(modalityMo1448k, sb, m34465L0(callableMemberDescriptor));
    }

    @Override // p401l8.DescriptorRenderer2
    /* JADX INFO: renamed from: q */
    public String mo34403q(DeclarationDescriptor declarationDescriptor) {
        Intrinsics3.m34267g(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb = new StringBuilder();
        declarationDescriptor.mo1432p0(new a(), sb);
        if (m34449E0()) {
            m34461K(sb, declarationDescriptor);
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m34552q0() {
        return this.f37043l.m34612S();
    }

    /* JADX INFO: renamed from: q1 */
    public final void m34553q1(StringBuilder sb, boolean z9, String str) {
        if (z9) {
            sb.append(m34536k1(str));
            sb.append(" ");
        }
    }

    @Override // p401l8.DescriptorRenderer2
    /* JADX INFO: renamed from: r */
    public String mo34404r(AnnotationDescriptor annotation, AnnotationUseSiteTarget annotationUseSiteTarget) throws IOException {
        Intrinsics3.m34267g(annotation, "annotation");
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (annotationUseSiteTarget != null) {
            sb.append(annotationUseSiteTarget.getRenderName() + CoreConstants.COLON_CHAR);
        }
        KotlinType2 type = annotation.getType();
        sb.append(mo34408w(type));
        if (m34502Z()) {
            List<String> listM34484S0 = m34484S0(annotation);
            if (m34505a0() || (!listM34484S0.isEmpty())) {
                _Collections.m28220r0(listM34484S0, sb, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
            }
        }
        if (m34447D0() && (KotlinType3.m314a(type) || (type.mo253J0().mo290r() instanceof NotFoundClasses.b))) {
            sb.append(" /* annotation class not found */");
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m34554r0() {
        return this.f37043l.m34613T();
    }

    /* JADX INFO: renamed from: r1 */
    public final void m34555r1(DeclarationDescriptor declarationDescriptor, StringBuilder sb, boolean z9) {
        Name2 name = declarationDescriptor.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        sb.append(mo34407v(name, z9));
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m34556s0() {
        return this.f37043l.m34614U();
    }

    /* JADX INFO: renamed from: s1 */
    public final void m34557s1(StringBuilder sb, KotlinType2 kotlinType2) {
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        SpecialTypes3 specialTypes3 = kotlinType5Mo296M0 instanceof SpecialTypes3 ? (SpecialTypes3) kotlinType5Mo296M0 : null;
        if (specialTypes3 == null) {
            m34559t1(sb, kotlinType2);
            return;
        }
        if (m34558t0()) {
            m34559t1(sb, specialTypes3.m374S());
            return;
        }
        m34559t1(sb, specialTypes3.m375V0());
        if (m34560u0()) {
            m34476P0(sb, specialTypes3);
        }
    }

    @Override // p401l8.DescriptorRenderer2
    /* JADX INFO: renamed from: t */
    public String mo34405t(String lowerRendered, String upperRendered, KotlinBuiltIns builtIns) {
        Intrinsics3.m34267g(lowerRendered, "lowerRendered");
        Intrinsics3.m34267g(upperRendered, "upperRendered");
        Intrinsics3.m34267g(builtIns, "builtIns");
        if (RenderingUtils.m34653f(lowerRendered, upperRendered)) {
            if (!StringsJVM.m8988K(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return CoreConstants.LEFT_PARENTHESIS_CHAR + lowerRendered + ")!";
        }
        ClassifierNamePolicy classifierNamePolicyM34486T = m34486T();
        ClassDescriptor classDescriptorM3999w = builtIns.m3999w();
        Intrinsics3.m34266f(classDescriptorM3999w, "getCollection(...)");
        String strM9037Y0 = Strings2.m9037Y0(classifierNamePolicyM34486T.mo34399a(classDescriptorM3999w, this), "Collection", null, 2, null);
        String strM34651d = RenderingUtils.m34651d(lowerRendered, strM9037Y0 + "Mutable", upperRendered, strM9037Y0, strM9037Y0 + CoreConstants.LEFT_PARENTHESIS_CHAR + "Mutable" + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        if (strM34651d != null) {
            return strM34651d;
        }
        String strM34651d2 = RenderingUtils.m34651d(lowerRendered, strM9037Y0 + "MutableMap.MutableEntry", upperRendered, strM9037Y0 + "Map.Entry", strM9037Y0 + "(Mutable)Map.(Mutable)Entry");
        if (strM34651d2 != null) {
            return strM34651d2;
        }
        ClassifierNamePolicy classifierNamePolicyM34486T2 = m34486T();
        ClassDescriptor classDescriptorM3986j = builtIns.m3986j();
        Intrinsics3.m34266f(classDescriptorM3986j, "getArray(...)");
        String strM9037Y1 = Strings2.m9037Y0(classifierNamePolicyM34486T2.mo34399a(classDescriptorM3986j, this), "Array", null, 2, null);
        String strM34651d3 = RenderingUtils.m34651d(lowerRendered, strM9037Y1 + m34469N("Array<"), upperRendered, strM9037Y1 + m34469N("Array<out "), strM9037Y1 + m34469N("Array<(out) "));
        if (strM34651d3 != null) {
            return strM34651d3;
        }
        return CoreConstants.LEFT_PARENTHESIS_CHAR + lowerRendered + CallerDataConverter.DEFAULT_RANGE_DELIMITER + upperRendered + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m34558t0() {
        return this.f37043l.m34615V();
    }

    /* JADX INFO: renamed from: t1 */
    public final void m34559t1(StringBuilder sb, KotlinType2 kotlinType2) {
        if ((kotlinType2 instanceof KotlinType6) && mo34543n() && !((KotlinType6) kotlinType2).mo318O0()) {
            sb.append("<Not computed yet>");
            return;
        }
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        if (kotlinType5Mo296M0 instanceof KotlinType) {
            sb.append(((KotlinType) kotlinType5Mo296M0).mo258T0(this, this));
        } else if (kotlinType5Mo296M0 instanceof KotlinType4) {
            m34448D1(sb, (KotlinType4) kotlinType5Mo296M0);
        }
    }

    @Override // p401l8.DescriptorRenderer2
    /* JADX INFO: renamed from: u */
    public String mo34406u(FqNameUnsafe fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        List<Name2> listM29882h = fqName.m29882h();
        Intrinsics3.m34266f(listM29882h, "pathSegments(...)");
        return m34524g1(listM29882h);
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m34560u0() {
        return this.f37043l.m34616W();
    }

    /* JADX INFO: renamed from: u1 */
    public final void m34561u1(CallableMemberDescriptor callableMemberDescriptor, StringBuilder sb) {
        if (m34514d0().contains(DescriptorRenderer3.OVERRIDE) && m34473O0(callableMemberDescriptor) && m34523g0() != DescriptorRenderer6.RENDER_OPEN) {
            m34553q1(sb, true, "override");
            if (m34447D0()) {
                sb.append("/*");
                sb.append(callableMemberDescriptor.mo1441e().size());
                sb.append("*/ ");
            }
        }
    }

    @Override // p401l8.DescriptorRenderer2
    /* JADX INFO: renamed from: v */
    public String mo34407v(Name2 name, boolean z9) {
        Intrinsics3.m34267g(name, "name");
        String strM34469N = m34469N(RenderingUtils.m34649b(name));
        if (!m34480R() || m34568y0() != DescriptorRenderer9.HTML || !z9) {
            return strM34469N;
        }
        return "<b>" + strM34469N + "</b>";
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m34562v0() {
        return this.f37043l.m34617X();
    }

    /* JADX INFO: renamed from: v1 */
    public final void m34563v1(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder sb) {
        m34565w1(packageFragmentDescriptor.mo6879d(), "package-fragment", sb);
        if (mo34543n()) {
            sb.append(" in ");
            m34555r1(packageFragmentDescriptor.mo1427b(), sb, false);
        }
    }

    @Override // p401l8.DescriptorRenderer2
    /* JADX INFO: renamed from: w */
    public String mo34408w(KotlinType2 type) {
        Intrinsics3.m34267g(type, "type");
        StringBuilder sb = new StringBuilder();
        m34557s1(sb, m34570z0().invoke(type));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m34564w0() {
        return this.f37043l.m34618Y();
    }

    /* JADX INFO: renamed from: w1 */
    public final void m34565w1(FqName fqName, String str, StringBuilder sb) {
        sb.append(m34536k1(str));
        FqNameUnsafe fqNameUnsafeM29873j = fqName.m29873j();
        Intrinsics3.m34266f(fqNameUnsafeM29873j, "toUnsafe(...)");
        String strMo34406u = mo34406u(fqNameUnsafeM29873j);
        if (strMo34406u.length() > 0) {
            sb.append(" ");
            sb.append(strMo34406u);
        }
    }

    @Override // p401l8.DescriptorRenderer2
    /* JADX INFO: renamed from: x */
    public String mo34409x(TypeProjection typeProjection) throws IOException {
        Intrinsics3.m34267g(typeProjection, "typeProjection");
        StringBuilder sb = new StringBuilder();
        m34464L(sb, CollectionsJVM.m28616e(typeProjection));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m34566x0() {
        return this.f37043l.m34619Z();
    }

    /* JADX INFO: renamed from: x1 */
    public final void m34567x1(PackageViewDescriptor packageViewDescriptor, StringBuilder sb) {
        m34565w1(packageViewDescriptor.mo6890d(), "package", sb);
        if (mo34543n()) {
            sb.append(" in context of ");
            m34555r1(packageViewDescriptor.mo6891o0(), sb, false);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public DescriptorRenderer9 m34568y0() {
        return this.f37043l.m34620a0();
    }

    /* JADX INFO: renamed from: y1 */
    public final void m34569y1(StringBuilder sb, typeParameterUtils typeparameterutils) {
        typeParameterUtils typeparameterutilsM6895c = typeparameterutils.m6895c();
        if (typeparameterutilsM6895c != null) {
            m34569y1(sb, typeparameterutilsM6895c);
            sb.append(CoreConstants.DOT);
            Name2 name = typeparameterutils.m6894b().getName();
            Intrinsics3.m34266f(name, "getName(...)");
            sb.append(mo34407v(name, false));
        } else {
            TypeConstructor typeConstructorMo4437h = typeparameterutils.m6894b().mo4437h();
            Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
            sb.append(m34460J1(typeConstructorMo4437h));
        }
        sb.append(m34458I1(typeparameterutils.m6893a()));
    }

    /* JADX INFO: renamed from: z0 */
    public Function1<KotlinType2, KotlinType2> m34570z0() {
        return this.f37043l.m34621b0();
    }

    /* JADX INFO: renamed from: z1 */
    public final void m34571z1(PropertyDescriptor2 propertyDescriptor2, StringBuilder sb) throws IOException {
        if (!m34566x0()) {
            if (!m34564w0()) {
                m34442A1(propertyDescriptor2, sb);
                List<ReceiverParameterDescriptor> listMo1447j0 = propertyDescriptor2.mo1447j0();
                Intrinsics3.m34266f(listMo1447j0, "getContextReceiverParameters(...)");
                m34512c1(listMo1447j0, sb);
                DescriptorVisibility2 visibility = propertyDescriptor2.getVisibility();
                Intrinsics3.m34266f(visibility, "getVisibility(...)");
                m34490U1(visibility, sb);
                boolean z9 = false;
                m34553q1(sb, m34514d0().contains(DescriptorRenderer3.CONST) && propertyDescriptor2.isConst(), "const");
                m34542m1(propertyDescriptor2, sb);
                m34551p1(propertyDescriptor2, sb);
                m34561u1(propertyDescriptor2, sb);
                if (m34514d0().contains(DescriptorRenderer3.LATEINIT) && propertyDescriptor2.mo1449k0()) {
                    z9 = true;
                }
                m34553q1(sb, z9, "lateinit");
                m34539l1(propertyDescriptor2, sb);
            }
            m34438Q1(this, propertyDescriptor2, sb, false, 4, null);
            List<TypeParameterDescriptor> typeParameters = propertyDescriptor2.getTypeParameters();
            Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
            m34474O1(typeParameters, sb, true);
            m34444B1(propertyDescriptor2, sb);
        }
        m34555r1(propertyDescriptor2, sb, true);
        sb.append(": ");
        KotlinType2 type = propertyDescriptor2.getType();
        Intrinsics3.m34266f(type, "getType(...)");
        sb.append(mo34408w(type));
        m34446C1(propertyDescriptor2, sb);
        m34533j1(propertyDescriptor2, sb);
        List<TypeParameterDescriptor> typeParameters2 = propertyDescriptor2.getTypeParameters();
        Intrinsics3.m34266f(typeParameters2, "getTypeParameters(...)");
        m34493V1(typeParameters2, sb);
    }
}
