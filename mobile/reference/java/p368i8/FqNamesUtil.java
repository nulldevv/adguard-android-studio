package p368i8;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p139N8.StringsJVM;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i8.e, reason: use source file name */
/* JADX INFO: compiled from: FqNamesUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FqNamesUtil {

    /* JADX INFO: renamed from: i8.e$a */
    /* JADX INFO: compiled from: FqNamesUtil.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33768a;

        static {
            int[] iArr = new int[FqNamesUtil2.values().length];
            try {
                iArr[FqNamesUtil2.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FqNamesUtil2.AFTER_DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FqNamesUtil2.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33768a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <V> V m29888a(FqName fqName, Map<FqName, ? extends V> values) {
        Object next;
        Intrinsics3.m34267g(fqName, "<this>");
        Intrinsics3.m34267g(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<FqName, ? extends V> entry : values.entrySet()) {
            FqName key = entry.getKey();
            if (Intrinsics3.m34262b(fqName, key) || m29889b(fqName, key)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!(!linkedHashMap.isEmpty())) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = m29894g((FqName) ((Map.Entry) next).getKey(), fqName).m29865b().length();
                do {
                    Object next2 = it.next();
                    int length2 = m29894g((FqName) ((Map.Entry) next2).getKey(), fqName).m29865b().length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return (V) entry2.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m29889b(FqName fqName, FqName packageName) {
        Intrinsics3.m34267g(fqName, "<this>");
        Intrinsics3.m34267g(packageName, "packageName");
        return Intrinsics3.m34262b(m29893f(fqName), packageName);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m29890c(FqName fqName, FqName packageName) {
        Intrinsics3.m34267g(fqName, "<this>");
        Intrinsics3.m34267g(packageName, "packageName");
        if (Intrinsics3.m34262b(fqName, packageName) || packageName.m29867d()) {
            return true;
        }
        String strM29865b = fqName.m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        String strM29865b2 = packageName.m29865b();
        Intrinsics3.m34266f(strM29865b2, "asString(...)");
        return m29891d(strM29865b, strM29865b2);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m29891d(String str, String str2) {
        return StringsJVM.m8988K(str, str2, false, 2, null) && str.charAt(str2.length()) == '.';
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m29892e(String str) {
        if (str == null) {
            return false;
        }
        FqNamesUtil2 fqNamesUtil2 = FqNamesUtil2.BEGINNING;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            int i11 = a.f33768a[fqNamesUtil2.ordinal()];
            if (i11 == 1 || i11 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                fqNamesUtil2 = FqNamesUtil2.MIDDLE;
            } else if (i11 != 3) {
                continue;
            } else if (cCharAt == '.') {
                fqNamesUtil2 = FqNamesUtil2.AFTER_DOT;
            } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                return false;
            }
        }
        return fqNamesUtil2 != FqNamesUtil2.AFTER_DOT;
    }

    /* JADX INFO: renamed from: f */
    public static final FqName m29893f(FqName fqName) {
        Intrinsics3.m34267g(fqName, "<this>");
        if (fqName.m29867d()) {
            return null;
        }
        return fqName.m29868e();
    }

    /* JADX INFO: renamed from: g */
    public static final FqName m29894g(FqName fqName, FqName prefix) {
        Intrinsics3.m34267g(fqName, "<this>");
        Intrinsics3.m34267g(prefix, "prefix");
        if (!m29890c(fqName, prefix) || prefix.m29867d()) {
            return fqName;
        }
        if (Intrinsics3.m34262b(fqName, prefix)) {
            FqName ROOT = FqName.f33758c;
            Intrinsics3.m34266f(ROOT, "ROOT");
            return ROOT;
        }
        String strM29865b = fqName.m29865b();
        Intrinsics3.m34266f(strM29865b, "asString(...)");
        String strSubstring = strM29865b.substring(prefix.m29865b().length() + 1);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return new FqName(strSubstring);
    }
}
