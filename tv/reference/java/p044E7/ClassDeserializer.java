package p044E7;

import java.util.Iterator;
import java.util.Set;
import p062G7.DeserializedClassDescriptor;
import p133O6.StandardNames;
import p160R6.ClassDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageFragmentProvider;
import p160R6.PackageFragmentProvider2;
import p160R6.SourceElement;
import p178T6.ClassDescriptorFactory;
import p367l7.C6529c;
import p367l7.C6546t;
import p367l7.C6549w;
import p386n6.SetsJVM;
import p387n7.BinaryVersion;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.VersionRequirement;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E7.i, reason: use source file name */
/* JADX INFO: compiled from: ClassDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassDeserializer {

    /* JADX INFO: renamed from: c */
    public static final b f1048c = new b(null);

    /* JADX INFO: renamed from: d */
    public static final Set<ClassId> f1049d = SetsJVM.m22028c(ClassId.m23550m(StandardNames.a.f4132d.m23583l()));

    /* JADX INFO: renamed from: a */
    public final context f1050a;

    /* JADX INFO: renamed from: b */
    public final Function1<a, ClassDescriptor> f1051b;

    /* JADX INFO: renamed from: E7.i$a */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ClassId f1052a;

        /* JADX INFO: renamed from: b */
        public final ClassData f1053b;

        public a(ClassId classId, ClassData classData) {
            Intrinsics.m19859f(classId, "classId");
            this.f1052a = classId;
            this.f1053b = classData;
        }

        /* JADX INFO: renamed from: a */
        public final ClassData m1276a() {
            return this.f1053b;
        }

        /* JADX INFO: renamed from: b */
        public final ClassId m1277b() {
            return this.f1052a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && Intrinsics.m19854a(this.f1052a, ((a) obj).f1052a);
        }

        public int hashCode() {
            return this.f1052a.hashCode();
        }
    }

    /* JADX INFO: renamed from: E7.i$b */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final Set<ClassId> m1278a() {
            return ClassDeserializer.f1049d;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: E7.i$c */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class c extends Lambda implements Function1<a, ClassDescriptor> {
        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ClassDescriptor invoke(a key) {
            Intrinsics.m19859f(key, "key");
            return ClassDeserializer.this.m1274c(key);
        }
    }

    public ClassDeserializer(context components) {
        Intrinsics.m19859f(components, "components");
        this.f1050a = components;
        this.f1051b = components.m1302u().mo2310i(new c());
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ClassDescriptor m1273e(ClassDeserializer classDeserializer, ClassId classId, ClassData classData, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            classData = null;
        }
        return classDeserializer.m1275d(classId, classData);
    }

    /* JADX INFO: renamed from: c */
    public final ClassDescriptor m1274c(a aVar) {
        Object next;
        context2 context2VarM1282a;
        PackageFragmentDescriptor packageFragmentDescriptor;
        Name2 name2M23557j;
        ClassId classIdM1277b = aVar.m1277b();
        Iterator<ClassDescriptorFactory> it = this.f1050a.m1293l().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorMo5226c = it.next().mo5226c(classIdM1277b);
            if (classDescriptorMo5226c != null) {
                return classDescriptorMo5226c;
            }
        }
        if (f1049d.contains(classIdM1277b)) {
            return null;
        }
        ClassData classDataM1276a = aVar.m1276a();
        if (classDataM1276a == null && (classDataM1276a = this.f1050a.m1286e().mo1270a(classIdM1277b)) == null) {
            return null;
        }
        NameResolver nameResolverM1266a = classDataM1276a.m1266a();
        C6529c c6529cM1267b = classDataM1276a.m1267b();
        BinaryVersion binaryVersionM1268c = classDataM1276a.m1268c();
        SourceElement sourceElementM1269d = classDataM1276a.m1269d();
        ClassId classIdM23554g = classIdM1277b.m23554g();
        if (classIdM23554g != null) {
            ClassDescriptor classDescriptorM1273e = m1273e(this, classIdM23554g, null, 2, null);
            DeserializedClassDescriptor deserializedClassDescriptor = classDescriptorM1273e instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) classDescriptorM1273e : null;
            if (deserializedClassDescriptor == null) {
                return null;
            }
            Name2 name2M23557j2 = classIdM1277b.m23557j();
            Intrinsics.m19858e(name2M23557j2, "getShortClassName(...)");
            if (!deserializedClassDescriptor.m1809d1(name2M23557j2)) {
                return null;
            }
            context2VarM1282a = deserializedClassDescriptor.m1801W0();
        } else {
            PackageFragmentProvider packageFragmentProviderM1300s = this.f1050a.m1300s();
            FqName fqNameM23555h = classIdM1277b.m23555h();
            Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
            Iterator<T> it2 = PackageFragmentProvider2.m5772c(packageFragmentProviderM1300s, fqNameM23555h).iterator();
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
                name2M23557j = classIdM1277b.m23557j();
                Intrinsics.m19858e(name2M23557j, "getShortClassName(...)");
            } while (!((DeserializedPackageFragment) packageFragmentDescriptor).m1323H0(name2M23557j));
            PackageFragmentDescriptor packageFragmentDescriptor2 = (PackageFragmentDescriptor) next;
            if (packageFragmentDescriptor2 == null) {
                return null;
            }
            context contextVar = this.f1050a;
            C6546t c6546tM20260i1 = c6529cM1267b.m20260i1();
            Intrinsics.m19858e(c6546tM20260i1, "getTypeTable(...)");
            TypeTable typeTable = new TypeTable(c6546tM20260i1);
            VersionRequirement.a aVar2 = VersionRequirement.f18885b;
            C6549w c6549wM20262k1 = c6529cM1267b.m20262k1();
            Intrinsics.m19858e(c6549wM20262k1, "getVersionRequirementTable(...)");
            context2VarM1282a = contextVar.m1282a(packageFragmentDescriptor2, nameResolverM1266a, typeTable, aVar2.m22410a(c6549wM20262k1), binaryVersionM1268c, null);
        }
        return new DeserializedClassDescriptor(context2VarM1282a, c6529cM1267b, nameResolverM1266a, binaryVersionM1268c, sourceElementM1269d);
    }

    /* JADX INFO: renamed from: d */
    public final ClassDescriptor m1275d(ClassId classId, ClassData classData) {
        Intrinsics.m19859f(classId, "classId");
        return this.f1051b.invoke(new a(classId, classData));
    }
}
