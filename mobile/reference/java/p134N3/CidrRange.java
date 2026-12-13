package p134N3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.CharJVM;
import p139N8.Regex4;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MutableCollectionsJVM;
import p334f7._Collections;
import p528x3.StringExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N3.b, reason: use source file name */
/* JADX INFO: compiled from: CidrRange.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001,B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\tB\u0019\b\u0012\u0012\u0006\u0010\u0006\u001a\u00020\n\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u000bR\"\u0010\u0006\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u0016\"\u0004\b%\u0010&R\"\u0010)\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u0013\u0010+\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010\r¨\u0006-"}, m34209d2 = {"LN3/b;", "", "", "cidrRange", "<init>", "(Ljava/lang/String;)V", "address", "", "prefixLen", "(Ljava/lang/String;I)V", "", "([BI)V", "toString", "()Ljava/lang/String;", "range", DateTokenConverter.CONVERTER_KEY, "(LN3/b;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "k", "()Ljava/util/List;", "e", "(LN3/b;)Z", "Le7/E;", "j", "[B", "getAddress", "()[B", "setAddress", "([B)V", IntegerTokenConverter.CONVERTER_KEY, "I", "setPrefixLen", "(I)V", "getMask", "setMask", "mask", "f", "addressAsString", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CidrRange implements Comparable<CidrRange> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final Logger2 f7372l = LoggerFactory.f756a.m1215b(Reflection.m34216b(CidrRange.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public byte[] address;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int prefixLen;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public byte[] mask;

    /* JADX INFO: renamed from: N3.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CidrRange.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001cR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"LN3/b$a;", "", "<init>", "()V", "LN3/b;", "originalRange", "", "excludedRanges", "e", "(LN3/b;Ljava/util/List;)Ljava/util/List;", "originalRanges", "f", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "", "cidr", "c", "(Ljava/lang/String;)LN3/b;", "address", "", "prefixLen", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;I)LN3/b;", "addressString", "g", "(Ljava/lang/String;)Ljava/lang/String;", "k", "", "h", "(Ljava/lang/String;)[B", "j", IntegerTokenConverter.CONVERTER_KEY, "LC3/n;", "LOG", "LC3/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: N3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CidrRange.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(I)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10962a extends Lambda implements Function1<Integer, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final C10962a f7376e = new C10962a();

            public C10962a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final CharSequence m8552a(int i10) {
                String string = Integer.toString(i10, CharJVM.m8842a(16));
                Intrinsics3.m34266f(string, "toString(...)");
                return string;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
                return m8552a(num.intValue());
            }
        }

        /* JADX INFO: renamed from: N3.b$a$b */
        /* JADX INFO: compiled from: CidrRange.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "actual", "expected", "", "a", "(II)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<Integer, Integer, String> {

            /* JADX INFO: renamed from: e */
            public static final b f7377e = new b();

            public b() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final String m8553a(int i10, int i11) {
                return i10 == i11 ? ":" : "";
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ String mo40893invoke(Integer num, Integer num2) {
                return m8553a(num.intValue(), num2.intValue());
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: c */
        public final CidrRange m8543c(String cidr) {
            Intrinsics3.m34267g(cidr, "cidr");
            try {
                return new CidrRange(cidr, (DefaultConstructorMarker) null);
            } catch (IllegalArgumentException e10) {
                CidrRange.f7372l.error("Error occurred on creating CidrRange with cidr=" + cidr, e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        public final CidrRange m8544d(String address, int prefixLen) {
            Intrinsics3.m34267g(address, "address");
            try {
                return new CidrRange(address, prefixLen, null);
            } catch (IllegalArgumentException e10) {
                CidrRange.f7372l.error("Error occurred on creating CidrRange with address=" + address + " and prefixLen=" + prefixLen, e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: e */
        public final List<CidrRange> m8545e(CidrRange originalRange, List<CidrRange> excludedRanges) {
            Intrinsics3.m34267g(originalRange, "originalRange");
            Intrinsics3.m34267g(excludedRanges, "excludedRanges");
            return m8546f(CollectionsJVM.m28616e(originalRange), excludedRanges);
        }

        /* JADX INFO: renamed from: f */
        public final List<CidrRange> m8546f(List<CidrRange> originalRanges, List<CidrRange> excludedRanges) {
            boolean z9;
            boolean z10;
            Intrinsics3.m34267g(originalRanges, "originalRanges");
            Intrinsics3.m34267g(excludedRanges, "excludedRanges");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(originalRanges);
            MutableCollectionsJVM.m28638A(arrayList2);
            while (!arrayList2.isEmpty()) {
                CidrRange cidrRange = (CidrRange) arrayList2.remove(Collections4.m28626o(arrayList2));
                Iterator<CidrRange> it = excludedRanges.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z9 = false;
                        z10 = false;
                        break;
                    }
                    CidrRange next = it.next();
                    Intrinsics3.m34264d(cidrRange);
                    if (next.m8536e(cidrRange)) {
                        z9 = true;
                        z10 = false;
                        break;
                    }
                    if (cidrRange.m8536e(next)) {
                        z10 = true;
                        z9 = false;
                        break;
                    }
                }
                if (!z9) {
                    if (z10) {
                        List<CidrRange> listM8540k = cidrRange.m8540k();
                        arrayList2.add(listM8540k.get(1));
                        arrayList2.add(listM8540k.get(0));
                    } else {
                        Intrinsics3.m34264d(cidrRange);
                        arrayList.add(cidrRange);
                    }
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: g */
        public final String m8547g(String addressString) {
            String str;
            int iM9044c0 = Strings2.m9044c0(addressString, "::", 0, false, 6, null);
            if (iM9044c0 == -1) {
                str = addressString;
            } else {
                if (addressString.length() == 2) {
                    ArrayList arrayList = new ArrayList(8);
                    for (int i10 = 0; i10 < 8; i10++) {
                        arrayList.add(0);
                    }
                    return _Collections.m28223u0(arrayList, ":", null, null, 0, null, null, 62, null);
                }
                int iM39837a = StringExtensions3.m39837a(addressString, ":");
                if (iM9044c0 == 0) {
                    String strM8826i1 = _Strings.m8826i1(StringsJVM.m8978A("0:", 9 - iM39837a), 1);
                    String strSubstring = addressString.substring(1);
                    Intrinsics3.m34266f(strSubstring, "substring(...)");
                    str = strM8826i1 + strSubstring;
                } else if (iM9044c0 == addressString.length() - 2) {
                    String strM8826i2 = _Strings.m8826i1(StringsJVM.m8978A("0:", 9 - iM39837a), 1);
                    String strSubstring2 = addressString.substring(0, iM9044c0 + 1);
                    Intrinsics3.m34266f(strSubstring2, "substring(...)");
                    str = strSubstring2 + strM8826i2;
                } else {
                    String strM8826i3 = _Strings.m8826i1(StringsJVM.m8978A("0:", 8 - iM39837a), 1);
                    int i11 = iM9044c0 + 1;
                    String strSubstring3 = addressString.substring(0, i11);
                    Intrinsics3.m34266f(strSubstring3, "substring(...)");
                    String strSubstring4 = addressString.substring(i11);
                    Intrinsics3.m34266f(strSubstring4, "substring(...)");
                    str = strSubstring3 + strM8826i3 + strSubstring4;
                }
            }
            if (!Strings2.m9018P(str, "::", false, 2, null)) {
                return str;
            }
            throw new IllegalArgumentException("Can't parse IPv6 address: ambiguous short address".toString());
        }

        /* JADX INFO: renamed from: h */
        public final byte[] m8548h(String addressString) {
            if (!Strings2.m9018P(addressString, ".", false, 2, null)) {
                return m8550j(addressString);
            }
            if (!Strings2.m9018P(addressString, ":", false, 2, null)) {
                return m8549i(addressString);
            }
            int iM9054h0 = Strings2.m9054h0(addressString, ":", 0, false, 6, null) + 1;
            String strSubstring = addressString.substring(iM9054h0);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            byte[] bArrM8549i = m8549i(strSubstring);
            String strSubstring2 = addressString.substring(0, iM9054h0);
            Intrinsics3.m34266f(strSubstring2, "substring(...)");
            ArrayList arrayList = new ArrayList(bArrM8549i.length);
            for (byte b10 : bArrM8549i) {
                arrayList.add(Integer.valueOf(b10));
            }
            List<List> listM28195a0 = _Collections.m28195a0(arrayList, 2);
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM28195a0, 10));
            for (List list : listM28195a0) {
                arrayList2.add(Integer.valueOf(((((Number) _Collections.m28214l0(list)).intValue() & 255) << 8) + (((Number) _Collections.m28225w0(list)).intValue() & 255)));
            }
            return m8550j(strSubstring2 + _Collections.m28223u0(arrayList2, ":", null, null, 0, null, C10962a.f7376e, 30, null));
        }

        /* JADX INFO: renamed from: i */
        public final byte[] m8549i(String addressString) {
            byte[] bArr = new byte[4];
            List listM9002D0 = Strings2.m9002D0(addressString, new String[]{"."}, false, 0, 6, null);
            try {
                if (listM9002D0.size() != 4) {
                    throw new IllegalArgumentException(("Can't parse IPv4 address " + addressString).toString());
                }
                for (int i10 = 0; i10 < 4; i10++) {
                    int i11 = Integer.parseInt((String) listM9002D0.get(i10));
                    if (i11 < 0 || i11 > 255) {
                        throw new IllegalArgumentException(("Can't parse IPv4 address " + addressString).toString());
                    }
                    bArr[i10] = (byte) i11;
                }
                return bArr;
            } catch (Throwable th) {
                CidrRange.f7372l.error("Can't parse IPv4 address=" + addressString, th);
                throw new IllegalArgumentException("Can't parse IPv4 address", th);
            }
        }

        /* JADX INFO: renamed from: j */
        public final byte[] m8550j(String addressString) {
            String strM8547g = m8547g(addressString);
            byte[] bArr = new byte[16];
            try {
                if (StringExtensions3.m39837a(strM8547g, ":") != 7) {
                    throw new IllegalArgumentException("Can't parse IPv6 address: bad colon count".toString());
                }
                String[] strArr = (String[]) Strings2.m9002D0(strM8547g, new String[]{":"}, false, 0, 6, null).toArray(new String[0]);
                for (int i10 = 0; i10 < 8; i10++) {
                    if (strArr[i10].length() > 4) {
                        throw new IllegalArgumentException(("Can't parse IPv6 address " + ((Object) strM8547g)).toString());
                    }
                    int i11 = Integer.parseInt(strArr[i10], CharJVM.m8842a(16));
                    int i12 = i10 * 2;
                    bArr[i12] = (byte) ((i11 >> 8) & 255);
                    bArr[i12 + 1] = (byte) (i11 & 255);
                }
                return bArr;
            } catch (Throwable th) {
                CidrRange.f7372l.error("Can't parse IPv6 address=" + ((Object) strM8547g), th);
                throw new IllegalArgumentException("Can't parse IPv6 address", th);
            }
        }

        /* JADX INFO: renamed from: k */
        public final String m8551k(String addressString) {
            int i10;
            List listM28198b1 = _Collections.m28198b1(Strings2.m9002D0(m8547g(addressString), new String[]{":"}, false, 0, 6, null));
            for (int i11 = 0; i11 < 8; i11++) {
                listM28198b1.set(i11, new Regex4("^0+(?!$)").m8874h((CharSequence) listM28198b1.get(i11), ""));
            }
            int i12 = 0;
            while (true) {
                if (i12 >= 8) {
                    i12 = 8;
                    break;
                }
                if (Intrinsics3.m34262b(listM28198b1.get(i12), "0")) {
                    break;
                }
                i12++;
            }
            int i13 = i12 + 1;
            while (true) {
                if (i13 >= 8) {
                    i10 = 7;
                    break;
                }
                if (!Intrinsics3.m34262b(listM28198b1.get(i13), "0")) {
                    i10 = i13 - 1;
                    break;
                }
                i13++;
            }
            ArrayList arrayList = new ArrayList(listM28198b1.subList(0, i12));
            if (i12 < 8) {
                arrayList.add("");
            }
            if (i10 < 8) {
                arrayList.addAll(listM28198b1.subList(i10 + 1, 8));
            }
            b bVar = b.f7377e;
            String strMo40893invoke = bVar.mo40893invoke(Integer.valueOf(i12), 0);
            return ((Object) strMo40893invoke) + _Collections.m28223u0(arrayList, ":", null, null, 0, null, null, 62, null) + ((Object) bVar.mo40893invoke(Integer.valueOf(i10), 7));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: N3.b$b */
    /* JADX INFO: compiled from: CidrRange.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(I)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Integer, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final b f7378e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final CharSequence m8554a(int i10) {
            String string = Integer.toString(i10, CharJVM.m8842a(16));
            Intrinsics3.m34266f(string, "toString(...)");
            return string;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return m8554a(num.intValue());
        }
    }

    public /* synthetic */ CidrRange(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(CidrRange range) {
        int length;
        int length2;
        Intrinsics3.m34267g(range, "range");
        byte[] bArr = this.address;
        int length3 = bArr.length;
        byte[] bArr2 = range.address;
        if (length3 == bArr2.length) {
            int length4 = bArr.length;
            for (int i10 = 0; i10 < length4; i10++) {
                byte b10 = this.address[i10];
                byte b11 = range.address[i10];
                if (b10 != b11) {
                    length = b10 & 255;
                    length2 = b11 & 255;
                }
            }
            return this.prefixLen - range.prefixLen;
        }
        length = bArr.length;
        length2 = bArr2.length;
        return length - length2;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8536e(CidrRange range) {
        Intrinsics3.m34267g(range, "range");
        int length = range.address.length;
        byte[] bArr = this.address;
        if (length != bArr.length) {
            return false;
        }
        int length2 = bArr.length;
        for (int i10 = 0; i10 < length2; i10++) {
            byte b10 = this.mask[i10];
            if (b10 != ((byte) (range.mask[i10] & b10)) || ((byte) (this.address[i10] & b10)) != ((byte) (b10 & range.address[i10]))) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object range) {
        if (range instanceof CidrRange) {
            CidrRange cidrRange = (CidrRange) range;
            int length = cidrRange.address.length;
            byte[] bArr = this.address;
            if (length == bArr.length && cidrRange.prefixLen == this.prefixLen) {
                int length2 = bArr.length;
                for (int i10 = 0; i10 < length2; i10++) {
                    if (this.address[i10] != cidrRange.address[i10]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final String m8537f() {
        byte[] bArr = this.address;
        int i10 = 0;
        if (bArr.length == 4) {
            ArrayList arrayList = new ArrayList(bArr.length);
            int length = bArr.length;
            while (i10 < length) {
                arrayList.add(Integer.valueOf(bArr[i10] & 255));
                i10++;
            }
            return _Collections.m28223u0(arrayList, ".", null, null, 0, null, null, 62, null);
        }
        try {
            Companion companion = INSTANCE;
            ArrayList arrayList2 = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i10 < length2) {
                arrayList2.add(Integer.valueOf(bArr[i10]));
                i10++;
            }
            List<List> listM28195a0 = _Collections.m28195a0(arrayList2, 2);
            ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listM28195a0, 10));
            for (List list : listM28195a0) {
                arrayList3.add(Integer.valueOf(((((Number) _Collections.m28214l0(list)).intValue() & 255) << 8) + (((Number) _Collections.m28225w0(list)).intValue() & 255)));
            }
            return companion.m8551k(_Collections.m28223u0(arrayList3, ":", null, null, 0, null, b.f7378e, 30, null));
        } catch (Throwable th) {
            f7372l.error("Error occurred while getting address as string", th);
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
    public final void m8539j(byte[] address, int prefixLen) {
        if (prefixLen < 0 || prefixLen > address.length * 8) {
            throw new IllegalArgumentException("Invalid prefix length".toString());
        }
        this.address = new byte[address.length];
        this.prefixLen = prefixLen;
        this.mask = new byte[address.length];
        int i10 = (prefixLen - 1) / 8;
        for (int i11 = 0; i11 < i10; i11++) {
            this.mask[i11] = -1;
        }
        if (i10 < 16) {
            this.mask[i10] = (byte) (255 << (8 - (prefixLen - (i10 * 8))));
        }
        int length = address.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.address[i12] = (byte) (address[i12] & this.mask[i12]);
        }
    }

    /* JADX INFO: renamed from: k */
    public final List<CidrRange> m8540k() {
        byte[] bArr = this.address;
        int i10 = this.prefixLen;
        if (i10 == bArr.length * 8) {
            return Collections4.m28624m();
        }
        int i11 = i10 + 1;
        byte[] bArr2 = new byte[bArr.length];
        byte[] bArr3 = new byte[bArr.length];
        int i12 = i10 / 8;
        int length = bArr.length;
        for (int i13 = 0; i13 < length; i13++) {
            bArr2[i13] = bArr[i13];
            byte b10 = bArr[i13];
            bArr3[i13] = b10;
            if (i13 == i12) {
                bArr3[i13] = (byte) (b10 | ((byte) (1 << (8 - (i11 - (i12 * 8))))));
            }
        }
        return Collections4.m28627p(new CidrRange(bArr2, i11), new CidrRange(bArr3, i11));
    }

    public String toString() {
        return m8537f() + "/" + this.prefixLen;
    }

    public /* synthetic */ CidrRange(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public CidrRange(String str) {
        this.address = new byte[0];
        this.mask = new byte[0];
        String[] strArr = (String[]) Strings2.m9002D0(Strings2.m9045c1(str).toString(), new String[]{"/"}, false, 0, 6, null).toArray(new String[0]);
        boolean z9 = strArr.length > 1;
        byte[] bArrM8548h = INSTANCE.m8548h(strArr[0]);
        m8539j(bArrM8548h, z9 ? Integer.parseInt(strArr[1]) : bArrM8548h.length * 8);
    }

    public CidrRange(String str, int i10) {
        this.address = new byte[0];
        this.mask = new byte[0];
        m8539j(INSTANCE.m8548h(str), i10);
    }

    public CidrRange(byte[] bArr, int i10) {
        this.address = new byte[0];
        this.mask = new byte[0];
        m8539j(bArr, i10);
    }
}
