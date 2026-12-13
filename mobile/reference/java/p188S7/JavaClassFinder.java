package p188S7;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;
import java.util.Set;
import p258Z7.InterfaceC2681g;
import p258Z7.InterfaceC2695u;
import p368i8.ClassId;
import p368i8.FqName;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.p, reason: use source file name */
/* JADX INFO: compiled from: JavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface JavaClassFinder {
    /* JADX INFO: renamed from: a */
    InterfaceC2681g mo9301a(a aVar);

    /* JADX INFO: renamed from: b */
    Set<String> mo9302b(FqName fqName);

    /* JADX INFO: renamed from: c */
    InterfaceC2695u mo9303c(FqName fqName, boolean z9);

    /* JADX INFO: renamed from: S7.p$a */
    /* JADX INFO: compiled from: JavaClassFinder.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ClassId f9508a;

        /* JADX INFO: renamed from: b */
        public final byte[] f9509b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC2681g f9510c;

        public a(ClassId classId, byte[] bArr, InterfaceC2681g interfaceC2681g) {
            Intrinsics3.m34267g(classId, "classId");
            this.f9508a = classId;
            this.f9509b = bArr;
            this.f9510c = interfaceC2681g;
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m10983a() {
            return this.f9508a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics3.m34262b(this.f9508a, aVar.f9508a) && Intrinsics3.m34262b(this.f9509b, aVar.f9509b) && Intrinsics3.m34262b(this.f9510c, aVar.f9510c);
        }

        public int hashCode() {
            int iHashCode = this.f9508a.hashCode() * 31;
            byte[] bArr = this.f9509b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            InterfaceC2681g interfaceC2681g = this.f9510c;
            return iHashCode2 + (interfaceC2681g != null ? interfaceC2681g.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f9508a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f9509b) + ", outerClass=" + this.f9510c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }

        public /* synthetic */ a(ClassId classId, byte[] bArr, InterfaceC2681g interfaceC2681g, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(classId, (i10 & 2) != 0 ? null : bArr, (i10 & 4) != 0 ? null : interfaceC2681g);
        }
    }
}
