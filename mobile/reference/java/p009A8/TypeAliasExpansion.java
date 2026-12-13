package p009A8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p098J7.ClassifierDescriptor;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Collections;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.Z, reason: use source file name */
/* JADX INFO: compiled from: TypeAliasExpansion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeAliasExpansion {

    /* JADX INFO: renamed from: e */
    public static final a f325e = new a(null);

    /* JADX INFO: renamed from: a */
    public final TypeAliasExpansion f326a;

    /* JADX INFO: renamed from: b */
    public final TypeAliasDescriptor f327b;

    /* JADX INFO: renamed from: c */
    public final List<TypeProjection> f328c;

    /* JADX INFO: renamed from: d */
    public final Map<TypeParameterDescriptor, TypeProjection> f329d;

    /* JADX INFO: renamed from: A8.Z$a */
    /* JADX INFO: compiled from: TypeAliasExpansion.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final TypeAliasExpansion m373a(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List<? extends TypeProjection> arguments) {
            Intrinsics3.m34267g(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics3.m34267g(arguments, "arguments");
            List<TypeParameterDescriptor> parameters = typeAliasDescriptor.mo4437h().getParameters();
            Intrinsics3.m34266f(parameters, "getParameters(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
            Iterator<T> it = parameters.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).mo1426a());
            }
            return new TypeAliasExpansion(typeAliasExpansion, typeAliasDescriptor, arguments, Maps2.m28289s(_Collections.m28210h1(arrayList, arguments)), null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeAliasExpansion, typeAliasDescriptor, list, map);
    }

    /* JADX INFO: renamed from: a */
    public final List<TypeProjection> m369a() {
        return this.f328c;
    }

    /* JADX INFO: renamed from: b */
    public final TypeAliasDescriptor m370b() {
        return this.f327b;
    }

    /* JADX INFO: renamed from: c */
    public final TypeProjection m371c(TypeConstructor constructor) {
        Intrinsics3.m34267g(constructor, "constructor");
        ClassifierDescriptor classifierDescriptorMo290r = constructor.mo290r();
        if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
            return this.f329d.get(classifierDescriptorMo290r);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m372d(TypeAliasDescriptor descriptor) {
        TypeAliasExpansion typeAliasExpansion;
        Intrinsics3.m34267g(descriptor, "descriptor");
        return Intrinsics3.m34262b(this.f327b, descriptor) || ((typeAliasExpansion = this.f326a) != null && typeAliasExpansion.m372d(descriptor));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TypeAliasExpansion(TypeAliasExpansion typeAliasExpansion, TypeAliasDescriptor typeAliasDescriptor, List<? extends TypeProjection> list, Map<TypeParameterDescriptor, ? extends TypeProjection> map) {
        this.f326a = typeAliasExpansion;
        this.f327b = typeAliasDescriptor;
        this.f328c = list;
        this.f329d = map;
    }
}
