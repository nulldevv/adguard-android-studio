package p147Q2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p003A2.StringExtensions;
import p197V7.CharJVM;
import p197V7.Regex4;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p197V7._Strings;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MutableCollectionsJVM;
import p386n6._Collections;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q2.b, reason: use source file name */
/* JADX INFO: compiled from: CidrRange.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001,B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\tB\u0019\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\n\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u000bR\"\u0010\u0006\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u0016\"\u0004\b%\u0010&R\"\u0010)\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u0013\u0010+\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010\r¨\u0006-"}, m19802d2 = {"LQ2/b;", "", "", "cidrRange", "<init>", "(Ljava/lang/String;)V", "address", "", "prefixLen", "(Ljava/lang/String;I)V", "", "([BI)V", "toString", "()Ljava/lang/String;", "range", "e", "(LQ2/b;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "k", "()Ljava/util/List;", "f", "(LQ2/b;)Z", "Lm6/E;", "j", "[B", "getAddress", "()[B", "setAddress", "([B)V", IntegerTokenConverter.CONVERTER_KEY, "I", "setPrefixLen", "(I)V", "getMask", "setMask", "mask", "g", "addressAsString", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CidrRange implements Comparable<CidrRange> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final Logger2 f4704l = LoggerFactory.f1319a.m1582b(Reflection.m19809b(CidrRange.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public byte[] address;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int prefixLen;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public byte[] mask;

    /* JADX INFO: renamed from: Q2.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CidrRange.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001cR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m19802d2 = {"LQ2/b$a;", "", "<init>", "()V", "LQ2/b;", "originalRange", "", "excludedRanges", "e", "(LQ2/b;Ljava/util/List;)Ljava/util/List;", "originalRanges", "f", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "", "cidr", "c", "(Ljava/lang/String;)LQ2/b;", "address", "", "prefixLen", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;I)LQ2/b;", "addressString", "g", "(Ljava/lang/String;)Ljava/lang/String;", "k", "", "h", "(Ljava/lang/String;)[B", "j", IntegerTokenConverter.CONVERTER_KEY, "LF2/n;", "LOG", "LF2/n;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: Q2.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CidrRange.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(I)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7712a extends Lambda implements Function1<Integer, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final C7712a f4708e = new C7712a();

            public C7712a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final CharSequence m5392a(int i9) {
                String string = Integer.toString(i9, CharJVM.m6993a(16));
                Intrinsics.m19858e(string, "toString(...)");
                return string;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
                return m5392a(num.intValue());
            }
        }

        /* JADX INFO: renamed from: Q2.b$a$b */
        /* JADX INFO: compiled from: CidrRange.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "actual", "expected", "", "a", "(II)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<Integer, Integer, String> {

            /* JADX INFO: renamed from: e */
            public static final b f4709e = new b();

            public b() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final String m5393a(int i9, int i10) {
                return i9 == i10 ? ":" : "";
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ String mo26418invoke(Integer num, Integer num2) {
                return m5393a(num.intValue(), num2.intValue());
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: c */
        public final CidrRange m5383c(String cidr) {
            Intrinsics.m19859f(cidr, "cidr");
            try {
                return new CidrRange(cidr, (DefaultConstructorMarker) null);
            } catch (IllegalArgumentException e9) {
                CidrRange.f4704l.error("Error occurred on creating CidrRange with cidr=" + cidr, e9);
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        public final CidrRange m5384d(String address, int prefixLen) {
            Intrinsics.m19859f(address, "address");
            try {
                return new CidrRange(address, prefixLen, null);
            } catch (IllegalArgumentException e9) {
                CidrRange.f4704l.error("Error occurred on creating CidrRange with address=" + address + " and prefixLen=" + prefixLen, e9);
                return null;
            }
        }

        /* JADX INFO: renamed from: e */
        public final List<CidrRange> m5385e(CidrRange originalRange, List<CidrRange> excludedRanges) {
            Intrinsics.m19859f(originalRange, "originalRange");
            Intrinsics.m19859f(excludedRanges, "excludedRanges");
            return m5386f(CollectionsJVM.m22317e(originalRange), excludedRanges);
        }

        /* JADX INFO: renamed from: f */
        public final List<CidrRange> m5386f(List<CidrRange> originalRanges, List<CidrRange> excludedRanges) {
            boolean z9;
            boolean z10;
            Intrinsics.m19859f(originalRanges, "originalRanges");
            Intrinsics.m19859f(excludedRanges, "excludedRanges");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(originalRanges);
            MutableCollectionsJVM.m22339A(arrayList2);
            while (!arrayList2.isEmpty()) {
                CidrRange cidrRange = (CidrRange) arrayList2.remove(Collections5.m22327o(arrayList2));
                Iterator<CidrRange> it = excludedRanges.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z9 = false;
                        z10 = false;
                        break;
                    }
                    CidrRange next = it.next();
                    Intrinsics.m19856c(cidrRange);
                    if (next.m5376f(cidrRange)) {
                        z9 = true;
                        z10 = false;
                        break;
                    }
                    if (cidrRange.m5376f(next)) {
                        z10 = true;
                        z9 = false;
                        break;
                    }
                }
                if (!z9) {
                    if (z10) {
                        List<CidrRange> listM5380k = cidrRange.m5380k();
                        arrayList2.add(listM5380k.get(1));
                        arrayList2.add(listM5380k.get(0));
                    } else {
                        Intrinsics.m19856c(cidrRange);
                        arrayList.add(cidrRange);
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: g */
        public final String m5387g(String addressString) {
            String str;
            int iM7190c0 = Strings2.m7190c0(addressString, "::", 0, false, 6, null);
            if (iM7190c0 == -1) {
                str = addressString;
            } else {
                if (addressString.length() == 2) {
                    ArrayList arrayList = new ArrayList(8);
                    for (int i9 = 0; i9 < 8; i9++) {
                        arrayList.add(0);
                    }
                    return _Collections.m21932v0(arrayList, ":", null, null, 0, null, null, 62, null);
                }
                int iM106a = StringExtensions.m106a(addressString, ":");
                if (iM7190c0 == 0) {
                    String strM6979i1 = _Strings.m6979i1(StringsJVM.m7124A("0:", 9 - iM106a), 1);
                    String strSubstring = addressString.substring(1);
                    Intrinsics.m19858e(strSubstring, "substring(...)");
                    str = strM6979i1 + strSubstring;
                } else if (iM7190c0 == addressString.length() - 2) {
                    String strM6979i2 = _Strings.m6979i1(StringsJVM.m7124A("0:", 9 - iM106a), 1);
                    String strSubstring2 = addressString.substring(0, iM7190c0 + 1);
                    Intrinsics.m19858e(strSubstring2, "substring(...)");
                    str = strSubstring2 + strM6979i2;
                } else {
                    String strM6979i3 = _Strings.m6979i1(StringsJVM.m7124A("0:", 8 - iM106a), 1);
                    int i10 = iM7190c0 + 1;
                    String strSubstring3 = addressString.substring(0, i10);
                    Intrinsics.m19858e(strSubstring3, "substring(...)");
                    String strSubstring4 = addressString.substring(i10);
                    Intrinsics.m19858e(strSubstring4, "substring(...)");
                    str = strSubstring3 + strM6979i3 + strSubstring4;
                }
            }
            if (!Strings2.m7164P(str, "::", false, 2, null)) {
                return str;
            }
            throw new IllegalArgumentException("Can't parse IPv6 address: ambiguous short address".toString());
        }

        /* JADX INFO: renamed from: h */
        public final byte[] m5388h(String addressString) {
            if (!Strings2.m7164P(addressString, ".", false, 2, null)) {
                return m5390j(addressString);
            }
            if (!Strings2.m7164P(addressString, ":", false, 2, null)) {
                return m5389i(addressString);
            }
            int iM7200h0 = Strings2.m7200h0(addressString, ":", 0, false, 6, null) + 1;
            String strSubstring = addressString.substring(iM7200h0);
            Intrinsics.m19858e(strSubstring, "substring(...)");
            byte[] bArrM5389i = m5389i(strSubstring);
            String strSubstring2 = addressString.substring(0, iM7200h0);
            Intrinsics.m19858e(strSubstring2, "substring(...)");
            ArrayList arrayList = new ArrayList(bArrM5389i.length);
            for (byte b9 : bArrM5389i) {
                arrayList.add(Integer.valueOf(b9));
            }
            List<List> listM21903a0 = _Collections.m21903a0(arrayList, 2);
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM21903a0, 10));
            for (List list : listM21903a0) {
                arrayList2.add(Integer.valueOf(((((Number) _Collections.m21923m0(list)).intValue() & 255) << 8) + (((Number) _Collections.m21934x0(list)).intValue() & 255)));
            }
            return m5390j(strSubstring2 + _Collections.m21932v0(arrayList2, ":", null, null, 0, null, C7712a.f4708e, 30, null));
        }

        /* JADX INFO: renamed from: i */
        public final byte[] m5389i(String addressString) {
            byte[] bArr = new byte[4];
            List listM7148D0 = Strings2.m7148D0(addressString, new String[]{"."}, false, 0, 6, null);
            try {
                if (listM7148D0.size() != 4) {
                    throw new IllegalArgumentException(("Can't parse IPv4 address " + addressString).toString());
                }
                for (int i9 = 0; i9 < 4; i9++) {
                    int i10 = Integer.parseInt((String) listM7148D0.get(i9));
                    if (i10 < 0 || i10 > 255) {
                        throw new IllegalArgumentException(("Can't parse IPv4 address " + addressString).toString());
                    }
                    bArr[i9] = (byte) i10;
                }
                return bArr;
            } catch (Throwable th) {
                CidrRange.f4704l.error("Can't parse IPv4 address=" + addressString, th);
                throw new IllegalArgumentException("Can't parse IPv4 address", th);
            }
        }

        /* JADX INFO: renamed from: j */
        public final byte[] m5390j(String addressString) {
            String strM5387g = m5387g(addressString);
            byte[] bArr = new byte[16];
            try {
                if (StringExtensions.m106a(strM5387g, ":") != 7) {
                    throw new IllegalArgumentException("Can't parse IPv6 address: bad colon count".toString());
                }
                String[] strArr = (String[]) Strings2.m7148D0(strM5387g, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
                for (int i9 = 0; i9 < 8; i9++) {
                    if (strArr[i9].length() > 4) {
                        throw new IllegalArgumentException(("Can't parse IPv6 address " + ((Object) strM5387g)).toString());
                    }
                    int i10 = Integer.parseInt(strArr[i9], CharJVM.m6993a(16));
                    int i11 = i9 * 2;
                    bArr[i11] = (byte) ((i10 >> 8) & 255);
                    bArr[i11 + 1] = (byte) (i10 & 255);
                }
                return bArr;
            } catch (Throwable th) {
                CidrRange.f4704l.error("Can't parse IPv6 address=" + ((Object) strM5387g), th);
                throw new IllegalArgumentException("Can't parse IPv6 address", th);
            }
        }

        /* JADX INFO: renamed from: k */
        public final String m5391k(String addressString) {
            int i9;
            List listM21906b1 = _Collections.m21906b1(Strings2.m7148D0(m5387g(addressString), new String[]{":"}, false, 0, 6, null));
            for (int i10 = 0; i10 < 8; i10++) {
                listM21906b1.set(i10, new Regex4("^0+(?!$)").m7024h((CharSequence) listM21906b1.get(i10), ""));
            }
            int i11 = 0;
            while (true) {
                if (i11 >= 8) {
                    i11 = 8;
                    break;
                }
                if (Intrinsics.m19854a(listM21906b1.get(i11), "0")) {
                    break;
                }
                i11++;
            }
            int i12 = i11 + 1;
            while (true) {
                if (i12 >= 8) {
                    i9 = 7;
                    break;
                }
                if (!Intrinsics.m19854a(listM21906b1.get(i12), "0")) {
                    i9 = i12 - 1;
                    break;
                }
                i12++;
            }
            ArrayList arrayList = new ArrayList(listM21906b1.subList(0, i11));
            if (i11 < 8) {
                arrayList.add("");
            }
            if (i9 < 8) {
                arrayList.addAll(listM21906b1.subList(i9 + 1, 8));
            }
            b bVar = b.f4709e;
            String strMo26418invoke = bVar.mo26418invoke(Integer.valueOf(i11), 0);
            return ((Object) strMo26418invoke) + _Collections.m21932v0(arrayList, ":", null, null, 0, null, null, 62, null) + ((Object) bVar.mo26418invoke(Integer.valueOf(i9), 7));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: Q2.b$b */
    /* JADX INFO: compiled from: CidrRange.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(I)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Integer, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final b f4710e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final CharSequence m5394a(int i9) {
            String string = Integer.toString(i9, CharJVM.m6993a(16));
            Intrinsics.m19858e(string, "toString(...)");
            return string;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return m5394a(num.intValue());
        }
    }

    public /* synthetic */ CidrRange(String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i9);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(CidrRange range) {
        int length;
        int length2;
        Intrinsics.m19859f(range, "range");
        byte[] bArr = this.address;
        int length3 = bArr.length;
        byte[] bArr2 = range.address;
        if (length3 == bArr2.length) {
            int length4 = bArr.length;
            for (int i9 = 0; i9 < length4; i9++) {
                byte b9 = this.address[i9];
                byte b10 = range.address[i9];
                if (b9 != b10) {
                    length = b9 & 255;
                    length2 = b10 & 255;
                }
            }
            return this.prefixLen - range.prefixLen;
        }
        length = bArr.length;
        length2 = bArr2.length;
        return length - length2;
    }

    public boolean equals(Object range) {
        if (range instanceof CidrRange) {
            CidrRange cidrRange = (CidrRange) range;
            int length = cidrRange.address.length;
            byte[] bArr = this.address;
            if (length == bArr.length && cidrRange.prefixLen == this.prefixLen) {
                int length2 = bArr.length;
                for (int i9 = 0; i9 < length2; i9++) {
                    if (this.address[i9] != cidrRange.address[i9]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5376f(CidrRange range) {
        Intrinsics.m19859f(range, "range");
        int length = range.address.length;
        byte[] bArr = this.address;
        if (length != bArr.length) {
            return false;
        }
        int length2 = bArr.length;
        for (int i9 = 0; i9 < length2; i9++) {
            byte b9 = this.mask[i9];
            if (b9 != ((byte) (range.mask[i9] & b9)) || ((byte) (this.address[i9] & b9)) != ((byte) (b9 & range.address[i9]))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final String m5377g() {
        byte[] bArr = this.address;
        int i9 = 0;
        if (bArr.length == 4) {
            ArrayList arrayList = new ArrayList(bArr.length);
            int length = bArr.length;
            while (i9 < length) {
                arrayList.add(Integer.valueOf(bArr[i9] & 255));
                i9++;
            }
            return _Collections.m21932v0(arrayList, ".", null, null, 0, null, null, 62, null);
        }
        try {
            Companion companion = INSTANCE;
            ArrayList arrayList2 = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i9 < length2) {
                arrayList2.add(Integer.valueOf(bArr[i9]));
                i9++;
            }
            List<List> listM21903a0 = _Collections.m21903a0(arrayList2, 2);
            ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(listM21903a0, 10));
            for (List list : listM21903a0) {
                arrayList3.add(Integer.valueOf(((((Number) _Collections.m21923m0(list)).intValue() & 255) << 8) + (((Number) _Collections.m21934x0(list)).intValue() & 255)));
            }
            return companion.m5391k(_Collections.m21932v0(arrayList3, ":", null, null, 0, null, b.f4710e, 30, null));
        } catch (Throwable th) {
            f4704l.error("Error occurred while getting address as string", th);
            return null;
        }
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.address) * 31) + Arrays.hashCode(this.mask)) * 31) + this.prefixLen;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getPrefixLen() {
        return this.prefixLen;
    }

    /* JADX INFO: renamed from: j */
    public final void m5379j(byte[] address, int prefixLen) {
        if (prefixLen < 0 || prefixLen > address.length * 8) {
            throw new IllegalArgumentException("Invalid prefix length".toString());
        }
        this.address = new byte[address.length];
        this.prefixLen = prefixLen;
        this.mask = new byte[address.length];
        int i9 = (prefixLen - 1) / 8;
        for (int i10 = 0; i10 < i9; i10++) {
            this.mask[i10] = -1;
        }
        if (i9 < 16) {
            this.mask[i9] = (byte) (255 << (8 - (prefixLen - (i9 * 8))));
        }
        int length = address.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.address[i11] = (byte) (address[i11] & this.mask[i11]);
        }
    }

    /* JADX INFO: renamed from: k */
    public final List<CidrRange> m5380k() {
        byte[] bArr = this.address;
        int i9 = this.prefixLen;
        if (i9 == bArr.length * 8) {
            return Collections5.m22325m();
        }
        int i10 = i9 + 1;
        byte[] bArr2 = new byte[bArr.length];
        byte[] bArr3 = new byte[bArr.length];
        int i11 = i9 / 8;
        int length = bArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            bArr2[i12] = bArr[i12];
            byte b9 = bArr[i12];
            bArr3[i12] = b9;
            if (i12 == i11) {
                bArr3[i12] = (byte) (b9 | ((byte) (1 << (8 - (i10 - (i11 * 8))))));
            }
        }
        return Collections5.m22328p(new CidrRange(bArr2, i10), new CidrRange(bArr3, i10));
    }

    public String toString() {
        return m5377g() + "/" + this.prefixLen;
    }

    public /* synthetic */ CidrRange(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public CidrRange(String str) {
        this.address = new byte[0];
        this.mask = new byte[0];
        String[] strArr = (String[]) Strings2.m7148D0(Strings2.m7191c1(str).toString(), new String[]{"/"}, false, 0, 6, null).toArray(new String[0]);
        boolean z9 = strArr.length > 1;
        byte[] bArrM5388h = INSTANCE.m5388h(strArr[0]);
        m5379j(bArrM5388h, z9 ? Integer.parseInt(strArr[1]) : bArrM5388h.length * 8);
    }

    public CidrRange(String str, int i9) {
        this.address = new byte[0];
        this.mask = new byte[0];
        m5379j(INSTANCE.m5388h(str), i9);
    }

    public CidrRange(byte[] bArr, int i9) {
        this.address = new byte[0];
        this.mask = new byte[0];
        m5379j(bArr, i9);
    }
}
