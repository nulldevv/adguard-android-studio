package p142P6;

import ch.qos.logback.core.CoreConstants;
import p133O6.StandardNames;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P6.f, reason: use source file name */
/* JADX INFO: compiled from: FunctionTypeKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class FunctionTypeKind {

    /* JADX INFO: renamed from: a */
    public final FqName f4463a;

    /* JADX INFO: renamed from: b */
    public final String f4464b;

    /* JADX INFO: renamed from: c */
    public final boolean f4465c;

    /* JADX INFO: renamed from: d */
    public final ClassId f4466d;

    /* JADX INFO: renamed from: P6.f$a */
    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class a extends FunctionTypeKind {

        /* JADX INFO: renamed from: e */
        public static final a f4467e = new a();

        public a() {
            super(StandardNames.f4086y, "Function", false, null);
        }
    }

    /* JADX INFO: renamed from: P6.f$b */
    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class b extends FunctionTypeKind {

        /* JADX INFO: renamed from: e */
        public static final b f4468e = new b();

        public b() {
            super(StandardNames.f4083v, "KFunction", true, null);
        }
    }

    /* JADX INFO: renamed from: P6.f$c */
    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class c extends FunctionTypeKind {

        /* JADX INFO: renamed from: e */
        public static final c f4469e = new c();

        public c() {
            super(StandardNames.f4083v, "KSuspendFunction", true, null);
        }
    }

    /* JADX INFO: renamed from: P6.f$d */
    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class d extends FunctionTypeKind {

        /* JADX INFO: renamed from: e */
        public static final d f4470e = new d();

        public d() {
            super(StandardNames.f4078q, "SuspendFunction", false, null);
        }
    }

    public FunctionTypeKind(FqName packageFqName, String classNamePrefix, boolean z9, ClassId classId) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        Intrinsics.m19859f(classNamePrefix, "classNamePrefix");
        this.f4463a = packageFqName;
        this.f4464b = classNamePrefix;
        this.f4465c = z9;
        this.f4466d = classId;
    }

    /* JADX INFO: renamed from: a */
    public final String m5248a() {
        return this.f4464b;
    }

    /* JADX INFO: renamed from: b */
    public final FqName m5249b() {
        return this.f4463a;
    }

    /* JADX INFO: renamed from: c */
    public final Name2 m5250c(int i9) {
        Name2 name2M23594j = Name2.m23594j(this.f4464b + i9);
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        return name2M23594j;
    }

    public String toString() {
        return this.f4463a + CoreConstants.DOT + this.f4464b + 'N';
    }
}
