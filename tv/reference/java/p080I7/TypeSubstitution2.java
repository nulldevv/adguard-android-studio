package p080I7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p007A6.JvmPlatformAnnotations;
import p160R6.TypeParameterDescriptor;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I7.i0, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TypeSubstitution2 extends TypeSubstitution3 {

    /* JADX INFO: renamed from: c */
    public static final a f2300c = new a(null);

    /* JADX INFO: renamed from: I7.i0$a */
    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a {

        /* JADX INFO: renamed from: I7.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TypeSubstitution.kt */
        public static final class C7686a extends TypeSubstitution2 {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Map<TypeConstructor, TypeProjection> f2301d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f2302e;

            /* JADX WARN: Multi-variable type inference failed */
            public C7686a(Map<TypeConstructor, ? extends TypeProjection> map, boolean z9) {
                this.f2301d = map;
                this.f2302e = z9;
            }

            @Override // p080I7.TypeSubstitution3
            /* JADX INFO: renamed from: a */
            public boolean mo2721a() {
                return this.f2302e;
            }

            @Override // p080I7.TypeSubstitution3
            /* JADX INFO: renamed from: f */
            public boolean mo2509f() {
                return this.f2301d.isEmpty();
            }

            @Override // p080I7.TypeSubstitution2
            /* JADX INFO: renamed from: k */
            public TypeProjection mo2582k(TypeConstructor key) {
                Intrinsics.m19859f(key, "key");
                return this.f2301d.get(key);
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ TypeSubstitution2 m2716e(a aVar, Map map, boolean z9, int i9, Object obj) {
            if ((i9 & 2) != 0) {
                z9 = false;
            }
            return aVar.m2720d(map, z9);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final TypeSubstitution3 m2717a(KotlinType2 kotlinType) {
            Intrinsics.m19859f(kotlinType, "kotlinType");
            return m2718b(kotlinType.mo2485J0(), kotlinType.mo2483H0());
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final TypeSubstitution3 m2718b(TypeConstructor typeConstructor, List<? extends TypeProjection> arguments) {
            Intrinsics.m19859f(typeConstructor, "typeConstructor");
            Intrinsics.m19859f(arguments, "arguments");
            List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
            Intrinsics.m19858e(parameters, "getParameters(...)");
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) _Collections.m21936z0(parameters);
            if (typeParameterDescriptor == null || !typeParameterDescriptor.mo5794j0()) {
                return new TypeSubstitution(parameters, arguments);
            }
            List<TypeParameterDescriptor> parameters2 = typeConstructor.getParameters();
            Intrinsics.m19858e(parameters2, "getParameters(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters2, 10));
            Iterator<T> it = parameters2.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).mo1811h());
            }
            return m2716e(this, Maps2.m21997s(_Collections.m21918h1(arrayList, arguments)), false, 2, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: c */
        public final TypeSubstitution2 m2719c(Map<TypeConstructor, ? extends TypeProjection> map) {
            Intrinsics.m19859f(map, "map");
            return m2716e(this, map, false, 2, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final TypeSubstitution2 m2720d(Map<TypeConstructor, ? extends TypeProjection> map, boolean z9) {
            Intrinsics.m19859f(map, "map");
            return new C7686a(map, z9);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final TypeSubstitution3 m2714i(TypeConstructor typeConstructor, List<? extends TypeProjection> list) {
        return f2300c.m2718b(typeConstructor, list);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: j */
    public static final TypeSubstitution2 m2715j(Map<TypeConstructor, ? extends TypeProjection> map) {
        return f2300c.m2719c(map);
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: e */
    public TypeProjection mo2508e(KotlinType2 key) {
        Intrinsics.m19859f(key, "key");
        return mo2582k(key.mo2485J0());
    }

    /* JADX INFO: renamed from: k */
    public abstract TypeProjection mo2582k(TypeConstructor typeConstructor);
}
