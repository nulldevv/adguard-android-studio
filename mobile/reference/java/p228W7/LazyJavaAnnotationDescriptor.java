package p228W7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.TypeUsage;
import p009A8.Variance;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p088I7.JavaToKotlinClassMapper;
import p098J7.ClassDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.findClassInModule;
import p108K7.AnnotationDescriptor;
import p188S7.JvmAnnotationNames;
import p198T7.DescriptorResolverUtils;
import p208U7.PossiblyExternalAnnotationDescriptor;
import p218V7.context4;
import p238X7.JavaTypeAttributes2;
import p248Y7.JavaSourceElementFactory;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2681g;
import p258Z7.annotationArguments;
import p258Z7.annotationArguments2;
import p258Z7.annotationArguments3;
import p258Z7.annotationArguments4;
import p258Z7.annotationArguments5;
import p258Z7.annotationArguments6;
import p258Z7.javaTypes6;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7.Maps2;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p401l8.DescriptorRenderer2;
import p434o8.AbstractC9874g;
import p434o8.C9868a;
import p434o8.C9877j;
import p434o8.C9884q;
import p434o8.C9886s;
import p434o8.ConstantValueFactory;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p553z8.storage5;
import p553z8.storage6;
import p553z8.storage7;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W7.e, reason: use source file name */
/* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyJavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ KProperty4<Object>[] f11841i = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: a */
    public final context4 f11842a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2675a f11843b;

    /* JADX INFO: renamed from: c */
    public final storage6 f11844c;

    /* JADX INFO: renamed from: d */
    public final storage5 f11845d;

    /* JADX INFO: renamed from: e */
    public final JavaSourceElementFactory f11846e;

    /* JADX INFO: renamed from: f */
    public final storage5 f11847f;

    /* JADX INFO: renamed from: g */
    public final boolean f11848g;

    /* JADX INFO: renamed from: h */
    public final boolean f11849h;

    /* JADX INFO: renamed from: W7.e$a */
    /* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
    public static final class a extends Lambda implements InterfaceC10177a<Map<Name2, ? extends AbstractC9874g<?>>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Name2, ? extends AbstractC9874g<?>> invoke() {
            Collection<annotationArguments> arguments = LazyJavaAnnotationDescriptor.this.f11843b.getArguments();
            LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor = LazyJavaAnnotationDescriptor.this;
            ArrayList arrayList = new ArrayList();
            for (annotationArguments annotationarguments : arguments) {
                Name2 name = annotationarguments.getName();
                if (name == null) {
                    name = JvmAnnotationNames.f9408c;
                }
                AbstractC9874g abstractC9874gM13153l = lazyJavaAnnotationDescriptor.m13153l(annotationarguments);
                Tuples tuplesM27680a = abstractC9874gM13153l != null ? Tuples3.m27680a(name, abstractC9874gM13153l) : null;
                if (tuplesM27680a != null) {
                    arrayList.add(tuplesM27680a);
                }
            }
            return Maps2.m28289s(arrayList);
        }
    }

    /* JADX INFO: renamed from: W7.e$b */
    /* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
    public static final class b extends Lambda implements InterfaceC10177a<FqName> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FqName invoke() {
            ClassId classIdMo9742j = LazyJavaAnnotationDescriptor.this.f11843b.mo9742j();
            if (classIdMo9742j != null) {
                return classIdMo9742j.m29854b();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: W7.e$c */
    /* JADX INFO: compiled from: LazyJavaAnnotationDescriptor.kt */
    public static final class c extends Lambda implements InterfaceC10177a<KotlinType4> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke() {
            FqName fqNameMo7209d = LazyJavaAnnotationDescriptor.this.mo7209d();
            if (fqNameMo7209d == null) {
                return ErrorUtils.m1470d(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, LazyJavaAnnotationDescriptor.this.f11843b.toString());
            }
            ClassDescriptor classDescriptorM6397f = JavaToKotlinClassMapper.m6397f(JavaToKotlinClassMapper.f5470a, fqNameMo7209d, LazyJavaAnnotationDescriptor.this.f11842a.m12755d().mo1431o(), null, 4, null);
            if (classDescriptorM6397f == null) {
                InterfaceC2681g interfaceC2681gMo9741a = LazyJavaAnnotationDescriptor.this.f11843b.mo9741a();
                classDescriptorM6397f = interfaceC2681gMo9741a != null ? LazyJavaAnnotationDescriptor.this.f11842a.m12752a().m12729n().mo12765a(interfaceC2681gMo9741a) : null;
                if (classDescriptorM6397f == null) {
                    classDescriptorM6397f = LazyJavaAnnotationDescriptor.this.m13149g(fqNameMo7209d);
                }
            }
            return classDescriptorM6397f.mo6912r();
        }
    }

    public LazyJavaAnnotationDescriptor(context4 c10, InterfaceC2675a javaAnnotation, boolean z9) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(javaAnnotation, "javaAnnotation");
        this.f11842a = c10;
        this.f11843b = javaAnnotation;
        this.f11844c = c10.m12756e().mo40844a(new b());
        this.f11845d = c10.m12756e().mo40849f(new c());
        this.f11846e = c10.m12752a().m12735t().mo9324a(javaAnnotation);
        this.f11847f = c10.m12756e().mo40849f(new a());
        this.f11848g = javaAnnotation.mo9743k();
        this.f11849h = javaAnnotation.mo9744x() || z9;
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC9874g<?>> mo7208a() {
        return (Map) storage7.m40888a(this.f11847f, this, f11841i[2]);
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo7209d() {
        return (FqName) storage7.m40889b(this.f11844c, this, f11841i[0]);
    }

    /* JADX INFO: renamed from: g */
    public final ClassDescriptor m13149g(FqName fqName) {
        ModuleDescriptor moduleDescriptorM12755d = this.f11842a.m12755d();
        ClassId classIdM29853m = ClassId.m29853m(fqName);
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        return findClassInModule.m6989c(moduleDescriptorM12755d, classIdM29853m, this.f11842a.m12752a().m12717b().m15803d().m39663r());
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public JavaSourceElementFactory getSource() {
        return this.f11846e;
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public KotlinType4 getType() {
        return (KotlinType4) storage7.m40888a(this.f11845d, this, f11841i[1]);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m13152j() {
        return this.f11849h;
    }

    @Override // p208U7.PossiblyExternalAnnotationDescriptor
    /* JADX INFO: renamed from: k */
    public boolean mo11640k() {
        return this.f11848g;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC9874g<?> m13153l(annotationArguments annotationarguments) {
        if (annotationarguments instanceof annotationArguments6) {
            return ConstantValueFactory.m36800d(ConstantValueFactory.f38846a, ((annotationArguments6) annotationarguments).getValue(), null, 2, null);
        }
        if (annotationarguments instanceof annotationArguments5) {
            annotationArguments5 annotationarguments5 = (annotationArguments5) annotationarguments;
            return m13156o(annotationarguments5.mo9795b(), annotationarguments5.mo9796d());
        }
        if (!(annotationarguments instanceof annotationArguments3)) {
            if (annotationarguments instanceof annotationArguments2) {
                return m13154m(((annotationArguments2) annotationarguments).mo9746a());
            }
            if (annotationarguments instanceof annotationArguments4) {
                return m13157p(((annotationArguments4) annotationarguments).mo9786c());
            }
            return null;
        }
        annotationArguments3 annotationarguments3 = (annotationArguments3) annotationarguments;
        Name2 name = annotationarguments3.getName();
        if (name == null) {
            name = JvmAnnotationNames.f9408c;
        }
        Intrinsics3.m34264d(name);
        return m13155n(name, annotationarguments3.mo9749e());
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC9874g<?> m13154m(InterfaceC2675a interfaceC2675a) {
        return new C9868a(new LazyJavaAnnotationDescriptor(this.f11842a, interfaceC2675a, false, 4, null));
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC9874g<?> m13155n(Name2 name2, List<? extends annotationArguments> list) {
        KotlinType2 kotlinType2M3988l;
        KotlinType4 type = getType();
        Intrinsics3.m34266f(type, "<get-type>(...)");
        if (KotlinType3.m314a(type)) {
            return null;
        }
        ClassDescriptor classDescriptorM37636i = DescriptorUtils2.m37636i(this);
        Intrinsics3.m34264d(classDescriptorM37636i);
        ValueParameterDescriptor valueParameterDescriptorM11630b = DescriptorResolverUtils.m11630b(name2, classDescriptorM37636i);
        if (valueParameterDescriptorM11630b == null || (kotlinType2M3988l = valueParameterDescriptorM11630b.getType()) == null) {
            kotlinType2M3988l = this.f11842a.m12752a().m12728m().mo1431o().m3988l(Variance.INVARIANT, ErrorUtils.m1470d(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
        }
        Intrinsics3.m34264d(kotlinType2M3988l);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC9874g<?> abstractC9874gM13153l = m13153l((annotationArguments) it.next());
            if (abstractC9874gM13153l == null) {
                abstractC9874gM13153l = new C9886s();
            }
            arrayList.add(abstractC9874gM13153l);
        }
        return ConstantValueFactory.f38846a.m36801a(arrayList, kotlinType2M3988l);
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC9874g<?> m13156o(ClassId classId, Name2 name2) {
        if (classId == null || name2 == null) {
            return null;
        }
        return new C9877j(classId, name2);
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC9874g<?> m13157p(javaTypes6 javatypes6) {
        return C9884q.f38864b.m36828a(this.f11842a.m12758g().m13600o(javatypes6, JavaTypeAttributes2.m13585b(TypeUsage.COMMON, false, false, null, 7, null)));
    }

    public String toString() {
        return DescriptorRenderer2.m34402s(DescriptorRenderer2.f37026g, this, null, 2, null);
    }

    public /* synthetic */ LazyJavaAnnotationDescriptor(context4 context4Var, InterfaceC2675a interfaceC2675a, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context4Var, interfaceC2675a, (i10 & 4) != 0 ? false : z9);
    }
}
