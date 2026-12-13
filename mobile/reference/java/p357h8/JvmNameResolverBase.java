package p357h8;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p334f7.IndexedValue;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p335f8.NameResolver;
import p346g8.JvmProtoBuf;
import p552z7._Ranges;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h8.g, reason: use source file name */
/* JADX INFO: compiled from: JvmNameResolverBase.kt */
/* JADX INFO: loaded from: classes3.dex */
public class JvmNameResolverBase implements NameResolver {

    /* JADX INFO: renamed from: d */
    public static final a f32847d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final String f32848e;

    /* JADX INFO: renamed from: f */
    public static final List<String> f32849f;

    /* JADX INFO: renamed from: g */
    public static final Map<String, Integer> f32850g;

    /* JADX INFO: renamed from: a */
    public final String[] f32851a;

    /* JADX INFO: renamed from: b */
    public final Set<Integer> f32852b;

    /* JADX INFO: renamed from: c */
    public final List<JvmProtoBuf.e.c> f32853c;

    /* JADX INFO: renamed from: h8.g$a */
    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: h8.g$b */
    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32854a;

        static {
            int[] iArr = new int[JvmProtoBuf.e.c.EnumC11591c.values().length];
            try {
                iArr[JvmProtoBuf.e.c.EnumC11591c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JvmProtoBuf.e.c.EnumC11591c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JvmProtoBuf.e.c.EnumC11591c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32854a = iArr;
        }
    }

    static {
        String strM28223u0 = _Collections.m28223u0(Collections4.m28627p('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f32848e = strM28223u0;
        List<String> listM28627p = Collections4.m28627p(strM28223u0 + "/Any", strM28223u0 + "/Nothing", strM28223u0 + "/Unit", strM28223u0 + "/Throwable", strM28223u0 + "/Number", strM28223u0 + "/Byte", strM28223u0 + "/Double", strM28223u0 + "/Float", strM28223u0 + "/Int", strM28223u0 + "/Long", strM28223u0 + "/Short", strM28223u0 + "/Boolean", strM28223u0 + "/Char", strM28223u0 + "/CharSequence", strM28223u0 + "/String", strM28223u0 + "/Comparable", strM28223u0 + "/Enum", strM28223u0 + "/Array", strM28223u0 + "/ByteArray", strM28223u0 + "/DoubleArray", strM28223u0 + "/FloatArray", strM28223u0 + "/IntArray", strM28223u0 + "/LongArray", strM28223u0 + "/ShortArray", strM28223u0 + "/BooleanArray", strM28223u0 + "/CharArray", strM28223u0 + "/Cloneable", strM28223u0 + "/Annotation", strM28223u0 + "/collections/Iterable", strM28223u0 + "/collections/MutableIterable", strM28223u0 + "/collections/Collection", strM28223u0 + "/collections/MutableCollection", strM28223u0 + "/collections/List", strM28223u0 + "/collections/MutableList", strM28223u0 + "/collections/Set", strM28223u0 + "/collections/MutableSet", strM28223u0 + "/collections/Map", strM28223u0 + "/collections/MutableMap", strM28223u0 + "/collections/Map.Entry", strM28223u0 + "/collections/MutableMap.MutableEntry", strM28223u0 + "/collections/Iterator", strM28223u0 + "/collections/MutableIterator", strM28223u0 + "/collections/ListIterator", strM28223u0 + "/collections/MutableListIterator");
        f32849f = listM28627p;
        Iterable<IndexedValue> iterableM28208g1 = _Collections.m28208g1(listM28627p);
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(iterableM28208g1, 10)), 16));
        for (IndexedValue indexedValue : iterableM28208g1) {
            linkedHashMap.put((String) indexedValue.m28250d(), Integer.valueOf(indexedValue.m28249c()));
        }
        f32850g = linkedHashMap;
    }

    public JvmNameResolverBase(String[] strings, Set<Integer> localNameIndices, List<JvmProtoBuf.e.c> records) {
        Intrinsics3.m34267g(strings, "strings");
        Intrinsics3.m34267g(localNameIndices, "localNameIndices");
        Intrinsics3.m34267g(records, "records");
        this.f32851a = strings;
        this.f32852b = localNameIndices;
        this.f32853c = records;
    }

    @Override // p335f8.NameResolver
    /* JADX INFO: renamed from: a */
    public String mo28682a(int i10) {
        return getString(i10);
    }

    @Override // p335f8.NameResolver
    /* JADX INFO: renamed from: b */
    public boolean mo28683b(int i10) {
        return this.f32852b.contains(Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // p335f8.NameResolver
    public String getString(int i10) {
        String strSubstring;
        JvmProtoBuf.e.c cVar = this.f32853c.get(i10);
        if (cVar.m29329P()) {
            strSubstring = cVar.m29322I();
        } else if (cVar.m29327N()) {
            List<String> list = f32849f;
            int size = list.size();
            int iM29318E = cVar.m29318E();
            if (iM29318E < 0 || iM29318E >= size) {
                strSubstring = this.f32851a[i10];
            } else {
                strSubstring = list.get(cVar.m29318E());
            }
        } else {
            strSubstring = this.f32851a[i10];
        }
        if (cVar.m29324K() >= 2) {
            List<Integer> listM29325L = cVar.m29325L();
            Intrinsics3.m34264d(listM29325L);
            Integer num = listM29325L.get(0);
            Integer num2 = listM29325L.get(1);
            Intrinsics3.m34264d(num);
            if (num.intValue() >= 0) {
                int iIntValue = num.intValue();
                Intrinsics3.m34264d(num2);
                if (iIntValue <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                    Intrinsics3.m34264d(strSubstring);
                    strSubstring = strSubstring.substring(num.intValue(), num2.intValue());
                    Intrinsics3.m34266f(strSubstring, "substring(...)");
                }
            }
        }
        String strM8981D = strSubstring;
        if (cVar.m29320G() >= 2) {
            List<Integer> listM29321H = cVar.m29321H();
            Intrinsics3.m34264d(listM29321H);
            Integer num3 = listM29321H.get(0);
            Integer num4 = listM29321H.get(1);
            Intrinsics3.m34264d(strM8981D);
            strM8981D = StringsJVM.m8981D(strM8981D, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strM8981D2 = strM8981D;
        JvmProtoBuf.e.c.EnumC11591c enumC11591cM29317D = cVar.m29317D();
        if (enumC11591cM29317D == null) {
            enumC11591cM29317D = JvmProtoBuf.e.c.EnumC11591c.NONE;
        }
        int i11 = b.f32854a[enumC11591cM29317D.ordinal()];
        if (i11 == 2) {
            Intrinsics3.m34264d(strM8981D2);
            strM8981D2 = StringsJVM.m8981D(strM8981D2, CoreConstants.DOLLAR, CoreConstants.DOT, false, 4, null);
        } else if (i11 == 3) {
            if (strM8981D2.length() >= 2) {
                Intrinsics3.m34264d(strM8981D2);
                strM8981D2 = strM8981D2.substring(1, strM8981D2.length() - 1);
                Intrinsics3.m34266f(strM8981D2, "substring(...)");
            }
            String str = strM8981D2;
            Intrinsics3.m34264d(str);
            strM8981D2 = StringsJVM.m8981D(str, CoreConstants.DOLLAR, CoreConstants.DOT, false, 4, null);
        }
        Intrinsics3.m34264d(strM8981D2);
        return strM8981D2;
    }
}
