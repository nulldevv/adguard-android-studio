package p522w8;

import java.util.Iterator;
import java.util.Set;
import p068G7.StandardNames;
import p098J7.ClassDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageFragmentProvider;
import p098J7.PackageFragmentProvider2;
import p098J7.SourceElement;
import p118L7.ClassDescriptorFactory;
import p313d8.C7959c;
import p313d8.C7976t;
import p313d8.C7979w;
import p334f7.SetsJVM;
import p335f8.BinaryVersion;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.VersionRequirement;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p543y8.DeserializedClassDescriptor;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: w8.i, reason: use source file name */
/* JADX INFO: compiled from: ClassDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassDeserializer {

    /* JADX INFO: renamed from: c */
    public static final b f41590c = new b(null);

    /* JADX INFO: renamed from: d */
    public static final Set<ClassId> f41591d = SetsJVM.m28320c(ClassId.m29853m(StandardNames.a.f2798d.m29886l()));

    /* JADX INFO: renamed from: a */
    public final context5 f41592a;

    /* JADX INFO: renamed from: b */
    public final Function1<a, ClassDescriptor> f41593b;

    /* JADX INFO: renamed from: w8.i$a */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ClassId f41594a;

        /* JADX INFO: renamed from: b */
        public final ClassData f41595b;

        public a(ClassId classId, ClassData classData) {
            Intrinsics3.m34267g(classId, "classId");
            this.f41594a = classId;
            this.f41595b = classData;
        }

        /* JADX INFO: renamed from: a */
        public final ClassData m39640a() {
            return this.f41595b;
        }

        /* JADX INFO: renamed from: b */
        public final ClassId m39641b() {
            return this.f41594a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics3.m34262b(this.f41594a, ((a) obj).f41594a);
        }

        public int hashCode() {
            return this.f41594a.hashCode();
        }
    }

    /* JADX INFO: renamed from: w8.i$b */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final Set<ClassId> m39642a() {
            return ClassDeserializer.f41591d;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: w8.i$c */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class c extends Lambda implements Function1<a, ClassDescriptor> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(a key) {
            Intrinsics3.m34267g(key, "key");
            return ClassDeserializer.this.m39638c(key);
        }
    }

    public ClassDeserializer(context5 components) {
        Intrinsics3.m34267g(components, "components");
        this.f41592a = components;
        this.f41593b = components.m39666u().mo40852i(new c());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ClassDescriptor m39637e(ClassDeserializer classDeserializer, ClassId classId, ClassData classData, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            classData = null;
        }
        return classDeserializer.m39639d(classId, classData);
    }

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor m39638c(a aVar) {
        Object next;
        context6 context6VarM39646a;
        PackageFragmentDescriptor packageFragmentDescriptor;
        Name2 name2M29860j;
        ClassId classIdM39641b = aVar.m39641b();
        Iterator<ClassDescriptorFactory> it = this.f41592a.m39657l().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorMo4413c = it.next().mo4413c(classIdM39641b);
            if (classDescriptorMo4413c != null) {
                return classDescriptorMo4413c;
            }
        }
        if (f41591d.contains(classIdM39641b)) {
            return null;
        }
        ClassData classDataM39640a = aVar.m39640a();
        if (classDataM39640a == null && (classDataM39640a = this.f41592a.m39650e().mo15816a(classIdM39641b)) == null) {
            return null;
        }
        NameResolver nameResolverM39631a = classDataM39640a.m39631a();
        C7959c c7959cM39632b = classDataM39640a.m39632b();
        BinaryVersion binaryVersionM39633c = classDataM39640a.m39633c();
        SourceElement sourceElementM39634d = classDataM39640a.m39634d();
        ClassId classIdM29857g = classIdM39641b.m29857g();
        if (classIdM29857g != null) {
            ClassDescriptor classDescriptorM39637e = m39637e(this, classIdM29857g, null, 2, null);
            DeserializedClassDescriptor deserializedClassDescriptor = classDescriptorM39637e instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) classDescriptorM39637e : null;
            if (deserializedClassDescriptor == null) {
                return null;
            }
            Name2 name2M29860j2 = classIdM39641b.m29860j();
            Intrinsics3.m34266f(name2M29860j2, "getShortClassName(...)");
            if (!deserializedClassDescriptor.m40480d1(name2M29860j2)) {
                return null;
            }
            context6VarM39646a = deserializedClassDescriptor.m40473W0();
        } else {
            PackageFragmentProvider packageFragmentProviderM39664s = this.f41592a.m39664s();
            FqName fqNameM29858h = classIdM39641b.m29858h();
            Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
            Iterator<T> it2 = PackageFragmentProvider2.m6888c(packageFragmentProviderM39664s, fqNameM29858h).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                packageFragmentDescriptor = (PackageFragmentDescriptor) next;
                if (!(packageFragmentDescriptor instanceof DeserializedPackageFragment)) {
                    break;
                }
                name2M29860j = classIdM39641b.m29860j();
                Intrinsics3.m34266f(name2M29860j, "getShortClassName(...)");
            } while (!((DeserializedPackageFragment) packageFragmentDescriptor).m39687H0(name2M29860j));
            PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) next;
            if (packageFragmentDescriptor2 == null) {
                return null;
            }
            context5 context5Var = this.f41592a;
            C7976t c7976tM26647i1 = c7959cM39632b.m26647i1();
            Intrinsics3.m34266f(c7976tM26647i1, "getTypeTable(...)");
            TypeTable typeTable = new TypeTable(c7976tM26647i1);
            VersionRequirement.a aVar2 = VersionRequirement.f31995b;
            C7979w c7979wM26649k1 = c7959cM39632b.m26649k1();
            Intrinsics3.m34266f(c7979wM26649k1, "getVersionRequirementTable(...)");
            context6VarM39646a = context5Var.m39646a(packageFragmentDescriptor2, nameResolverM39631a, typeTable, aVar2.m28709a(c7979wM26649k1), binaryVersionM39633c, null);
        }
        return new DeserializedClassDescriptor(context6VarM39646a, c7959cM39632b, nameResolverM39631a, binaryVersionM39633c, sourceElementM39634d);
    }

    /* JADX INFO: renamed from: d */
    public final ClassDescriptor m39639d(ClassId classId, ClassData classData) {
        Intrinsics3.m34267g(classId, "classId");
        return this.f41593b.invoke(new a(classId, classData));
    }
}
