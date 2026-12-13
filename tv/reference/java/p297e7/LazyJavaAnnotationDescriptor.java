package p297e7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p071H7.storage5;
import p071H7.storage6;
import p071H7.storage7;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.TypeUsage;
import p080I7.Variance;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p151Q6.JavaToKotlinClassMapper;
import p160R6.ClassDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.findClassInModule;
import p169S6.AnnotationDescriptor;
import p242a7.JvmAnnotationNames;
import p256b7.DescriptorResolverUtils;
import p266c7.PossiblyExternalAnnotationDescriptor;
import p287d7.context6;
import p307f7.JavaTypeAttributes2;
import p317g7.JavaSourceElementFactory;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5530g;
import p327h7.annotationArguments;
import p327h7.annotationArguments2;
import p327h7.annotationArguments3;
import p327h7.annotationArguments4;
import p327h7.annotationArguments5;
import p327h7.annotationArguments6;
import p327h7.javaTypes6;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6.Maps2;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p447t7.DescriptorRenderer2;
import p477w7.AbstractC7384g;
import p477w7.C7378a;
import p477w7.C7387j;
import p477w7.C7394q;
import p477w7.C7396s;
import p477w7.ConstantValueFactory;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e7.e, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ KProperty4<Object>[] f12943i = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: a */
    public final context6 f12944a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5524a f12945b;

    /* JADX INFO: renamed from: c */
    public final storage6 f12946c;

    /* JADX INFO: renamed from: d */
    public final storage5 f12947d;

    /* JADX INFO: renamed from: e */
    public final JavaSourceElementFactory f12948e;

    /* JADX INFO: renamed from: f */
    public final storage5 f12949f;

    /* JADX INFO: renamed from: g */
    public final boolean f12950g;

    /* JADX INFO: renamed from: h */
    public final boolean f12951h;

    /* JADX INFO: renamed from: e7.e$a */
    /* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
    public static final class a extends Lambda implements InterfaceC0107a<Map<Name2, ? extends AbstractC7384g<?>>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Name2, ? extends AbstractC7384g<?>> invoke() {
            Collection<annotationArguments> arguments = LazyJavaAnnotationDescriptor.this.f12945b.getArguments();
            LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor = LazyJavaAnnotationDescriptor.this;
            ArrayList arrayList = new ArrayList();
            for (annotationArguments annotationarguments : arguments) {
                Name2 name = annotationarguments.getName();
                if (name == null) {
                    name = JvmAnnotationNames.f6972c;
                }
                AbstractC7384g abstractC7384gM14561l = lazyJavaAnnotationDescriptor.m14561l(annotationarguments);
                Tuples tuplesM21624a = abstractC7384gM14561l != null ? Tuples3.m21624a(name, abstractC7384gM14561l) : null;
                if (tuplesM21624a != null) {
                    arrayList.add(tuplesM21624a);
                }
            }
            return Maps2.m21997s(arrayList);
        }
    }

    /* JADX INFO: renamed from: e7.e$b */
    /* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
    public static final class b extends Lambda implements InterfaceC0107a<FqName> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FqName invoke() {
            ClassId classIdMo7731j = LazyJavaAnnotationDescriptor.this.f12945b.mo7731j();
            if (classIdMo7731j != null) {
                return classIdMo7731j.m23551b();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: e7.e$c */
    /* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
    public static final class c extends Lambda implements InterfaceC0107a<KotlinType4> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke() {
            FqName fqNameMo6137d = LazyJavaAnnotationDescriptor.this.mo6137d();
            if (fqNameMo6137d == null) {
                return ErrorUtils.m3455d(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, LazyJavaAnnotationDescriptor.this.f12945b.toString());
            }
            ClassDescriptor classDescriptorM5548f = JavaToKotlinClassMapper.m5548f(JavaToKotlinClassMapper.f4901a, fqNameMo6137d, LazyJavaAnnotationDescriptor.this.f12944a.m14415d().mo3424n(), null, 4, null);
            if (classDescriptorM5548f == null) {
                InterfaceC5530g interfaceC5530gMo7730a = LazyJavaAnnotationDescriptor.this.f12945b.mo7730a();
                classDescriptorM5548f = interfaceC5530gMo7730a != null ? LazyJavaAnnotationDescriptor.this.f12944a.m14412a().m14389n().mo14425a(interfaceC5530gMo7730a) : null;
                if (classDescriptorM5548f == null) {
                    classDescriptorM5548f = LazyJavaAnnotationDescriptor.this.m14557g(fqNameMo6137d);
                }
            }
            return classDescriptorM5548f.mo1936r();
        }
    }

    public LazyJavaAnnotationDescriptor(context6 c9, InterfaceC5524a javaAnnotation, boolean z9) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(javaAnnotation, "javaAnnotation");
        this.f12944a = c9;
        this.f12945b = javaAnnotation;
        this.f12946c = c9.m14416e().mo2305d(new b());
        this.f12947d = c9.m14416e().mo2302a(new c());
        this.f12948e = c9.m14412a().m14395t().mo7390a(javaAnnotation);
        this.f12949f = c9.m14416e().mo2302a(new a());
        this.f12950g = javaAnnotation.mo7732k();
        this.f12951h = javaAnnotation.mo7733x() || z9;
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC7384g<?>> mo6136a() {
        return (Map) storage7.m2346a(this.f12949f, this, f12943i[2]);
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo6137d() {
        return (FqName) storage7.m2347b(this.f12946c, this, f12943i[0]);
    }

    /* JADX INFO: renamed from: g */
    public final ClassDescriptor m14557g(FqName fqName) {
        ModuleDescriptor moduleDescriptorM14415d = this.f12944a.m14415d();
        ClassId classIdM23550m = ClassId.m23550m(fqName);
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        return findClassInModule.m5868c(moduleDescriptorM14415d, classIdM23550m, this.f12944a.m14412a().m14377b().m18963d().m1299r());
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public JavaSourceElementFactory getSource() {
        return this.f12948e;
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public KotlinType4 getType() {
        return (KotlinType4) storage7.m2346a(this.f12947d, this, f12943i[1]);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m14560j() {
        return this.f12951h;
    }

    @Override // p266c7.PossiblyExternalAnnotationDescriptor
    /* JADX INFO: renamed from: k */
    public boolean mo10039k() {
        return this.f12950g;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC7384g<?> m14561l(annotationArguments annotationarguments) {
        if (annotationarguments instanceof annotationArguments6) {
            return ConstantValueFactory.m25657d(ConstantValueFactory.f21294a, ((annotationArguments6) annotationarguments).getValue(), null, 2, null);
        }
        if (annotationarguments instanceof annotationArguments5) {
            annotationArguments5 annotationarguments5 = (annotationArguments5) annotationarguments;
            return m14564o(annotationarguments5.mo7784b(), annotationarguments5.mo7785d());
        }
        if (!(annotationarguments instanceof annotationArguments3)) {
            if (annotationarguments instanceof annotationArguments2) {
                return m14562m(((annotationArguments2) annotationarguments).mo7735a());
            }
            if (annotationarguments instanceof annotationArguments4) {
                return m14565p(((annotationArguments4) annotationarguments).mo7775c());
            }
            return null;
        }
        annotationArguments3 annotationarguments3 = (annotationArguments3) annotationarguments;
        Name2 name = annotationarguments3.getName();
        if (name == null) {
            name = JvmAnnotationNames.f6972c;
        }
        Intrinsics.m19856c(name);
        return m14563n(name, annotationarguments3.mo7738e());
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC7384g<?> m14562m(InterfaceC5524a interfaceC5524a) {
        return new C7378a(new LazyJavaAnnotationDescriptor(this.f12944a, interfaceC5524a, false, 4, null));
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC7384g<?> m14563n(Name2 name2, List<? extends annotationArguments> list) {
        KotlinType2 kotlinType2M4929l;
        KotlinType4 type = getType();
        Intrinsics.m19858e(type, "<get-type>(...)");
        if (KotlinType3.m2544a(type)) {
            return null;
        }
        ClassDescriptor classDescriptorM26261i = DescriptorUtils2.m26261i(this);
        Intrinsics.m19856c(classDescriptorM26261i);
        ValueParameterDescriptor valueParameterDescriptorM10029b = DescriptorResolverUtils.m10029b(name2, classDescriptorM26261i);
        if (valueParameterDescriptorM10029b == null || (kotlinType2M4929l = valueParameterDescriptorM10029b.getType()) == null) {
            kotlinType2M4929l = this.f12944a.m14412a().m14388m().mo3424n().m4929l(Variance.INVARIANT, ErrorUtils.m3455d(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
        }
        Intrinsics.m19856c(kotlinType2M4929l);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC7384g<?> abstractC7384gM14561l = m14561l((annotationArguments) it.next());
            if (abstractC7384gM14561l == null) {
                abstractC7384gM14561l = new C7396s();
            }
            arrayList.add(abstractC7384gM14561l);
        }
        return ConstantValueFactory.f21294a.m25658a(arrayList, kotlinType2M4929l);
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC7384g<?> m14564o(ClassId classId, Name2 name2) {
        if (classId == null || name2 == null) {
            return null;
        }
        return new C7387j(classId, name2);
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC7384g<?> m14565p(javaTypes6 javatypes6) {
        return C7394q.f21312b.m25685a(this.f12944a.m14418g().m14959o(javatypes6, JavaTypeAttributes2.m14944b(TypeUsage.COMMON, false, false, null, 7, null)));
    }

    public String toString() {
        return DescriptorRenderer2.m24801s(DescriptorRenderer2.f20820g, this, null, 2, null);
    }

    public /* synthetic */ LazyJavaAnnotationDescriptor(context6 context6Var, InterfaceC5524a interfaceC5524a, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context6Var, interfaceC5524a, (i9 & 4) != 0 ? false : z9);
    }
}
