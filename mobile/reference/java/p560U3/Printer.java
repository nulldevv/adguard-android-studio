package p560U3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p528x3.CollectionExtensions;
import p528x3.ListExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U3.c, reason: use source file name */
/* JADX INFO: compiled from: Printer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0010\u0018\u0000 \r2\u00020\u0001:\u0004\u001f\u0018#\u001cB1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%¨\u0006&"}, m34209d2 = {"LU3/c;", "", "", "title", "LU3/c$d;", "titleGravity", "LU3/c$c;", "table", "", "columnStartOffset", "columnEndOffset", "<init>", "(Ljava/lang/String;LU3/c$d;LU3/c$c;II)V", "f", "()Ljava/lang/String;", "width", "", "Le7/n;", "rows", "e", "(ILjava/util/List;)Ljava/lang/String;", "size", "", "border", "b", "(IC)Ljava/lang/String;", "text", "gravity", DateTokenConverter.CONVERTER_KEY, "(ILjava/lang/String;LU3/c$d;I)Ljava/lang/String;", "g", "a", "()I", "Ljava/lang/String;", "LU3/c$d;", "c", "LU3/c$c;", "I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Printer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final d titleGravity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final c table;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int columnStartOffset;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int columnEndOffset;

    /* JADX INFO: renamed from: U3.c$b */
    /* JADX INFO: compiled from: Printer.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m34209d2 = {"LU3/c$b;", "", "<init>", "()V", "a", "LU3/c$b$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: U3.c$b$a */
        /* JADX INFO: compiled from: Printer.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m34209d2 = {"LU3/c$b$a;", "LU3/c$b;", "", "", "content", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final List<String> content;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> content) {
                super(null);
                Intrinsics3.m34267g(content, "content");
                this.content = content;
            }

            /* JADX INFO: renamed from: a */
            public final List<String> m11776a() {
                return this.content;
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: U3.c$c */
    /* JADX INFO: compiled from: Printer.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u000eR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LU3/c$c;", "", "", "", "columnNames", "LU3/c$b;", "rowValues", "", "", "columnWidth", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<String> columnNames;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<b> rowValues;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Map<Integer, Integer> columnWidth;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<String> columnNames, List<? extends b> rowValues, Map<Integer, Integer> columnWidth) {
            Intrinsics3.m34267g(columnNames, "columnNames");
            Intrinsics3.m34267g(rowValues, "rowValues");
            Intrinsics3.m34267g(columnWidth, "columnWidth");
            this.columnNames = columnNames;
            this.rowValues = rowValues;
            this.columnWidth = columnWidth;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m11777a() {
            return this.columnNames;
        }

        /* JADX INFO: renamed from: b */
        public final Map<Integer, Integer> m11778b() {
            return this.columnWidth;
        }

        /* JADX INFO: renamed from: c */
        public final List<b> m11779c() {
            return this.rowValues;
        }
    }

    /* JADX INFO: renamed from: U3.c$d */
    /* JADX INFO: compiled from: Printer.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"LU3/c$d;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "Center", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum d {
        Start,
        Center;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: U3.c$e */
    /* JADX INFO: compiled from: Printer.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10345a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.Center.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10345a = iArr;
        }
    }

    public Printer(String str, d titleGravity, c table, int i10, int i11) {
        Intrinsics3.m34267g(titleGravity, "titleGravity");
        Intrinsics3.m34267g(table, "table");
        this.title = str;
        this.titleGravity = titleGravity;
        this.table = table;
        this.columnStartOffset = i10;
        this.columnEndOffset = i11;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m11769c(Printer printer, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = 8211;
        }
        return printer.m11771b(i10, c10);
    }

    /* JADX INFO: renamed from: a */
    public final int m11770a() {
        Map<Integer, Integer> mapM11778b = this.table.m11778b();
        ArrayList arrayList = new ArrayList(mapM11778b.size());
        Iterator<Map.Entry<Integer, Integer>> it = mapM11778b.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().getValue().intValue()));
        }
        int iM28186T0 = _Collections.m28186T0(arrayList);
        List<String> listM11777a = this.table.m11777a();
        if (!(!listM11777a.isEmpty())) {
            listM11777a = null;
        }
        int size = iM28186T0 + (listM11777a != null ? listM11777a.size() - 1 : 0);
        String str = this.title;
        return Math.max(size, (str != null ? str.length() : 0) + this.columnStartOffset + this.columnEndOffset);
    }

    /* JADX INFO: renamed from: b */
    public final String m11771b(int size, char border) {
        StringBuilder sb = new StringBuilder();
        sb.append('+');
        for (int i10 = 0; i10 < size; i10++) {
            sb.append(border);
        }
        sb.append('+');
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final String m11772d(int width, String text, d gravity, int columnStartOffset) {
        String str = '|' + m11775g(width, text, gravity, columnStartOffset) + '|';
        Intrinsics3.m34266f(str, "toString(...)");
        return str;
    }

    /* JADX INFO: renamed from: e */
    public final String m11773e(int width, List<Tuples<String, Integer>> rows) {
        StringBuilder sb = new StringBuilder();
        sb.append('|');
        int i10 = 0;
        for (Tuples<String, Integer> tuples : rows) {
            sb.append(m11775g(i10 != rows.size() + (-1) ? tuples.m27667d().intValue() : (width - sb.length()) + 1, tuples.m27666c(), d.Start, this.columnStartOffset));
            sb.append('|');
            i10++;
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: f */
    public final String m11774f() {
        int iM11770a = m11770a();
        ArrayList arrayList = new ArrayList();
        arrayList.add("\n");
        arrayList.add(m11771b(iM11770a, '='));
        String str = this.title;
        Object obj = null;
        if (str != null) {
            d dVar = this.titleGravity;
            arrayList.add(m11772d(iM11770a, str, dVar, dVar == d.Center ? 0 : this.columnStartOffset));
            _Collections.m28216n0(this.table.m11779c());
            arrayList.add(m11769c(this, iM11770a, (char) 0, 2, null));
        }
        if (((List) CollectionExtensions.m39815b(this.table.m11777a())) != null) {
            List<String> listM11777a = this.table.m11777a();
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM11777a, 10));
            int i10 = 0;
            for (Object obj2 : listM11777a) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Collections4.m28634w();
                }
                String str2 = (String) obj2;
                Integer num = this.table.m11778b().get(Integer.valueOf(i10));
                arrayList2.add(Tuples3.m27680a(str2, Integer.valueOf(num != null ? num.intValue() : -1)));
                i10 = i11;
            }
            arrayList.add(m11773e(iM11770a, arrayList2));
            _Collections.m28216n0(this.table.m11779c());
            arrayList.add(m11769c(this, iM11770a, (char) 0, 2, null));
        }
        List<b> list = (List) CollectionExtensions.m39815b(this.table.m11779c());
        if (list != null) {
            int i12 = 0;
            for (b bVar : list) {
                if (bVar instanceof b.a) {
                    ListExtensions.m39826a(this.table.m11779c(), i12 - 1);
                    if (i12 != 0) {
                        arrayList.add(m11769c(this, iM11770a, (char) 0, 2, obj));
                    }
                    List<String> listM11776a = ((b.a) bVar).m11776a();
                    ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listM11776a, 10));
                    int i13 = 0;
                    for (Object obj3 : listM11776a) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            Collections4.m28634w();
                        }
                        String str3 = (String) obj3;
                        Integer num2 = this.table.m11778b().get(Integer.valueOf(i13));
                        arrayList3.add(Tuples3.m27680a(str3, Integer.valueOf(num2 != null ? num2.intValue() : -1)));
                        i13 = i14;
                    }
                    arrayList.add(m11773e(iM11770a, arrayList3));
                }
                i12++;
                obj = null;
            }
        }
        _Collections.m28227y0(this.table.m11779c());
        arrayList.add(m11771b(iM11770a, '='));
        return _Collections.m28223u0(arrayList, "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: g */
    public final String m11775g(int width, String text, d gravity, int columnStartOffset) {
        StringBuilder sb = new StringBuilder();
        int i10 = e.f10345a[gravity.ordinal()];
        int i11 = 0;
        if (i10 == 1) {
            for (int i12 = 0; i12 < columnStartOffset; i12++) {
                sb.append(' ');
            }
            sb.append(text);
            int length = (width - text.length()) - columnStartOffset;
            while (i11 < length) {
                sb.append(' ');
                i11++;
            }
        } else if (i10 == 2) {
            int length2 = width - text.length();
            int i13 = length2 / 2;
            int i14 = (length2 % 2 == 0 ? 0 : 1) + i13;
            for (int i15 = 0; i15 < i13; i15++) {
                sb.append(' ');
            }
            sb.append(text);
            while (i11 < i14) {
                sb.append(' ');
                i11++;
            }
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
