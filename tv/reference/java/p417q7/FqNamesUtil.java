package p417q7;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p197V7.StringsJVM;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q7.e, reason: use source file name */
/* JADX INFO: compiled from: FqNamesUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FqNamesUtil {

    /* JADX INFO: renamed from: q7.e$a */
    /* JADX INFO: compiled from: FqNamesUtil.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19906a;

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
            f19906a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <V> V m23585a(FqName fqName, Map<FqName, ? extends V> values) {
        Object next;
        Intrinsics.m19859f(fqName, "<this>");
        Intrinsics.m19859f(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<FqName, ? extends V> entry : values.entrySet()) {
            FqName key = entry.getKey();
            if (Intrinsics.m19854a(fqName, key) || m23586b(fqName, key)) {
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
                int length = m23591g((FqName) ((Map.Entry) next).getKey(), fqName).m23562b().length();
                do {
                    Object next2 = it.next();
                    int length2 = m23591g((FqName) ((Map.Entry) next2).getKey(), fqName).m23562b().length();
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
    public static final boolean m23586b(FqName fqName, FqName packageName) {
        Intrinsics.m19859f(fqName, "<this>");
        Intrinsics.m19859f(packageName, "packageName");
        return Intrinsics.m19854a(m23590f(fqName), packageName);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m23587c(String str, String str2) {
        return StringsJVM.m7134K(str, str2, false, 2, null) && str.charAt(str2.length()) == '.';
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m23588d(FqName fqName, FqName packageName) {
        Intrinsics.m19859f(fqName, "<this>");
        Intrinsics.m19859f(packageName, "packageName");
        if (Intrinsics.m19854a(fqName, packageName) || packageName.m23564d()) {
            return true;
        }
        String strM23562b = fqName.m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        String strM23562b2 = packageName.m23562b();
        Intrinsics.m19858e(strM23562b2, "asString(...)");
        return m23587c(strM23562b, strM23562b2);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m23589e(String str) {
        if (str == null) {
            return false;
        }
        FqNamesUtil2 fqNamesUtil2 = FqNamesUtil2.BEGINNING;
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            int i10 = a.f19906a[fqNamesUtil2.ordinal()];
            if (i10 == 1 || i10 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                fqNamesUtil2 = FqNamesUtil2.MIDDLE;
            } else if (i10 != 3) {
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
    public static final FqName m23590f(FqName fqName) {
        Intrinsics.m19859f(fqName, "<this>");
        if (fqName.m23564d()) {
            return null;
        }
        return fqName.m23565e();
    }

    /* JADX INFO: renamed from: g */
    public static final FqName m23591g(FqName fqName, FqName prefix) {
        Intrinsics.m19859f(fqName, "<this>");
        Intrinsics.m19859f(prefix, "prefix");
        if (!m23588d(fqName, prefix) || prefix.m23564d()) {
            return fqName;
        }
        if (Intrinsics.m19854a(fqName, prefix)) {
            FqName ROOT = FqName.f19896c;
            Intrinsics.m19858e(ROOT, "ROOT");
            return ROOT;
        }
        String strM23562b = fqName.m23562b();
        Intrinsics.m19858e(strM23562b, "asString(...)");
        String strSubstring = strM23562b.substring(prefix.m23562b().length() + 1);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        return new FqName(strSubstring);
    }
}
