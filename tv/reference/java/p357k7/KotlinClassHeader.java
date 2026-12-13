package p357k7;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p007A6.JvmPlatformAnnotations;
import p070H6._Ranges;
import p386n6.Collections5;
import p386n6.MapsJVM;
import p386n6._ArraysJvm;
import p407p7.JvmMetadataVersion;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k7.a, reason: use source file name */
/* JADX INFO: compiled from: KotlinClassHeader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinClassHeader {

    /* JADX INFO: renamed from: a */
    public final a f16712a;

    /* JADX INFO: renamed from: b */
    public final JvmMetadataVersion f16713b;

    /* JADX INFO: renamed from: c */
    public final String[] f16714c;

    /* JADX INFO: renamed from: d */
    public final String[] f16715d;

    /* JADX INFO: renamed from: e */
    public final String[] f16716e;

    /* JADX INFO: renamed from: f */
    public final String f16717f;

    /* JADX INFO: renamed from: g */
    public final int f16718g;

    /* JADX INFO: renamed from: h */
    public final String f16719h;

    /* JADX INFO: renamed from: i */
    public final byte[] f16720i;

    /* JADX INFO: renamed from: k7.a$a */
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
        private final int f16721id;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
        public static final C7816a Companion = new C7816a(null);

        /* JADX INFO: renamed from: k7.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KotlinClassHeader.kt */
        public static final class C7816a {
            public C7816a() {
            }

            @JvmPlatformAnnotations
            /* JADX INFO: renamed from: a */
            public final a m19772a(int i9) {
                a aVar = (a) a.entryById.get(Integer.valueOf(i9));
                return aVar == null ? a.UNKNOWN : aVar;
            }

            public /* synthetic */ C7816a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            a[] aVarArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(aVarArrValues.length), 16));
            for (a aVar : aVarArrValues) {
                linkedHashMap.put(Integer.valueOf(aVar.f16721id), aVar);
            }
            entryById = linkedHashMap;
        }

        a(int i9) {
            this.f16721id = i9;
        }

        @JvmPlatformAnnotations
        public static final a getById(int i9) {
            return Companion.m19772a(i9);
        }
    }

    public KotlinClassHeader(a kind, JvmMetadataVersion metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i9, String str2, byte[] bArr) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        this.f16712a = kind;
        this.f16713b = metadataVersion;
        this.f16714c = strArr;
        this.f16715d = strArr2;
        this.f16716e = strArr3;
        this.f16717f = str;
        this.f16718g = i9;
        this.f16719h = str2;
        this.f16720i = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final String[] m19761a() {
        return this.f16714c;
    }

    /* JADX INFO: renamed from: b */
    public final String[] m19762b() {
        return this.f16715d;
    }

    /* JADX INFO: renamed from: c */
    public final a m19763c() {
        return this.f16712a;
    }

    /* JADX INFO: renamed from: d */
    public final JvmMetadataVersion m19764d() {
        return this.f16713b;
    }

    /* JADX INFO: renamed from: e */
    public final String m19765e() {
        String str = this.f16717f;
        if (this.f16712a == a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final List<String> m19766f() {
        String[] strArr = this.f16714c;
        if (this.f16712a != a.MULTIFILE_CLASS) {
            strArr = null;
        }
        List<String> listM22136f = strArr != null ? _ArraysJvm.m22136f(strArr) : null;
        return listM22136f == null ? Collections5.m22325m() : listM22136f;
    }

    /* JADX INFO: renamed from: g */
    public final String[] m19767g() {
        return this.f16716e;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m19768h(int i9, int i10) {
        return (i9 & i10) != 0;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m19769i() {
        return m19768h(this.f16718g, 2);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m19770j() {
        return m19768h(this.f16718g, 64) && !m19768h(this.f16718g, 32);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m19771k() {
        return m19768h(this.f16718g, 16) && !m19768h(this.f16718g, 32);
    }

    public String toString() {
        return this.f16712a + " version=" + this.f16713b;
    }
}
