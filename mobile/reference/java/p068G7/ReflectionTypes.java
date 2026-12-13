package p068G7;

import java.util.List;
import p008A7.KProperty4;
import p009A8.KotlinType2;
import p009A8.KotlinTypeFactory;
import p009A8.StarProjectionImpl2;
import p009A8.TypeAttributes2;
import p089I8.capitalizeDecapitalize;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.NotFoundClasses;
import p098J7.TypeParameterDescriptor;
import p098J7.findClassInModule;
import p178R7.LookupLocation3;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.Name2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: G7.j, reason: use source file name */
/* JADX INFO: compiled from: ReflectionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectionTypes {

    /* JADX INFO: renamed from: a */
    public final NotFoundClasses f2710a;

    /* JADX INFO: renamed from: b */
    public final Lazy5 f2711b;

    /* JADX INFO: renamed from: c */
    public final a f2712c;

    /* JADX INFO: renamed from: d */
    public final a f2713d;

    /* JADX INFO: renamed from: e */
    public final a f2714e;

    /* JADX INFO: renamed from: f */
    public final a f2715f;

    /* JADX INFO: renamed from: g */
    public final a f2716g;

    /* JADX INFO: renamed from: h */
    public final a f2717h;

    /* JADX INFO: renamed from: i */
    public final a f2718i;

    /* JADX INFO: renamed from: j */
    public final a f2719j;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ KProperty4<Object>[] f2709l = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ReflectionTypes.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ReflectionTypes.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ReflectionTypes.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ReflectionTypes.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ReflectionTypes.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ReflectionTypes.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ReflectionTypes.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(ReflectionTypes.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};

    /* JADX INFO: renamed from: k */
    public static final b f2708k = new b(null);

    /* JADX INFO: renamed from: G7.j$a */
    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f2720a;

        public a(int i10) {
            this.f2720a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final ClassDescriptor m4014a(ReflectionTypes types, KProperty4<?> property) {
            Intrinsics3.m34267g(types, "types");
            Intrinsics3.m34267g(property, "property");
            return types.m4011b(capitalizeDecapitalize.m6477a(property.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()), this.f2720a);
        }
    }

    /* JADX INFO: renamed from: G7.j$b */
    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinType2 m4015a(ModuleDescriptor module) {
            Intrinsics3.m34267g(module, "module");
            ClassDescriptor classDescriptorM6987a = findClassInModule.m6987a(module, StandardNames.a.f2833u0);
            if (classDescriptorM6987a == null) {
                return null;
            }
            TypeAttributes2 typeAttributes2M411i = TypeAttributes2.f335i.m411i();
            List<TypeParameterDescriptor> parameters = classDescriptorM6987a.mo4437h().getParameters();
            Intrinsics3.m34266f(parameters, "getParameters(...)");
            Object objM28179M0 = _Collections.m28179M0(parameters);
            Intrinsics3.m34266f(objM28179M0, "single(...)");
            return KotlinTypeFactory.m301g(typeAttributes2M411i, classDescriptorM6987a, CollectionsJVM.m28616e(new StarProjectionImpl2((TypeParameterDescriptor) objM28179M0)));
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: G7.j$c */
    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class c extends Lambda implements InterfaceC10177a<MemberScope3> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ModuleDescriptor f2721e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ModuleDescriptor moduleDescriptor) {
            super(0);
            this.f2721e = moduleDescriptor;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MemberScope3 invoke() {
            return this.f2721e.mo1430n0(StandardNames.f2749v).mo6892p();
        }
    }

    public ReflectionTypes(ModuleDescriptor module, NotFoundClasses notFoundClasses) {
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(notFoundClasses, "notFoundClasses");
        this.f2710a = notFoundClasses;
        this.f2711b = LazyJVM.m27661a(Lazy7.PUBLICATION, new c(module));
        this.f2712c = new a(1);
        this.f2713d = new a(1);
        this.f2714e = new a(1);
        this.f2715f = new a(2);
        this.f2716g = new a(3);
        this.f2717h = new a(1);
        this.f2718i = new a(2);
        this.f2719j = new a(3);
    }

    /* JADX INFO: renamed from: b */
    public final ClassDescriptor m4011b(String str, int i10) {
        Name2 name2M29897j = Name2.m29897j(str);
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        ClassifierDescriptor classifierDescriptorMo1456e = m4013d().mo1456e(name2M29897j, LookupLocation3.FROM_REFLECTION);
        ClassDescriptor classDescriptor = classifierDescriptorMo1456e instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1456e : null;
        return classDescriptor == null ? this.f2710a.m6871d(new ClassId(StandardNames.f2749v, name2M29897j), CollectionsJVM.m28616e(Integer.valueOf(i10))) : classDescriptor;
    }

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor m4012c() {
        return this.f2712c.m4014a(this, f2709l[0]);
    }

    /* JADX INFO: renamed from: d */
    public final MemberScope3 m4013d() {
        return (MemberScope3) this.f2711b.getValue();
    }
}
