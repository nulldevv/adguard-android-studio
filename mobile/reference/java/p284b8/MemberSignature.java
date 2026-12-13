package p284b8;

import ch.qos.logback.core.CoreConstants;
import p323e7.NoWhenBranchMatchedException;
import p335f8.NameResolver;
import p346g8.JvmProtoBuf;
import p357h8.JvmMemberSignature;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: b8.w, reason: use source file name */
/* JADX INFO: compiled from: MemberSignature.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MemberSignature {

    /* JADX INFO: renamed from: b */
    public static final a f14435b = new a(null);

    /* JADX INFO: renamed from: a */
    public final String f14436a;

    /* JADX INFO: renamed from: b8.w$a */
    /* JADX INFO: compiled from: MemberSignature.kt */
    public static final class a {
        public a() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final MemberSignature m15862a(String name, String desc) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(desc, "desc");
            return new MemberSignature(name + '#' + desc, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final MemberSignature m15863b(JvmMemberSignature signature) {
            Intrinsics3.m34267g(signature, "signature");
            if (signature instanceof JvmMemberSignature.b) {
                return m15865d(signature.mo29609c(), signature.mo29608b());
            }
            if (signature instanceof JvmMemberSignature.a) {
                return m15862a(signature.mo29609c(), signature.mo29608b());
            }
            throw new NoWhenBranchMatchedException();
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: c */
        public final MemberSignature m15864c(NameResolver nameResolver, JvmProtoBuf.c signature) {
            Intrinsics3.m34267g(nameResolver, "nameResolver");
            Intrinsics3.m34267g(signature, "signature");
            return m15865d(nameResolver.getString(signature.m29226x()), nameResolver.getString(signature.m29225w()));
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final MemberSignature m15865d(String name, String desc) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(desc, "desc");
            return new MemberSignature(name + desc, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: e */
        public final MemberSignature m15866e(MemberSignature signature, int i10) {
            Intrinsics3.m34267g(signature, "signature");
            return new MemberSignature(signature.m15861a() + '@' + i10, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MemberSignature(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m15861a() {
        return this.f14436a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemberSignature) && Intrinsics3.m34262b(this.f14436a, ((MemberSignature) obj).f14436a);
    }

    public int hashCode() {
        return this.f14436a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f14436a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public MemberSignature(String str) {
        this.f14436a = str;
    }
}
