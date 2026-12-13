package p295c8;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p334f7.Collections4;
import p334f7.MapsJVM;
import p334f7._ArraysJvm;
import p357h8.JvmMetadataVersion;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p477s7.JvmPlatformAnnotations;
import p552z7._Ranges;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c8.a, reason: use source file name */
/* JADX INFO: compiled from: KotlinClassHeader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinClassHeader {

    /* JADX INFO: renamed from: a */
    public final a f14902a;

    /* JADX INFO: renamed from: b */
    public final JvmMetadataVersion f14903b;

    /* JADX INFO: renamed from: c */
    public final String[] f14904c;

    /* JADX INFO: renamed from: d */
    public final String[] f14905d;

    /* JADX INFO: renamed from: e */
    public final String[] f14906e;

    /* JADX INFO: renamed from: f */
    public final String f14907f;

    /* JADX INFO: renamed from: g */
    public final int f14908g;

    /* JADX INFO: renamed from: h */
    public final String f14909h;

    /* JADX INFO: renamed from: i */
    public final byte[] f14910i;

    /* JADX INFO: renamed from: c8.a$a */
    /* JADX INFO: compiled from: KotlinClassHeader.kt */
    public enum a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);

        private static final Map<Integer, a> entryById;

        /* JADX INFO: renamed from: id */
        private final int f14911id;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        public static final C11093a Companion = new C11093a(null);

        /* JADX INFO: renamed from: c8.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KotlinClassHeader.kt */
        public static final class C11093a {
            public C11093a() {
            }

            @JvmPlatformAnnotations
            /* JADX INFO: renamed from: a */
            public final a m16402a(int i10) {
                a aVar = (a) a.entryById.get(Integer.valueOf(i10));
                return aVar == null ? a.UNKNOWN : aVar;
            }

            public /* synthetic */ C11093a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            a[] aVarArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(aVarArrValues.length), 16));
            for (a aVar : aVarArrValues) {
                linkedHashMap.put(Integer.valueOf(aVar.f14911id), aVar);
            }
            entryById = linkedHashMap;
        }

        a(int i10) {
            this.f14911id = i10;
        }

        @JvmPlatformAnnotations
        public static final a getById(int i10) {
            return Companion.m16402a(i10);
        }
    }

    public KotlinClassHeader(a kind, JvmMetadataVersion metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10, String str2, byte[] bArr) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        this.f14902a = kind;
        this.f14903b = metadataVersion;
        this.f14904c = strArr;
        this.f14905d = strArr2;
        this.f14906e = strArr3;
        this.f14907f = str;
        this.f14908g = i10;
        this.f14909h = str2;
        this.f14910i = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final String[] m16391a() {
        return this.f14904c;
    }

    /* JADX INFO: renamed from: b */
    public final String[] m16392b() {
        return this.f14905d;
    }

    /* JADX INFO: renamed from: c */
    public final a m16393c() {
        return this.f14902a;
    }

    /* JADX INFO: renamed from: d */
    public final JvmMetadataVersion m16394d() {
        return this.f14903b;
    }

    /* JADX INFO: renamed from: e */
    public final String m16395e() {
        String str = this.f14907f;
        if (this.f14902a == a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final List<String> m16396f() {
        String[] strArr = this.f14904c;
        if (this.f14902a != a.MULTIFILE_CLASS) {
            strArr = null;
        }
        List<String> listM28430f = strArr != null ? _ArraysJvm.m28430f(strArr) : null;
        return listM28430f == null ? Collections4.m28624m() : listM28430f;
    }

    /* JADX INFO: renamed from: g */
    public final String[] m16397g() {
        return this.f14906e;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m16398h(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m16399i() {
        return m16398h(this.f14908g, 2);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m16400j() {
        return m16398h(this.f14908g, 64) && !m16398h(this.f14908g, 32);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m16401k() {
        return m16398h(this.f14908g, 16) && !m16398h(this.f14908g, 32);
    }

    public String toString() {
        return this.f14902a + " version=" + this.f14903b;
    }
}
