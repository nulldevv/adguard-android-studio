package p368i8;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p139N8.StringsJVM;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i8.a, reason: use source file name */
/* JADX INFO: compiled from: CallableId.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CallableId {

    /* JADX INFO: renamed from: e */
    public static final a f33748e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final Name2 f33749f;

    /* JADX INFO: renamed from: g */
    public static final FqName f33750g;

    /* JADX INFO: renamed from: a */
    public final FqName f33751a;

    /* JADX INFO: renamed from: b */
    public final FqName f33752b;

    /* JADX INFO: renamed from: c */
    public final Name2 f33753c;

    /* JADX INFO: renamed from: d */
    public final FqName f33754d;

    /* JADX INFO: renamed from: i8.a$a */
    /* JADX INFO: compiled from: CallableId.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Name2 name2 = SpecialNames.f33785l;
        f33749f = name2;
        FqName fqNameM29864k = FqName.m29864k(name2);
        Intrinsics3.m34266f(fqNameM29864k, "topLevel(...)");
        f33750g = fqNameM29864k;
    }

    public CallableId(FqName packageName, FqName fqName, Name2 callableName, FqName fqName2) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(callableName, "callableName");
        this.f33751a = packageName;
        this.f33752b = fqName;
        this.f33753c = callableName;
        this.f33754d = fqName2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallableId)) {
            return false;
        }
        CallableId callableId = (CallableId) obj;
        return Intrinsics3.m34262b(this.f33751a, callableId.f33751a) && Intrinsics3.m34262b(this.f33752b, callableId.f33752b) && Intrinsics3.m34262b(this.f33753c, callableId.f33753c) && Intrinsics3.m34262b(this.f33754d, callableId.f33754d);
    }

    public int hashCode() {
        int iHashCode = this.f33751a.hashCode() * 31;
        FqName fqName = this.f33752b;
        int iHashCode2 = (((iHashCode + (fqName == null ? 0 : fqName.hashCode())) * 31) + this.f33753c.hashCode()) * 31;
        FqName fqName2 = this.f33754d;
        return iHashCode2 + (fqName2 != null ? fqName2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String strM29865b = this.f33751a.m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        sb.append(StringsJVM.m8981D(strM29865b, CoreConstants.DOT, JsonPointer.SEPARATOR, false, 4, null));
        sb.append("/");
        FqName fqName = this.f33752b;
        if (fqName != null) {
            sb.append(fqName);
            sb.append(".");
        }
        sb.append(this.f33753c);
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    public /* synthetic */ CallableId(FqName fqName, FqName fqName2, Name2 name2, FqName fqName3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fqName, fqName2, name2, (i10 & 8) != 0 ? null : fqName3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallableId(FqName packageName, Name2 callableName) {
        this(packageName, null, callableName, null, 8, null);
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(callableName, "callableName");
    }
}
