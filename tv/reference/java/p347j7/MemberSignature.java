package p347j7;

import ch.qos.logback.core.CoreConstants;
import p007A6.JvmPlatformAnnotations;
import p376m6.NoWhenBranchMatchedException;
import p387n7.NameResolver;
import p397o7.JvmProtoBuf;
import p407p7.JvmMemberSignature;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j7.w, reason: use source file name */
/* JADX INFO: compiled from: MemberSignature.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MemberSignature {

    /* JADX INFO: renamed from: b */
    public static final a f16400b = new a(null);

    /* JADX INFO: renamed from: a */
    public final String f16401a;

    /* JADX INFO: renamed from: j7.w$a */
    /* JADX INFO: compiled from: MemberSignature.kt */
    public static final class a {
        public a() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final MemberSignature m19019a(String name, String desc) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(desc, "desc");
            return new MemberSignature(name + '#' + desc, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final MemberSignature m19020b(JvmMemberSignature signature) {
            Intrinsics.m19859f(signature, "signature");
            if (signature instanceof JvmMemberSignature.b) {
                return m19022d(signature.mo23209c(), signature.mo23208b());
            }
            if (signature instanceof JvmMemberSignature.a) {
                return m19019a(signature.mo23209c(), signature.mo23208b());
            }
            throw new NoWhenBranchMatchedException();
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: c */
        public final MemberSignature m19021c(NameResolver nameResolver, JvmProtoBuf.c signature) {
            Intrinsics.m19859f(nameResolver, "nameResolver");
            Intrinsics.m19859f(signature, "signature");
            return m19022d(nameResolver.getString(signature.m22770x()), nameResolver.getString(signature.m22769w()));
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final MemberSignature m19022d(String name, String desc) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(desc, "desc");
            return new MemberSignature(name + desc, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: e */
        public final MemberSignature m19023e(MemberSignature signature, int i9) {
            Intrinsics.m19859f(signature, "signature");
            return new MemberSignature(signature.m19018a() + '@' + i9, null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ MemberSignature(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m19018a() {
        return this.f16401a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemberSignature) && Intrinsics.m19854a(this.f16401a, ((MemberSignature) obj).f16401a);
    }

    public int hashCode() {
        return this.f16401a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f16401a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public MemberSignature(String str) {
        this.f16401a = str;
    }
}
