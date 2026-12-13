package p284b8;

import p467r8.JvmPrimitiveType;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.o, reason: use source file name */
/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class methodSignatureMapping2 {

    /* JADX INFO: renamed from: a */
    public static final b f14413a = new b(null);

    /* JADX INFO: renamed from: b */
    public static final d f14414b = new d(JvmPrimitiveType.BOOLEAN);

    /* JADX INFO: renamed from: c */
    public static final d f14415c = new d(JvmPrimitiveType.CHAR);

    /* JADX INFO: renamed from: d */
    public static final d f14416d = new d(JvmPrimitiveType.BYTE);

    /* JADX INFO: renamed from: e */
    public static final d f14417e = new d(JvmPrimitiveType.SHORT);

    /* JADX INFO: renamed from: f */
    public static final d f14418f = new d(JvmPrimitiveType.INT);

    /* JADX INFO: renamed from: g */
    public static final d f14419g = new d(JvmPrimitiveType.FLOAT);

    /* JADX INFO: renamed from: h */
    public static final d f14420h = new d(JvmPrimitiveType.LONG);

    /* JADX INFO: renamed from: i */
    public static final d f14421i = new d(JvmPrimitiveType.DOUBLE);

    /* JADX INFO: renamed from: b8.o$a */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class a extends methodSignatureMapping2 {

        /* JADX INFO: renamed from: j */
        public final methodSignatureMapping2 f14422j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(methodSignatureMapping2 elementType) {
            super(null);
            Intrinsics3.m34267g(elementType, "elementType");
            this.f14422j = elementType;
        }

        /* JADX INFO: renamed from: i */
        public final methodSignatureMapping2 m15832i() {
            return this.f14422j;
        }
    }

    /* JADX INFO: renamed from: b8.o$b */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final d m15833a() {
            return methodSignatureMapping2.f14414b;
        }

        /* JADX INFO: renamed from: b */
        public final d m15834b() {
            return methodSignatureMapping2.f14416d;
        }

        /* JADX INFO: renamed from: c */
        public final d m15835c() {
            return methodSignatureMapping2.f14415c;
        }

        /* JADX INFO: renamed from: d */
        public final d m15836d() {
            return methodSignatureMapping2.f14421i;
        }

        /* JADX INFO: renamed from: e */
        public final d m15837e() {
            return methodSignatureMapping2.f14419g;
        }

        /* JADX INFO: renamed from: f */
        public final d m15838f() {
            return methodSignatureMapping2.f14418f;
        }

        /* JADX INFO: renamed from: g */
        public final d m15839g() {
            return methodSignatureMapping2.f14420h;
        }

        /* JADX INFO: renamed from: h */
        public final d m15840h() {
            return methodSignatureMapping2.f14417e;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b8.o$c */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class c extends methodSignatureMapping2 {

        /* JADX INFO: renamed from: j */
        public final String f14423j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String internalName) {
            super(null);
            Intrinsics3.m34267g(internalName, "internalName");
            this.f14423j = internalName;
        }

        /* JADX INFO: renamed from: i */
        public final String m15841i() {
            return this.f14423j;
        }
    }

    /* JADX INFO: renamed from: b8.o$d */
    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class d extends methodSignatureMapping2 {

        /* JADX INFO: renamed from: j */
        public final JvmPrimitiveType f14424j;

        public d(JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.f14424j = jvmPrimitiveType;
        }

        /* JADX INFO: renamed from: i */
        public final JvmPrimitiveType m15842i() {
            return this.f14424j;
        }
    }

    public methodSignatureMapping2() {
    }

    public String toString() {
        return methodSignatureMapping3.f14425a.mo15843a(this);
    }

    public /* synthetic */ methodSignatureMapping2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
