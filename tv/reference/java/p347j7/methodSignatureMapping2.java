package p347j7;

import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.o, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class methodSignatureMapping2 {

    /* JADX INFO: renamed from: a */
    public static final b f16378a = new b(null);

    /* JADX INFO: renamed from: b */
    public static final d f16379b = new d(JvmPrimitiveType.BOOLEAN);

    /* JADX INFO: renamed from: c */
    public static final d f16380c = new d(JvmPrimitiveType.CHAR);

    /* JADX INFO: renamed from: d */
    public static final d f16381d = new d(JvmPrimitiveType.BYTE);

    /* JADX INFO: renamed from: e */
    public static final d f16382e = new d(JvmPrimitiveType.SHORT);

    /* JADX INFO: renamed from: f */
    public static final d f16383f = new d(JvmPrimitiveType.INT);

    /* JADX INFO: renamed from: g */
    public static final d f16384g = new d(JvmPrimitiveType.FLOAT);

    /* JADX INFO: renamed from: h */
    public static final d f16385h = new d(JvmPrimitiveType.LONG);

    /* JADX INFO: renamed from: i */
    public static final d f16386i = new d(JvmPrimitiveType.DOUBLE);

    /* JADX INFO: renamed from: j7.o$a */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class a extends methodSignatureMapping2 {

        /* JADX INFO: renamed from: j */
        public final methodSignatureMapping2 f16387j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(methodSignatureMapping2 elementType) {
            super(null);
            Intrinsics.m19859f(elementType, "elementType");
            this.f16387j = elementType;
        }

        /* JADX INFO: renamed from: i */
        public final methodSignatureMapping2 m18989i() {
            return this.f16387j;
        }
    }

    /* JADX INFO: renamed from: j7.o$b */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final d m18990a() {
            return methodSignatureMapping2.f16379b;
        }

        /* JADX INFO: renamed from: b */
        public final d m18991b() {
            return methodSignatureMapping2.f16381d;
        }

        /* JADX INFO: renamed from: c */
        public final d m18992c() {
            return methodSignatureMapping2.f16380c;
        }

        /* JADX INFO: renamed from: d */
        public final d m18993d() {
            return methodSignatureMapping2.f16386i;
        }

        /* JADX INFO: renamed from: e */
        public final d m18994e() {
            return methodSignatureMapping2.f16384g;
        }

        /* JADX INFO: renamed from: f */
        public final d m18995f() {
            return methodSignatureMapping2.f16383f;
        }

        /* JADX INFO: renamed from: g */
        public final d m18996g() {
            return methodSignatureMapping2.f16385h;
        }

        /* JADX INFO: renamed from: h */
        public final d m18997h() {
            return methodSignatureMapping2.f16382e;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: j7.o$c */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class c extends methodSignatureMapping2 {

        /* JADX INFO: renamed from: j */
        public final String f16388j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String internalName) {
            super(null);
            Intrinsics.m19859f(internalName, "internalName");
            this.f16388j = internalName;
        }

        /* JADX INFO: renamed from: i */
        public final String m18998i() {
            return this.f16388j;
        }
    }

    /* JADX INFO: renamed from: j7.o$d */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class d extends methodSignatureMapping2 {

        /* JADX INFO: renamed from: j */
        public final JvmPrimitiveType f16389j;

        public d(JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.f16389j = jvmPrimitiveType;
        }

        /* JADX INFO: renamed from: i */
        public final JvmPrimitiveType m18999i() {
            return this.f16389j;
        }
    }

    public methodSignatureMapping2() {
    }

    public String toString() {
        return methodSignatureMapping3.f16390a.mo19000a(this);
    }

    public /* synthetic */ methodSignatureMapping2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
