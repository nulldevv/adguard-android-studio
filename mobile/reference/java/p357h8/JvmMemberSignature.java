package p357h8;

import ch.qos.logback.core.CoreConstants;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h8.d, reason: use source file name */
/* JADX INFO: compiled from: JvmMemberSignature.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class JvmMemberSignature {

    /* JADX INFO: renamed from: h8.d$a */
    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class a extends JvmMemberSignature {

        /* JADX INFO: renamed from: a */
        public final String f32837a;

        /* JADX INFO: renamed from: b */
        public final String f32838b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String name, String desc) {
            super(null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(desc, "desc");
            this.f32837a = name;
            this.f32838b = desc;
        }

        @Override // p357h8.JvmMemberSignature
        /* JADX INFO: renamed from: a */
        public String mo29607a() {
            return mo29609c() + CoreConstants.COLON_CHAR + mo29608b();
        }

        @Override // p357h8.JvmMemberSignature
        /* JADX INFO: renamed from: b */
        public String mo29608b() {
            return this.f32838b;
        }

        @Override // p357h8.JvmMemberSignature
        /* JADX INFO: renamed from: c */
        public String mo29609c() {
            return this.f32837a;
        }

        /* JADX INFO: renamed from: d */
        public final String m29610d() {
            return this.f32837a;
        }

        /* JADX INFO: renamed from: e */
        public final String m29611e() {
            return this.f32838b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics3.m34262b(this.f32837a, aVar.f32837a) && Intrinsics3.m34262b(this.f32838b, aVar.f32838b);
        }

        public int hashCode() {
            return (this.f32837a.hashCode() * 31) + this.f32838b.hashCode();
        }
    }

    /* JADX INFO: renamed from: h8.d$b */
    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class b extends JvmMemberSignature {

        /* JADX INFO: renamed from: a */
        public final String f32839a;

        /* JADX INFO: renamed from: b */
        public final String f32840b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String name, String desc) {
            super(null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(desc, "desc");
            this.f32839a = name;
            this.f32840b = desc;
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ b m29612e(b bVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f32839a;
            }
            if ((i10 & 2) != 0) {
                str2 = bVar.f32840b;
            }
            return bVar.m29613d(str, str2);
        }

        @Override // p357h8.JvmMemberSignature
        /* JADX INFO: renamed from: a */
        public String mo29607a() {
            return mo29609c() + mo29608b();
        }

        @Override // p357h8.JvmMemberSignature
        /* JADX INFO: renamed from: b */
        public String mo29608b() {
            return this.f32840b;
        }

        @Override // p357h8.JvmMemberSignature
        /* JADX INFO: renamed from: c */
        public String mo29609c() {
            return this.f32839a;
        }

        /* JADX INFO: renamed from: d */
        public final b m29613d(String name, String desc) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(desc, "desc");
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
            return Intrinsics3.m34262b(this.f32839a, bVar.f32839a) && Intrinsics3.m34262b(this.f32840b, bVar.f32840b);
        }

        public int hashCode() {
            return (this.f32839a.hashCode() * 31) + this.f32840b.hashCode();
        }
    }

    public JvmMemberSignature() {
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo29607a();

    /* JADX INFO: renamed from: b */
    public abstract String mo29608b();

    /* JADX INFO: renamed from: c */
    public abstract String mo29609c();

    public final String toString() {
        return mo29607a();
    }

    public /* synthetic */ JvmMemberSignature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
