package p242a7;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Set;
import p327h7.InterfaceC5530g;
import p327h7.InterfaceC5544u;
import p417q7.ClassId;
import p417q7.FqName;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.p, reason: use source file name */
/* JADX INFO: compiled from: JavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface JavaClassFinder {
    /* JADX INFO: renamed from: a */
    Set<String> mo7370a(FqName fqName);

    /* JADX INFO: renamed from: b */
    InterfaceC5530g mo7371b(a aVar);

    /* JADX INFO: renamed from: c */
    InterfaceC5544u mo7372c(FqName fqName, boolean z9);

    /* JADX INFO: renamed from: a7.p$a */
    /* JADX INFO: compiled from: JavaClassFinder.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ClassId f7072a;

        /* JADX INFO: renamed from: b */
        public final byte[] f7073b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC5530g f7074c;

        public a(ClassId classId, byte[] bArr, InterfaceC5530g interfaceC5530g) {
            Intrinsics.m19859f(classId, "classId");
            this.f7072a = classId;
            this.f7073b = bArr;
            this.f7074c = interfaceC5530g;
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m8854a() {
            return this.f7072a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m19854a(this.f7072a, aVar.f7072a) && Intrinsics.m19854a(this.f7073b, aVar.f7073b) && Intrinsics.m19854a(this.f7074c, aVar.f7074c);
        }

        public int hashCode() {
            int iHashCode = this.f7072a.hashCode() * 31;
            byte[] bArr = this.f7073b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            InterfaceC5530g interfaceC5530g = this.f7074c;
            return iHashCode2 + (interfaceC5530g != null ? interfaceC5530g.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f7072a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f7073b) + ", outerClass=" + this.f7074c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }

        public /* synthetic */ a(ClassId classId, byte[] bArr, InterfaceC5530g interfaceC5530g, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(classId, (i9 & 2) != 0 ? null : bArr, (i9 & 4) != 0 ? null : interfaceC5530g);
        }
    }
}
