package p009A8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p098J7.TypeParameterDescriptor;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Collections;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: A8.i0, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TypeSubstitution2 extends TypeSubstitution3 {

    /* JADX INFO: renamed from: c */
    public static final a f383c = new a(null);

    /* JADX INFO: renamed from: A8.i0$a */
    /* JADX INFO: compiled from: TypeSubstitution.kt */
    public static final class a {

        /* JADX INFO: renamed from: A8.i0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TypeSubstitution.kt */
        public static final class C10837a extends TypeSubstitution2 {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Map<TypeConstructor, TypeProjection> f384d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f385e;

            /* JADX WARN: Multi-variable type inference failed */
            public C10837a(Map<TypeConstructor, ? extends TypeProjection> map, boolean z9) {
                this.f384d = map;
                this.f385e = z9;
            }

            @Override // p009A8.TypeSubstitution3
            /* JADX INFO: renamed from: a */
            public boolean mo494a() {
                return this.f385e;
            }

            @Override // p009A8.TypeSubstitution3
            /* JADX INFO: renamed from: f */
            public boolean mo277f() {
                return this.f384d.isEmpty();
            }

            @Override // p009A8.TypeSubstitution2
            /* JADX INFO: renamed from: k */
            public TypeProjection mo352k(TypeConstructor key) {
                Intrinsics3.m34267g(key, "key");
                return this.f384d.get(key);
            }
        }

        public a() {
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ TypeSubstitution2 m489e(a aVar, Map map, boolean z9, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z9 = false;
            }
            return aVar.m493d(map, z9);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final TypeSubstitution3 m490a(KotlinType2 kotlinType) {
            Intrinsics3.m34267g(kotlinType, "kotlinType");
            return m491b(kotlinType.mo253J0(), kotlinType.mo251H0());
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final TypeSubstitution3 m491b(TypeConstructor typeConstructor, List<? extends TypeProjection> arguments) {
            Intrinsics3.m34267g(typeConstructor, "typeConstructor");
            Intrinsics3.m34267g(arguments, "arguments");
            List<TypeParameterDescriptor> parameters = typeConstructor.getParameters();
            Intrinsics3.m34266f(parameters, "getParameters(...)");
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) _Collections.m28227y0(parameters);
            if (typeParameterDescriptor == null || !typeParameterDescriptor.mo6910g0()) {
                return new TypeSubstitution(parameters, arguments);
            }
            List<TypeParameterDescriptor> parameters2 = typeConstructor.getParameters();
            Intrinsics3.m34266f(parameters2, "getParameters(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters2, 10));
            Iterator<T> it = parameters2.iterator();
            while (it.hasNext()) {
                arrayList.add(((TypeParameterDescriptor) it.next()).mo4437h());
            }
            return m489e(this, Maps2.m28289s(_Collections.m28210h1(arrayList, arguments)), false, 2, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: c */
        public final TypeSubstitution2 m492c(Map<TypeConstructor, ? extends TypeProjection> map) {
            Intrinsics3.m34267g(map, "map");
            return m489e(this, map, false, 2, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final TypeSubstitution2 m493d(Map<TypeConstructor, ? extends TypeProjection> map, boolean z9) {
            Intrinsics3.m34267g(map, "map");
            return new C10837a(map, z9);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: i */
    public static final TypeSubstitution3 m487i(TypeConstructor typeConstructor, List<? extends TypeProjection> list) {
        return f383c.m491b(typeConstructor, list);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: j */
    public static final TypeSubstitution2 m488j(Map<TypeConstructor, ? extends TypeProjection> map) {
        return f383c.m492c(map);
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: e */
    public TypeProjection mo276e(KotlinType2 key) {
        Intrinsics3.m34267g(key, "key");
        return mo352k(key.mo253J0());
    }

    /* JADX INFO: renamed from: k */
    public abstract TypeProjection mo352k(TypeConstructor typeConstructor);
}
