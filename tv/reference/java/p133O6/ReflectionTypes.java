package p133O6;

import java.util.List;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p079I6.KProperty4;
import p080I7.KotlinType2;
import p080I7.KotlinTypeFactory;
import p080I7.StarProjectionImpl2;
import p080I7.TypeAttributes2;
import p152Q7.capitalizeDecapitalize;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.NotFoundClasses;
import p160R6.TypeParameterDescriptor;
import p160R6.findClassInModule;
import p232Z6.LookupLocation3;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.Name2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: O6.j, reason: use source file name */
/* JADX INFO: compiled from: ReflectionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectionTypes {

    /* JADX INFO: renamed from: a */
    public final NotFoundClasses f4044a;

    /* JADX INFO: renamed from: b */
    public final Lazy5 f4045b;

    /* JADX INFO: renamed from: c */
    public final a f4046c;

    /* JADX INFO: renamed from: d */
    public final a f4047d;

    /* JADX INFO: renamed from: e */
    public final a f4048e;

    /* JADX INFO: renamed from: f */
    public final a f4049f;

    /* JADX INFO: renamed from: g */
    public final a f4050g;

    /* JADX INFO: renamed from: h */
    public final a f4051h;

    /* JADX INFO: renamed from: i */
    public final a f4052i;

    /* JADX INFO: renamed from: j */
    public final a f4053j;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ KProperty4<Object>[] f4043l = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ReflectionTypes.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ReflectionTypes.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ReflectionTypes.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ReflectionTypes.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ReflectionTypes.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ReflectionTypes.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ReflectionTypes.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(ReflectionTypes.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};

    /* JADX INFO: renamed from: k */
    public static final b f4042k = new b(null);

    /* JADX INFO: renamed from: O6.j$a */
    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f4054a;

        public a(int i9) {
            this.f4054a = i9;
        }

        /* JADX INFO: renamed from: a */
        public final ClassDescriptor m4955a(ReflectionTypes types, KProperty4<?> property) {
            Intrinsics.m19859f(types, "types");
            Intrinsics.m19859f(property, "property");
            return types.m4952b(capitalizeDecapitalize.m5626a(property.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()), this.f4054a);
        }
    }

    /* JADX INFO: renamed from: O6.j$b */
    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinType2 m4956a(ModuleDescriptor module) {
            Intrinsics.m19859f(module, "module");
            ClassDescriptor classDescriptorM5866a = findClassInModule.m5866a(module, StandardNames.a.f4167u0);
            if (classDescriptorM5866a == null) {
                return null;
            }
            TypeAttributes2 typeAttributes2M2640i = TypeAttributes2.f2252i.m2640i();
            List<TypeParameterDescriptor> parameters = classDescriptorM5866a.mo1811h().getParameters();
            Intrinsics.m19858e(parameters, "getParameters(...)");
            Object objM21887M0 = _Collections.m21887M0(parameters);
            Intrinsics.m19858e(objM21887M0, "single(...)");
            return KotlinTypeFactory.m2531g(typeAttributes2M2640i, classDescriptorM5866a, CollectionsJVM.m22317e(new StarProjectionImpl2((TypeParameterDescriptor) objM21887M0)));
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: O6.j$c */
    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class c extends Lambda implements InterfaceC0107a<MemberScope3> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ModuleDescriptor f4055e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ModuleDescriptor moduleDescriptor) {
            super(0);
            this.f4055e = moduleDescriptor;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MemberScope3 invoke() {
            return this.f4055e.mo3427r0(StandardNames.f4083v).mo5775o();
        }
    }

    public ReflectionTypes(ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(notFoundClasses, "notFoundClasses");
        this.f4044a = notFoundClasses;
        this.f4045b = LazyJVM.m21606b(Lazy7.PUBLICATION, new c(module));
        this.f4046c = new a(1);
        this.f4047d = new a(1);
        this.f4048e = new a(1);
        this.f4049f = new a(2);
        this.f4050g = new a(3);
        this.f4051h = new a(1);
        this.f4052i = new a(2);
        this.f4053j = new a(3);
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m4952b(String str, int i9) {
        Name2 name2M23594j = Name2.m23594j(str);
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        ClassifierDescriptor classifierDescriptorMo386e = m4954d().mo386e(name2M23594j, LookupLocation3.FROM_REFLECTION);
        ClassDescriptor classDescriptor = classifierDescriptorMo386e instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo386e : null;
        return classDescriptor == null ? this.f4044a.m5759d(new ClassId(StandardNames.f4083v, name2M23594j), CollectionsJVM.m22317e(Integer.valueOf(i9))) : classDescriptor;
    }

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor m4953c() {
        return this.f4046c.m4955a(this, f4043l[0]);
    }

    /* JADX INFO: renamed from: d */
    public final MemberScope3 m4954d() {
        return (MemberScope3) this.f4045b.getValue();
    }
}
