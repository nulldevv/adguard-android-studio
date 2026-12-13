package p407p7;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p070H6._Ranges;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p386n6.IndexedValue;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p386n6._Collections;
import p387n7.NameResolver;
import p397o7.JvmProtoBuf;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p7.g, reason: use source file name */
/* JADX INFO: compiled from: JvmNameResolverBase.kt */
/* JADX INFO: loaded from: classes3.dex */
public class JvmNameResolverBase implements NameResolver {

    /* JADX INFO: renamed from: d */
    public static final a f19518d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final String f19519e;

    /* JADX INFO: renamed from: f */
    public static final List<String> f19520f;

    /* JADX INFO: renamed from: g */
    public static final Map<String, Integer> f19521g;

    /* JADX INFO: renamed from: a */
    public final String[] f19522a;

    /* JADX INFO: renamed from: b */
    public final Set<Integer> f19523b;

    /* JADX INFO: renamed from: c */
    public final List<JvmProtoBuf.e.c> f19524c;

    /* JADX INFO: renamed from: p7.g$a */
    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: p7.g$b */
    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19525a;

        static {
            int[] iArr = new int[JvmProtoBuf.e.c.EnumC7847c.values().length];
            try {
                iArr[JvmProtoBuf.e.c.EnumC7847c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.e.c.EnumC7847c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.e.c.EnumC7847c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19525a = iArr;
        }
    }

    static {
        String strM21932v0 = _Collections.m21932v0(Collections5.m22328p('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f19519e = strM21932v0;
        List<String> listM22328p = Collections5.m22328p(strM21932v0 + "/Any", strM21932v0 + "/Nothing", strM21932v0 + "/Unit", strM21932v0 + "/Throwable", strM21932v0 + "/Number", strM21932v0 + "/Byte", strM21932v0 + "/Double", strM21932v0 + "/Float", strM21932v0 + "/Int", strM21932v0 + "/Long", strM21932v0 + "/Short", strM21932v0 + "/Boolean", strM21932v0 + "/Char", strM21932v0 + "/CharSequence", strM21932v0 + "/String", strM21932v0 + "/Comparable", strM21932v0 + "/Enum", strM21932v0 + "/Array", strM21932v0 + "/ByteArray", strM21932v0 + "/DoubleArray", strM21932v0 + "/FloatArray", strM21932v0 + "/IntArray", strM21932v0 + "/LongArray", strM21932v0 + "/ShortArray", strM21932v0 + "/BooleanArray", strM21932v0 + "/CharArray", strM21932v0 + "/Cloneable", strM21932v0 + "/Annotation", strM21932v0 + "/collections/Iterable", strM21932v0 + "/collections/MutableIterable", strM21932v0 + "/collections/Collection", strM21932v0 + "/collections/MutableCollection", strM21932v0 + "/collections/List", strM21932v0 + "/collections/MutableList", strM21932v0 + "/collections/Set", strM21932v0 + "/collections/MutableSet", strM21932v0 + "/collections/Map", strM21932v0 + "/collections/MutableMap", strM21932v0 + "/collections/Map.Entry", strM21932v0 + "/collections/MutableMap.MutableEntry", strM21932v0 + "/collections/Iterator", strM21932v0 + "/collections/MutableIterator", strM21932v0 + "/collections/ListIterator", strM21932v0 + "/collections/MutableListIterator");
        f19520f = listM22328p;
        Iterable<IndexedValue> iterableM21916g1 = _Collections.m21916g1(listM22328p);
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(iterableM21916g1, 10)), 16));
        for (IndexedValue indexedValue : iterableM21916g1) {
            linkedHashMap.put((String) indexedValue.m21958d(), Integer.valueOf(indexedValue.m21957c()));
        }
        f19521g = linkedHashMap;
    }

    public JvmNameResolverBase(String[] strings, Set<Integer> localNameIndices, List<JvmProtoBuf.e.c> records) {
        Intrinsics.m19859f(strings, "strings");
        Intrinsics.m19859f(localNameIndices, "localNameIndices");
        Intrinsics.m19859f(records, "records");
        this.f19522a = strings;
        this.f19523b = localNameIndices;
        this.f19524c = records;
    }

    @Override // p387n7.NameResolver
    /* JADX INFO: renamed from: a */
    public String mo22383a(int i9) {
        return getString(i9);
    }

    @Override // p387n7.NameResolver
    /* JADX INFO: renamed from: b */
    public boolean mo22384b(int i9) {
        return this.f19523b.contains(Integer.valueOf(i9));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // p387n7.NameResolver
    public String getString(int i9) {
        String strSubstring;
        JvmProtoBuf.e.c cVar = this.f19524c.get(i9);
        if (cVar.m22873P()) {
            strSubstring = cVar.m22866I();
        } else if (cVar.m22871N()) {
            List<String> list = f19520f;
            int size = list.size();
            int iM22862E = cVar.m22862E();
            if (iM22862E < 0 || iM22862E >= size) {
                strSubstring = this.f19522a[i9];
            } else {
                strSubstring = list.get(cVar.m22862E());
            }
        } else {
            strSubstring = this.f19522a[i9];
        }
        if (cVar.m22868K() >= 2) {
            List<Integer> listM22869L = cVar.m22869L();
            Intrinsics.m19856c(listM22869L);
            Integer num = listM22869L.get(0);
            Integer num2 = listM22869L.get(1);
            Intrinsics.m19856c(num);
            if (num.intValue() >= 0) {
                int iIntValue = num.intValue();
                Intrinsics.m19856c(num2);
                if (iIntValue <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                    Intrinsics.m19856c(strSubstring);
                    strSubstring = strSubstring.substring(num.intValue(), num2.intValue());
                    Intrinsics.m19858e(strSubstring, "substring(...)");
                }
            }
        }
        String strM7127D = strSubstring;
        if (cVar.m22864G() >= 2) {
            List<Integer> listM22865H = cVar.m22865H();
            Intrinsics.m19856c(listM22865H);
            Integer num3 = listM22865H.get(0);
            Integer num4 = listM22865H.get(1);
            Intrinsics.m19856c(strM7127D);
            strM7127D = StringsJVM.m7127D(strM7127D, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strM7127D2 = strM7127D;
        JvmProtoBuf.e.c.EnumC7847c enumC7847cM22861D = cVar.m22861D();
        if (enumC7847cM22861D == null) {
            enumC7847cM22861D = JvmProtoBuf.e.c.EnumC7847c.NONE;
        }
        int i10 = b.f19525a[enumC7847cM22861D.ordinal()];
        if (i10 == 2) {
            Intrinsics.m19856c(strM7127D2);
            strM7127D2 = StringsJVM.m7127D(strM7127D2, CoreConstants.DOLLAR, CoreConstants.DOT, false, 4, null);
        } else if (i10 == 3) {
            if (strM7127D2.length() >= 2) {
                Intrinsics.m19856c(strM7127D2);
                strM7127D2 = strM7127D2.substring(1, strM7127D2.length() - 1);
                Intrinsics.m19858e(strM7127D2, "substring(...)");
            }
            String str = strM7127D2;
            Intrinsics.m19856c(str);
            strM7127D2 = StringsJVM.m7127D(str, CoreConstants.DOLLAR, CoreConstants.DOT, false, 4, null);
        }
        Intrinsics.m19856c(strM7127D2);
        return strM7127D2;
    }
}
