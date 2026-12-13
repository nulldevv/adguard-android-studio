package p447t7;

import ch.qos.logback.core.joran.action.Action;
import p080I7.KotlinType2;
import p080I7.TypeProjection;
import p133O6.KotlinBuiltIns;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.DeclarationDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.AnnotationDescriptor;
import p169S6.AnnotationUseSiteTarget;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Sets2;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t7.c, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DescriptorRenderer2 {

    /* JADX INFO: renamed from: a */
    public static final k f20814a;

    /* JADX INFO: renamed from: b */
    public static final DescriptorRenderer2 f20815b;

    /* JADX INFO: renamed from: c */
    public static final DescriptorRenderer2 f20816c;

    /* JADX INFO: renamed from: d */
    public static final DescriptorRenderer2 f20817d;

    /* JADX INFO: renamed from: e */
    public static final DescriptorRenderer2 f20818e;

    /* JADX INFO: renamed from: f */
    public static final DescriptorRenderer2 f20819f;

    /* JADX INFO: renamed from: g */
    public static final DescriptorRenderer2 f20820g;

    /* JADX INFO: renamed from: h */
    public static final DescriptorRenderer2 f20821h;

    /* JADX INFO: renamed from: i */
    public static final DescriptorRenderer2 f20822i;

    /* JADX INFO: renamed from: j */
    public static final DescriptorRenderer2 f20823j;

    /* JADX INFO: renamed from: k */
    public static final DescriptorRenderer2 f20824k;

    /* JADX INFO: renamed from: t7.c$a */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f20825e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24810a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24915e(false);
            withOptions.mo24909c(Sets2.m22029d());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24810a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$b */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class b extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f20826e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24811a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24915e(false);
            withOptions.mo24909c(Sets2.m22029d());
            withOptions.mo24921g(true);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24811a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$c */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class c extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f20827e = new c();

        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24812a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24915e(false);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24812a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$d */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class d extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f20828e = new d();

        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24813a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24909c(Sets2.m22029d());
            withOptions.mo24936l(ClassifierNamePolicy.b.f20812a);
            withOptions.mo24912d(DescriptorRenderer7.ONLY_NON_SYNTHESIZED);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24813a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$e */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class e extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f20829e = new e();

        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24814a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24924h(true);
            withOptions.mo24936l(ClassifierNamePolicy.a.f20811a);
            withOptions.mo24909c(DescriptorRenderer3.ALL);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24814a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$f */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class f extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final f f20830e = new f();

        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24815a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24909c(DescriptorRenderer3.ALL_EXCEPT_ANNOTATIONS);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24815a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$g */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class g extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final g f20831e = new g();

        public g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24816a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24909c(DescriptorRenderer3.ALL);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24816a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$h */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class h extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f20832e = new h();

        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24817a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24933k(DescriptorRenderer9.HTML);
            withOptions.mo24909c(DescriptorRenderer3.ALL);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24817a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$i */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class i extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f20833e = new i();

        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24818a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24915e(false);
            withOptions.mo24909c(Sets2.m22029d());
            withOptions.mo24936l(ClassifierNamePolicy.b.f20812a);
            withOptions.mo24948p(true);
            withOptions.mo24912d(DescriptorRenderer7.NONE);
            withOptions.mo24930j(true);
            withOptions.mo24927i(true);
            withOptions.mo24921g(true);
            withOptions.mo24906b(true);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24818a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$j */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class j extends Lambda implements Function1<DescriptorRenderer4, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f20834e = new j();

        public j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24819a(DescriptorRenderer4 withOptions) {
            Intrinsics.m19859f(withOptions, "$this$withOptions");
            withOptions.mo24936l(ClassifierNamePolicy.b.f20812a);
            withOptions.mo24912d(DescriptorRenderer7.ONLY_NON_SYNTHESIZED);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DescriptorRenderer4 descriptorRenderer4) {
            m24819a(descriptorRenderer4);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t7.c$k */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class k {

        /* JADX INFO: renamed from: t7.c$k$a */
        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f20835a;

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
                f20835a = iArr;
            }
        }

        public k() {
        }

        /* JADX INFO: renamed from: a */
        public final String m24820a(ClassifierDescriptorWithTypeParameters classifier) {
            Intrinsics.m19859f(classifier, "classifier");
            if (classifier instanceof TypeAliasDescriptor) {
                return "typealias";
            }
            if (!(classifier instanceof ClassDescriptor)) {
                throw new AssertionError("Unexpected classifier: " + classifier);
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) classifier;
            if (classDescriptor.mo1817v()) {
                return "companion object";
            }
            switch (a.f20835a[classDescriptor.mo1812j().ordinal()]) {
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
        public final DescriptorRenderer2 m24821b(Function1<? super DescriptorRenderer4, Unit> changeOptions) {
            Intrinsics.m19859f(changeOptions, "changeOptions");
            DescriptorRendererOptionsImpl descriptorRendererOptionsImpl = new DescriptorRendererOptionsImpl();
            changeOptions.invoke(descriptorRendererOptionsImpl);
            descriptorRendererOptionsImpl.m25031m0();
            return new DescriptorRendererImpl(descriptorRendererOptionsImpl);
        }

        public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: t7.c$l */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public interface l {

        /* JADX INFO: renamed from: t7.c$l$a */
        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public static final class a implements l {

            /* JADX INFO: renamed from: a */
            public static final a f20836a = new a();

            @Override // p447t7.DescriptorRenderer2.l
            /* JADX INFO: renamed from: a */
            public void mo24822a(ValueParameterDescriptor parameter, int i9, int i10, StringBuilder builder) {
                Intrinsics.m19859f(parameter, "parameter");
                Intrinsics.m19859f(builder, "builder");
                if (i9 != i10 - 1) {
                    builder.append(", ");
                }
            }

            @Override // p447t7.DescriptorRenderer2.l
            /* JADX INFO: renamed from: b */
            public void mo24823b(ValueParameterDescriptor parameter, int i9, int i10, StringBuilder builder) {
                Intrinsics.m19859f(parameter, "parameter");
                Intrinsics.m19859f(builder, "builder");
            }

            @Override // p447t7.DescriptorRenderer2.l
            /* JADX INFO: renamed from: c */
            public void mo24824c(int i9, StringBuilder builder) {
                Intrinsics.m19859f(builder, "builder");
                builder.append("(");
            }

            @Override // p447t7.DescriptorRenderer2.l
            /* JADX INFO: renamed from: d */
            public void mo24825d(int i9, StringBuilder builder) {
                Intrinsics.m19859f(builder, "builder");
                builder.append(")");
            }
        }

        /* JADX INFO: renamed from: a */
        void mo24822a(ValueParameterDescriptor valueParameterDescriptor, int i9, int i10, StringBuilder sb);

        /* JADX INFO: renamed from: b */
        void mo24823b(ValueParameterDescriptor valueParameterDescriptor, int i9, int i10, StringBuilder sb);

        /* JADX INFO: renamed from: c */
        void mo24824c(int i9, StringBuilder sb);

        /* JADX INFO: renamed from: d */
        void mo24825d(int i9, StringBuilder sb);
    }

    static {
        k kVar = new k(null);
        f20814a = kVar;
        f20815b = kVar.m24821b(c.f20827e);
        f20816c = kVar.m24821b(a.f20825e);
        f20817d = kVar.m24821b(b.f20826e);
        f20818e = kVar.m24821b(d.f20828e);
        f20819f = kVar.m24821b(i.f20833e);
        f20820g = kVar.m24821b(f.f20830e);
        f20821h = kVar.m24821b(g.f20831e);
        f20822i = kVar.m24821b(j.f20834e);
        f20823j = kVar.m24821b(e.f20829e);
        f20824k = kVar.m24821b(h.f20832e);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ String m24801s(DescriptorRenderer2 descriptorRenderer2, AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
        }
        if ((i9 & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        return descriptorRenderer2.mo24803r(annotationDescriptor, annotationUseSiteTarget);
    }

    /* JADX INFO: renamed from: q */
    public abstract String mo24802q(DeclarationDescriptor declarationDescriptor);

    /* JADX INFO: renamed from: r */
    public abstract String mo24803r(AnnotationDescriptor annotationDescriptor, AnnotationUseSiteTarget annotationUseSiteTarget);

    /* JADX INFO: renamed from: t */
    public abstract String mo24804t(String str, String str2, KotlinBuiltIns kotlinBuiltIns);

    /* JADX INFO: renamed from: u */
    public abstract String mo24805u(FqNameUnsafe fqNameUnsafe);

    /* JADX INFO: renamed from: v */
    public abstract String mo24806v(Name2 name2, boolean z9);

    /* JADX INFO: renamed from: w */
    public abstract String mo24807w(KotlinType2 kotlinType2);

    /* JADX INFO: renamed from: x */
    public abstract String mo24808x(TypeProjection typeProjection);

    /* JADX INFO: renamed from: y */
    public final DescriptorRenderer2 m24809y(Function1<? super DescriptorRenderer4, Unit> changeOptions) {
        Intrinsics.m19859f(changeOptions, "changeOptions");
        Intrinsics.m19857d(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        DescriptorRendererOptionsImpl descriptorRendererOptionsImplM25033q = ((DescriptorRendererImpl) this).m24919f0().m25033q();
        changeOptions.invoke(descriptorRendererOptionsImplM25033q);
        descriptorRendererOptionsImplM25033q.m25031m0();
        return new DescriptorRendererImpl(descriptorRendererOptionsImplM25033q);
    }
}
