package p401l8;

import ch.qos.logback.core.joran.action.Action;
import p009A8.KotlinType2;
import p009A8.TypeProjection;
import p068G7.KotlinBuiltIns;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.DeclarationDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.AnnotationDescriptor;
import p108K7.AnnotationUseSiteTarget;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Sets2;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: l8.c, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DescriptorRenderer2 {

    /* JADX INFO: renamed from: a */
    public static final k f37020a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorRenderer2 f37021b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorRenderer2 f37022c;

    /* JADX INFO: renamed from: d */
    public static final DescriptorRenderer2 f37023d;

    /* JADX INFO: renamed from: e */
    public static final DescriptorRenderer2 f37024e;

    /* JADX INFO: renamed from: f */
    public static final DescriptorRenderer2 f37025f;

    /* JADX INFO: renamed from: g */
    public static final DescriptorRenderer2 f37026g;

    /* JADX INFO: renamed from: h */
    public static final DescriptorRenderer2 f37027h;

    /* JADX INFO: renamed from: i */
    public static final DescriptorRenderer2 f37028i;

    /* JADX INFO: renamed from: j */
    public static final DescriptorRenderer2 f37029j;

    /* JADX INFO: renamed from: k */
    public static final DescriptorRenderer2 f37030k;

    /* JADX INFO: renamed from: l8.c$a */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f37031e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34411a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34516e(false);
            withOptions.mo34513d(Sets2.m28321d());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34411a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$b */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class b extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f37032e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34412a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34516e(false);
            withOptions.mo34513d(Sets2.m28321d());
            withOptions.mo34522g(true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34412a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$c */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class c extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f37033e = new c();

        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34413a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34516e(false);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34413a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$d */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class d extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f37034e = new d();

        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34414a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34513d(Sets2.m28321d());
            withOptions.mo34537l(ClassifierNamePolicy.b.f37018a);
            withOptions.mo34504a(DescriptorRenderer7.ONLY_NON_SYNTHESIZED);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34414a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$e */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class e extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f37035e = new e();

        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34415a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34525h(true);
            withOptions.mo34537l(ClassifierNamePolicy.a.f37017a);
            withOptions.mo34513d(DescriptorRenderer3.ALL);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34415a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$f */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class f extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f37036e = new f();

        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34416a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34513d(DescriptorRenderer3.ALL_EXCEPT_ANNOTATIONS);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34416a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$g */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class g extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f37037e = new g();

        public g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34417a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34513d(DescriptorRenderer3.ALL);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34417a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$h */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class h extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f37038e = new h();

        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34418a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34534k(DescriptorRenderer9.HTML);
            withOptions.mo34513d(DescriptorRenderer3.ALL);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34418a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$i */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class i extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f37039e = new i();

        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34419a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34516e(false);
            withOptions.mo34513d(Sets2.m28321d());
            withOptions.mo34537l(ClassifierNamePolicy.b.f37018a);
            withOptions.mo34549p(true);
            withOptions.mo34504a(DescriptorRenderer7.NONE);
            withOptions.mo34531j(true);
            withOptions.mo34528i(true);
            withOptions.mo34522g(true);
            withOptions.mo34510c(true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34419a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$j */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class j extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f37040e = new j();

        public j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34420a(DescriptorRenderer4 withOptions) {
            Intrinsics3.m34267g(withOptions, "$this$withOptions");
            withOptions.mo34537l(ClassifierNamePolicy.b.f37018a);
            withOptions.mo34504a(DescriptorRenderer7.ONLY_NON_SYNTHESIZED);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m34420a(descriptorRenderer4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l8.c$k */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class k {

        /* JADX INFO: renamed from: l8.c$k$a */
        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f37041a;

            static {
                int[] iArr = new int[ClassKind.values().length];
                try {
                    iArr[ClassKind.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClassKind.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClassKind.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ClassKind.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ClassKind.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f37041a = iArr;
            }
        }

        public k() {
        }

        /* JADX INFO: renamed from: a */
        public final String m34421a(ClassifierDescriptorWithTypeParameters classifier) {
            Intrinsics3.m34267g(classifier, "classifier");
            if (classifier instanceof TypeAliasDescriptor) {
                return "typealias";
            }
            if (!(classifier instanceof ClassDescriptor)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) classifier;
            if (classDescriptor.mo4443w()) {
                return "companion object";
            }
            switch (a.f37041a[classDescriptor.mo4438j().ordinal()]) {
                case 1:
                    return Action.CLASS_ATTRIBUTE;
                case 2:
                    return "interface";
                case 3:
                    return "enum class";
                case 4:
                    return "object";
                case 5:
                    return "annotation class";
                case 6:
                    return "enum entry";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: renamed from: b */
        public final DescriptorRenderer2 m34422b(Function1<? super DescriptorRenderer4, Unit> changeOptions) {
            Intrinsics3.m34267g(changeOptions, "changeOptions");
            DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
            changeOptions.invoke(descriptorRendererOptionsImpl);
            descriptorRendererOptionsImpl.m34632m0();
            return new DescriptorRendererImpl(descriptorRendererOptionsImpl);
        }

        public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: l8.c$l */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public interface l {

        /* JADX INFO: renamed from: l8.c$l$a */
        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public static final class a implements l {

            /* JADX INFO: renamed from: a */
            public static final a f37042a = new a();

            @Override // p401l8.DescriptorRenderer2.l
            /* JADX INFO: renamed from: a */
            public void mo34423a(ValueParameterDescriptor parameter, int i10, int i11, StringBuilder builder) {
                Intrinsics3.m34267g(parameter, "parameter");
                Intrinsics3.m34267g(builder, "builder");
            }

            @Override // p401l8.DescriptorRenderer2.l
            /* JADX INFO: renamed from: b */
            public void mo34424b(int i10, StringBuilder builder) {
                Intrinsics3.m34267g(builder, "builder");
                builder.append("(");
            }

            @Override // p401l8.DescriptorRenderer2.l
            /* JADX INFO: renamed from: c */
            public void mo34425c(ValueParameterDescriptor parameter, int i10, int i11, StringBuilder builder) {
                Intrinsics3.m34267g(parameter, "parameter");
                Intrinsics3.m34267g(builder, "builder");
                if (i10 != i11 - 1) {
                    builder.append(", ");
                }
            }

            @Override // p401l8.DescriptorRenderer2.l
            /* JADX INFO: renamed from: d */
            public void mo34426d(int i10, StringBuilder builder) {
                Intrinsics3.m34267g(builder, "builder");
                builder.append(")");
            }
        }

        /* JADX INFO: renamed from: a */
        void mo34423a(ValueParameterDescriptor valueParameterDescriptor, int i10, int i11, StringBuilder sb);

        /* JADX INFO: renamed from: b */
        void mo34424b(int i10, StringBuilder sb);

        /* JADX INFO: renamed from: c */
        void mo34425c(ValueParameterDescriptor valueParameterDescriptor, int i10, int i11, StringBuilder sb);

        /* JADX INFO: renamed from: d */
        void mo34426d(int i10, StringBuilder sb);
    }

    static {
        k kVar = new k(null);
        f37020a = kVar;
        f37021b = kVar.m34422b(c.f37033e);
        f37022c = kVar.m34422b(a.f37031e);
        f37023d = kVar.m34422b(b.f37032e);
        f37024e = kVar.m34422b(d.f37034e);
        f37025f = kVar.m34422b(i.f37039e);
        f37026g = kVar.m34422b(f.f37036e);
        f37027h = kVar.m34422b(g.f37037e);
        f37028i = kVar.m34422b(j.f37040e);
        f37029j = kVar.m34422b(e.f37035e);
        f37030k = kVar.m34422b(h.f37038e);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ String m34402s(DescriptorRenderer2 descriptorRenderer2, AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i10 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        return descriptorRenderer2.mo34404r(annotationDescriptor, annotationUseSiteTarget);
    }

    /* JADX INFO: renamed from: q */
    public abstract String mo34403q(DeclarationDescriptor declarationDescriptor);

    /* JADX INFO: renamed from: r */
    public abstract String mo34404r(AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget);

    /* JADX INFO: renamed from: t */
    public abstract String mo34405t(String str, String str2, KotlinBuiltIns kotlinBuiltIns);

    /* JADX INFO: renamed from: u */
    public abstract String mo34406u(FqNameUnsafe fqNameUnsafe);

    /* JADX INFO: renamed from: v */
    public abstract String mo34407v(Name2 name2, boolean z9);

    /* JADX INFO: renamed from: w */
    public abstract String mo34408w(KotlinType2 kotlinType2);

    /* JADX INFO: renamed from: x */
    public abstract String mo34409x(TypeProjection typeProjection);

    /* JADX INFO: renamed from: y */
    public final DescriptorRenderer2 m34410y(Function1<? super DescriptorRenderer4, Unit> changeOptions) {
        Intrinsics3.m34267g(changeOptions, "changeOptions");
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        DescriptorRendererOptionsImpl descriptorRendererOptionsImplM34634q = ((DescriptorRendererImpl) this).m34520f0().m34634q();
        changeOptions.invoke(descriptorRendererOptionsImplM34634q);
        descriptorRendererOptionsImplM34634q.m34632m0();
        return new DescriptorRendererImpl(descriptorRendererOptionsImplM34634q);
    }
}
