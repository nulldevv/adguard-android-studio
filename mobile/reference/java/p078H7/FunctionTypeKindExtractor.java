package p078H7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p368i8.FqName;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H7.g, reason: use source file name */
/* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FunctionTypeKindExtractor {

    /* JADX INFO: renamed from: c */
    public static final a f3273c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final FunctionTypeKindExtractor f3274d = new FunctionTypeKindExtractor(Collections4.m28627p(FunctionTypeKind.a.f3269e, FunctionTypeKind.d.f3272e, FunctionTypeKind.b.f3270e, FunctionTypeKind.c.f3271e));

    /* JADX INFO: renamed from: a */
    public final List<FunctionTypeKind> f3275a;

    /* JADX INFO: renamed from: b */
    public final Map<FqName, List<FunctionTypeKind>> f3276b;

    /* JADX INFO: renamed from: H7.g$a */
    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final FunctionTypeKindExtractor m4458a() {
            return FunctionTypeKindExtractor.f3274d;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: H7.g$b */
    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final FunctionTypeKind f3277a;

        /* JADX INFO: renamed from: b */
        public final int f3278b;

        public b(FunctionTypeKind kind, int i10) {
            Intrinsics3.m34267g(kind, "kind");
            this.f3277a = kind;
            this.f3278b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final FunctionTypeKind m4459a() {
            return this.f3277a;
        }

        /* JADX INFO: renamed from: b */
        public final int m4460b() {
            return this.f3278b;
        }

        /* JADX INFO: renamed from: c */
        public final FunctionTypeKind m4461c() {
            return this.f3277a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics3.m34262b(this.f3277a, bVar.f3277a) && this.f3278b == bVar.f3278b;
        }

        public int hashCode() {
            return (this.f3277a.hashCode() * 31) + Integer.hashCode(this.f3278b);
        }

        public String toString() {
            return "KindWithArity(kind=" + this.f3277a + ", arity=" + this.f3278b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FunctionTypeKindExtractor(List<? extends FunctionTypeKind> kinds) {
        Intrinsics3.m34267g(kinds, "kinds");
        this.f3275a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            FqName fqNameM4452b = ((FunctionTypeKind) obj).m4452b();
            Object arrayList = linkedHashMap.get(fqNameM4452b);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(fqNameM4452b, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f3276b = linkedHashMap;
    }

    /* JADX INFO: renamed from: b */
    public final FunctionTypeKind m4455b(FqName packageFqName, String className) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        Intrinsics3.m34267g(className, "className");
        b bVarM4456c = m4456c(packageFqName, className);
        if (bVarM4456c != null) {
            return bVarM4456c.m4461c();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final b m4456c(FqName packageFqName, String className) {
        Intrinsics3.m34267g(packageFqName, "packageFqName");
        Intrinsics3.m34267g(className, "className");
        List<FunctionTypeKind> list = this.f3276b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (FunctionTypeKind functionTypeKind : list) {
            if (StringsJVM.m8988K(className, functionTypeKind.m4451a(), false, 2, null)) {
                String strSubstring = className.substring(functionTypeKind.m4451a().length());
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                Integer numM4457d = m4457d(strSubstring);
                if (numM4457d != null) {
                    return new b(functionTypeKind, numM4457d.intValue());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Integer m4457d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = str.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i10 = (i10 * 10) + iCharAt;
        }
        return Integer.valueOf(i10);
    }
}
