package p080I7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p160R6.ClassifierDescriptor;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.Z, reason: use source file name */
/* JADX INFO: compiled from: TypeAliasExpansion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAliasExpansion {

    /* JADX INFO: renamed from: e */
    public static final a f2242e = new a(null);

    /* JADX INFO: renamed from: a */
    public final TypeAliasExpansion f2243a;

    /* JADX INFO: renamed from: b */
    public final TypeAliasDescriptor f2244b;

    /* JADX INFO: renamed from: c */
    public final List<TypeProjection> f2245c;

    /* JADX INFO: renamed from: d */
    public final Map<TypeParameterDescriptor, TypeProjection> f2246d;

    /* JADX INFO: renamed from: I7.Z$a */
    /* JADX INFO: compiled from: TypeAliasExpansion.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final TypeAliasExpansion m2603a(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List<? extends TypeProjection> arguments) {
            Intrinsics.m19859f(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.m19859f(arguments, "arguments");
            List<TypeParameterDescriptor> parameters = typeAliasDescriptor.mo1811h().getParameters();
            Intrinsics.m19858e(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).mo3423a());
            }
            return new TypeAliasExpansion(typeAliasExpansion, typeAliasDescriptor, arguments, Maps2.m21997s(_Collections.m21918h1(arrayList, arguments)), null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeAliasExpansion, typeAliasDescriptor, list, map);
    }

    /* JADX INFO: renamed from: a */
    public final List<TypeProjection> m2599a() {
        return this.f2245c;
    }

    /* JADX INFO: renamed from: b */
    public final TypeAliasDescriptor m2600b() {
        return this.f2244b;
    }

    /* JADX INFO: renamed from: c */
    public final TypeProjection m2601c(TypeConstructor constructor) {
        Intrinsics.m19859f(constructor, "constructor");
        ClassifierDescriptor classifierDescriptorMo1837q = constructor.mo1837q();
        if (classifierDescriptorMo1837q instanceof TypeParameterDescriptor) {
            return this.f2246d.get(classifierDescriptorMo1837q);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2602d(TypeAliasDescriptor descriptor) {
        TypeAliasExpansion typeAliasExpansion;
        Intrinsics.m19859f(descriptor, "descriptor");
        return Intrinsics.m19854a(this.f2244b, descriptor) || ((typeAliasExpansion = this.f2243a) != null && typeAliasExpansion.m2602d(descriptor));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List<? extends TypeProjection> list, Map<TypeParameterDescriptor, ? extends TypeProjection> map) {
        this.f2243a = typeAliasExpansion;
        this.f2244b = typeAliasDescriptor;
        this.f2245c = list;
        this.f2246d = map;
    }
}
