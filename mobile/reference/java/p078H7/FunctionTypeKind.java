package p078H7;

import ch.qos.logback.core.CoreConstants;
import p068G7.StandardNames;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H7.f, reason: use source file name */
/* JADX INFO: compiled from: FunctionTypeKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class FunctionTypeKind {

    /* JADX INFO: renamed from: a */
    public final FqName f3265a;

    /* JADX INFO: renamed from: b */
    public final String f3266b;

    /* JADX INFO: renamed from: c */
    public final boolean f3267c;

    /* JADX INFO: renamed from: d */
    public final ClassId f3268d;

    /* JADX INFO: renamed from: H7.f$a */
    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class a extends FunctionTypeKind {

        /* JADX INFO: renamed from: e */
        public static final a f3269e = new a();

        public a() {
            super(StandardNames.f2752y, "Function", false, null);
        }
    }

    /* JADX INFO: renamed from: H7.f$b */
    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class b extends FunctionTypeKind {

        /* JADX INFO: renamed from: e */
        public static final b f3270e = new b();

        public b() {
            super(StandardNames.f2749v, "KFunction", true, null);
        }
    }

    /* JADX INFO: renamed from: H7.f$c */
    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class c extends FunctionTypeKind {

        /* JADX INFO: renamed from: e */
        public static final c f3271e = new c();

        public c() {
            super(StandardNames.f2749v, "KSuspendFunction", true, null);
        }
    }

    /* JADX INFO: renamed from: H7.f$d */
    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class d extends FunctionTypeKind {

        /* JADX INFO: renamed from: e */
        public static final d f3272e = new d();

        public d() {
            super(StandardNames.f2744q, "SuspendFunction", false, null);
        }
    }

    public FunctionTypeKind(FqName packageFqName, String classNamePrefix, boolean z9, ClassId classId) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        Intrinsics3.m34267g(classNamePrefix, "classNamePrefix");
        this.f3265a = packageFqName;
        this.f3266b = classNamePrefix;
        this.f3267c = z9;
        this.f3268d = classId;
    }

    /* JADX INFO: renamed from: a */
    public final String m4451a() {
        return this.f3266b;
    }

    /* JADX INFO: renamed from: b */
    public final FqName m4452b() {
        return this.f3265a;
    }

    /* JADX INFO: renamed from: c */
    public final Name2 m4453c(int i10) {
        Name2 name2M29897j = Name2.m29897j(this.f3266b + i10);
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        return name2M29897j;
    }

    public String toString() {
        return this.f3265a + CoreConstants.DOT + this.f3266b + 'N';
    }
}
