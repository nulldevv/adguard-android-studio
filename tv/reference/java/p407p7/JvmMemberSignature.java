package p407p7;

import ch.qos.logback.core.CoreConstants;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p7.d, reason: use source file name */
/* JADX INFO: compiled from: JvmMemberSignature.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class JvmMemberSignature {

    /* JADX INFO: renamed from: p7.d$a */
    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class a extends JvmMemberSignature {

        /* JADX INFO: renamed from: a */
        public final String f19508a;

        /* JADX INFO: renamed from: b */
        public final String f19509b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String name, String desc) {
            super(null);
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(desc, "desc");
            this.f19508a = name;
            this.f19509b = desc;
        }

        @Override // p407p7.JvmMemberSignature
        /* JADX INFO: renamed from: a */
        public String mo23207a() {
            return mo23209c() + CoreConstants.COLON_CHAR + mo23208b();
        }

        @Override // p407p7.JvmMemberSignature
        /* JADX INFO: renamed from: b */
        public String mo23208b() {
            return this.f19509b;
        }

        @Override // p407p7.JvmMemberSignature
        /* JADX INFO: renamed from: c */
        public String mo23209c() {
            return this.f19508a;
        }

        /* JADX INFO: renamed from: d */
        public final String m23210d() {
            return this.f19508a;
        }

        /* JADX INFO: renamed from: e */
        public final String m23211e() {
            return this.f19509b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m19854a(this.f19508a, aVar.f19508a) && Intrinsics.m19854a(this.f19509b, aVar.f19509b);
        }

        public int hashCode() {
            return (this.f19508a.hashCode() * 31) + this.f19509b.hashCode();
        }
    }

    /* JADX INFO: renamed from: p7.d$b */
    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class b extends JvmMemberSignature {

        /* JADX INFO: renamed from: a */
        public final String f19510a;

        /* JADX INFO: renamed from: b */
        public final String f19511b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String name, String desc) {
            super(null);
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(desc, "desc");
            this.f19510a = name;
            this.f19511b = desc;
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ b m23212e(b bVar, String str, String str2, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                str = bVar.f19510a;
            }
            if ((i9 & 2) != 0) {
                str2 = bVar.f19511b;
            }
            return bVar.m23213d(str, str2);
        }

        @Override // p407p7.JvmMemberSignature
        /* JADX INFO: renamed from: a */
        public String mo23207a() {
            return mo23209c() + mo23208b();
        }

        @Override // p407p7.JvmMemberSignature
        /* JADX INFO: renamed from: b */
        public String mo23208b() {
            return this.f19511b;
        }

        @Override // p407p7.JvmMemberSignature
        /* JADX INFO: renamed from: c */
        public String mo23209c() {
            return this.f19510a;
        }

        /* JADX INFO: renamed from: d */
        public final b m23213d(String name, String desc) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(desc, "desc");
            return new b(name, desc);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m19854a(this.f19510a, bVar.f19510a) && Intrinsics.m19854a(this.f19511b, bVar.f19511b);
        }

        public int hashCode() {
            return (this.f19510a.hashCode() * 31) + this.f19511b.hashCode();
        }
    }

    public JvmMemberSignature() {
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo23207a();

    /* JADX INFO: renamed from: b */
    public abstract String mo23208b();

    /* JADX INFO: renamed from: c */
    public abstract String mo23209c();

    public final String toString() {
        return mo23207a();
    }

    public /* synthetic */ JvmMemberSignature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
