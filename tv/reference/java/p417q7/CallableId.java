package p417q7;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p197V7.StringsJVM;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q7.a, reason: use source file name */
/* JADX INFO: compiled from: CallableId.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CallableId {

    /* JADX INFO: renamed from: e */
    public static final a f19886e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final Name2 f19887f;

    /* JADX INFO: renamed from: g */
    public static final FqName f19888g;

    /* JADX INFO: renamed from: a */
    public final FqName f19889a;

    /* JADX INFO: renamed from: b */
    public final FqName f19890b;

    /* JADX INFO: renamed from: c */
    public final Name2 f19891c;

    /* JADX INFO: renamed from: d */
    public final FqName f19892d;

    /* JADX INFO: renamed from: q7.a$a */
    /* JADX INFO: compiled from: CallableId.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Name2 name2 = SpecialNames.f19923l;
        f19887f = name2;
        FqName fqNameM23561k = FqName.m23561k(name2);
        Intrinsics.m19858e(fqNameM23561k, "topLevel(...)");
        f19888g = fqNameM23561k;
    }

    public CallableId(FqName packageName, FqName fqName, Name2 callableName, FqName fqName2) {
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(callableName, "callableName");
        this.f19889a = packageName;
        this.f19890b = fqName;
        this.f19891c = callableName;
        this.f19892d = fqName2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallableId)) {
            return false;
        }
        CallableId callableId = (CallableId) obj;
        return Intrinsics.m19854a(this.f19889a, callableId.f19889a) && Intrinsics.m19854a(this.f19890b, callableId.f19890b) && Intrinsics.m19854a(this.f19891c, callableId.f19891c) && Intrinsics.m19854a(this.f19892d, callableId.f19892d);
    }

    public int hashCode() {
        int iHashCode = this.f19889a.hashCode() * 31;
        FqName fqName = this.f19890b;
        int iHashCode2 = (((iHashCode + (fqName == null ? 0 : fqName.hashCode())) * 31) + this.f19891c.hashCode()) * 31;
        FqName fqName2 = this.f19892d;
        return iHashCode2 + (fqName2 != null ? fqName2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String strM23562b = this.f19889a.m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        sb.append(StringsJVM.m7127D(strM23562b, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
        sb.append("/");
        FqName fqName = this.f19890b;
        if (fqName != null) {
            sb.append(fqName);
            sb.append(".");
        }
        sb.append(this.f19891c);
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    public /* synthetic */ CallableId(FqName fqName, FqName fqName2, Name2 name2, FqName fqName3, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(fqName, fqName2, name2, (i9 & 8) != 0 ? null : fqName3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallableId(FqName packageName, Name2 callableName) {
        this(packageName, null, callableName, null, 8, null);
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(callableName, "callableName");
    }
}
