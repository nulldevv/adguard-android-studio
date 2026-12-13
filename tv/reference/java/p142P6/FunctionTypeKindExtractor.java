package p142P6;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p417q7.FqName;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P6.g, reason: use source file name */
/* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FunctionTypeKindExtractor {

    /* JADX INFO: renamed from: c */
    public static final a f4471c = new a(null);

    /* JADX INFO: renamed from: d */
    public static final FunctionTypeKindExtractor f4472d = new FunctionTypeKindExtractor(Collections5.m22328p(FunctionTypeKind.a.f4467e, FunctionTypeKind.d.f4470e, FunctionTypeKind.b.f4468e, FunctionTypeKind.c.f4469e));

    /* JADX INFO: renamed from: a */
    public final List<FunctionTypeKind> f4473a;

    /* JADX INFO: renamed from: b */
    public final Map<FqName, List<FunctionTypeKind>> f4474b;

    /* JADX INFO: renamed from: P6.g$a */
    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final FunctionTypeKindExtractor m5255a() {
            return FunctionTypeKindExtractor.f4472d;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: P6.g$b */
    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final FunctionTypeKind f4475a;

        /* JADX INFO: renamed from: b */
        public final int f4476b;

        public b(FunctionTypeKind kind, int i9) {
            Intrinsics.m19859f(kind, "kind");
            this.f4475a = kind;
            this.f4476b = i9;
        }

        /* JADX INFO: renamed from: a */
        public final FunctionTypeKind m5256a() {
            return this.f4475a;
        }

        /* JADX INFO: renamed from: b */
        public final int m5257b() {
            return this.f4476b;
        }

        /* JADX INFO: renamed from: c */
        public final FunctionTypeKind m5258c() {
            return this.f4475a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m19854a(this.f4475a, bVar.f4475a) && this.f4476b == bVar.f4476b;
        }

        public int hashCode() {
            return (this.f4475a.hashCode() * 31) + Integer.hashCode(this.f4476b);
        }

        public String toString() {
            return "KindWithArity(kind=" + this.f4475a + ", arity=" + this.f4476b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FunctionTypeKindExtractor(List<? extends FunctionTypeKind> kinds) {
        Intrinsics.m19859f(kinds, "kinds");
        this.f4473a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            FqName fqNameM5249b = ((FunctionTypeKind) obj).m5249b();
            Object arrayList = linkedHashMap.get(fqNameM5249b);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(fqNameM5249b, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f4474b = linkedHashMap;
    }

    /* JADX INFO: renamed from: b */
    public final FunctionTypeKind m5252b(FqName packageFqName, String className) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        Intrinsics.m19859f(className, "className");
        b bVarM5253c = m5253c(packageFqName, className);
        if (bVarM5253c != null) {
            return bVarM5253c.m5258c();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final b m5253c(FqName packageFqName, String className) {
        Intrinsics.m19859f(packageFqName, "packageFqName");
        Intrinsics.m19859f(className, "className");
        List<FunctionTypeKind> list = this.f4474b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (FunctionTypeKind functionTypeKind : list) {
            if (StringsJVM.m7134K(className, functionTypeKind.m5248a(), false, 2, null)) {
                String strSubstring = className.substring(functionTypeKind.m5248a().length());
                Intrinsics.m19858e(strSubstring, "substring(...)");
                Integer numM5254d = m5254d(strSubstring);
                if (numM5254d != null) {
                    return new b(functionTypeKind, numM5254d.intValue());
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Integer m5254d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            int iCharAt = str.charAt(i10) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i9 = (i9 * 10) + iCharAt;
        }
        return Integer.valueOf(i9);
    }
}
