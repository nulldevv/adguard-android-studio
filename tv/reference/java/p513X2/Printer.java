package p513X2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p003A2.CollectionExtensions;
import p003A2.ListExtensions;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X2.c, reason: use source file name */
/* JADX INFO: compiled from: Printer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0010\u0018\u0000 \r2\u00020\u0001:\u0004\u001f\u0018#\u001cB1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%¨\u0006&"}, m19802d2 = {"LX2/c;", "", "", "title", "LX2/c$d;", "titleGravity", "LX2/c$c;", "table", "", "columnStartOffset", "columnEndOffset", "<init>", "(Ljava/lang/String;LX2/c$d;LX2/c$c;II)V", "f", "()Ljava/lang/String;", "width", "", "Lm6/n;", "rows", "e", "(ILjava/util/List;)Ljava/lang/String;", "size", "", "border", "b", "(IC)Ljava/lang/String;", "text", "gravity", DateTokenConverter.CONVERTER_KEY, "(ILjava/lang/String;LX2/c$d;I)Ljava/lang/String;", "g", "a", "()I", "Ljava/lang/String;", "LX2/c$d;", "c", "LX2/c$c;", "I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: X2.c$b */
    /* JADX INFO: compiled from: Printer.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m19802d2 = {"LX2/c$b;", "", "<init>", "()V", "a", "LX2/c$b$a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static abstract class b {

        /* JADX INFO: renamed from: X2.c$b$a */
        /* JADX INFO: compiled from: Printer.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m19802d2 = {"LX2/c$b$a;", "LX2/c$b;", "", "", "content", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final List<String> content;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> content) {
                super(null);
                Intrinsics.m19859f(content, "content");
                this.content = content;
            }

            /* JADX INFO: renamed from: a */
            public final List<String> m7496a() {
                return this.content;
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: X2.c$c */
    /* JADX INFO: compiled from: Printer.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u000eR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LX2/c$c;", "", "", "", "columnNames", "LX2/c$b;", "rowValues", "", "", "columnWidth", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<String> columnNames;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<b> rowValues;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Map<Integer, Integer> columnWidth;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<String> columnNames, List<? extends b> rowValues, Map<Integer, Integer> columnWidth) {
            Intrinsics.m19859f(columnNames, "columnNames");
            Intrinsics.m19859f(rowValues, "rowValues");
            Intrinsics.m19859f(columnWidth, "columnWidth");
            this.columnNames = columnNames;
            this.rowValues = rowValues;
            this.columnWidth = columnWidth;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m7497a() {
            return this.columnNames;
        }

        /* JADX INFO: renamed from: b */
        public final Map<Integer, Integer> m7498b() {
            return this.columnWidth;
        }

        /* JADX INFO: renamed from: c */
        public final List<b> m7499c() {
            return this.rowValues;
        }
    }

    /* JADX INFO: renamed from: X2.c$d */
    /* JADX INFO: compiled from: Printer.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"LX2/c$d;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "Center", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum d {
        Start,
        Center;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: X2.c$e */
    /* JADX INFO: compiled from: Printer.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6230a;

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
            f6230a = iArr;
        }
    }

    public Printer(String str, d titleGravity, c table, int i9, int i10) {
        Intrinsics.m19859f(titleGravity, "titleGravity");
        Intrinsics.m19859f(table, "table");
        this.title = str;
        this.titleGravity = titleGravity;
        this.table = table;
        this.columnStartOffset = i9;
        this.columnEndOffset = i10;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m7489c(Printer printer, int i9, char c9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c9 = 8211;
        }
        return printer.m7491b(i9, c9);
    }

    /* JADX INFO: renamed from: a */
    public final int m7490a() {
        Map<Integer, Integer> mapM7498b = this.table.m7498b();
        ArrayList arrayList = new ArrayList(mapM7498b.size());
        Iterator<Map.Entry<Integer, Integer>> it = mapM7498b.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().getValue().intValue()));
        }
        int iM21894T0 = _Collections.m21894T0(arrayList);
        List<String> listM7497a = this.table.m7497a();
        if (!(!listM7497a.isEmpty())) {
            listM7497a = null;
        }
        int size = iM21894T0 + (listM7497a != null ? listM7497a.size() - 1 : 0);
        String str = this.title;
        return Math.max(size, (str != null ? str.length() : 0) + this.columnStartOffset + this.columnEndOffset);
    }

    /* JADX INFO: renamed from: b */
    public final String m7491b(int size, char border) {
        StringBuilder sb = new StringBuilder();
        sb.append('+');
        for (int i9 = 0; i9 < size; i9++) {
            sb.append(border);
        }
        sb.append('+');
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final String m7492d(int width, String text, d gravity, int columnStartOffset) {
        String str = '|' + m7495g(width, text, gravity, columnStartOffset) + '|';
        Intrinsics.m19858e(str, "toString(...)");
        return str;
    }

    /* JADX INFO: renamed from: e */
    public final String m7493e(int width, List<Tuples<String, Integer>> rows) {
        StringBuilder sb = new StringBuilder();
        sb.append('|');
        int i9 = 0;
        for (Tuples<String, Integer> tuples : rows) {
            sb.append(m7495g(i9 != rows.size() + (-1) ? tuples.m21611d().intValue() : (width - sb.length()) + 1, tuples.m21610c(), d.Start, this.columnStartOffset));
            sb.append('|');
            i9++;
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: f */
    public final String m7494f() {
        int iM7490a = m7490a();
        ArrayList arrayList = new ArrayList();
        arrayList.add("\n");
        arrayList.add(m7491b(iM7490a, '='));
        String str = this.title;
        Object obj = null;
        if (str != null) {
            d dVar = this.titleGravity;
            arrayList.add(m7492d(iM7490a, str, dVar, dVar == d.Center ? 0 : this.columnStartOffset));
            _Collections.m21925o0(this.table.m7499c());
            arrayList.add(m7489c(this, iM7490a, (char) 0, 2, null));
        }
        if (((List) CollectionExtensions.m86b(this.table.m7497a())) != null) {
            List<String> listM7497a = this.table.m7497a();
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM7497a, 10));
            int i9 = 0;
            for (Object obj2 : listM7497a) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    Collections5.m22335w();
                }
                String str2 = (String) obj2;
                Integer num = this.table.m7498b().get(Integer.valueOf(i9));
                arrayList2.add(Tuples3.m21624a(str2, Integer.valueOf(num != null ? num.intValue() : -1)));
                i9 = i10;
            }
            arrayList.add(m7493e(iM7490a, arrayList2));
            _Collections.m21925o0(this.table.m7499c());
            arrayList.add(m7489c(this, iM7490a, (char) 0, 2, null));
        }
        List<b> list = (List) CollectionExtensions.m86b(this.table.m7499c());
        if (list != null) {
            int i11 = 0;
            for (b bVar : list) {
                if (bVar instanceof b.a) {
                    ListExtensions.m96a(this.table.m7499c(), i11 - 1);
                    if (i11 != 0) {
                        arrayList.add(m7489c(this, iM7490a, (char) 0, 2, obj));
                    }
                    List<String> listM7496a = ((b.a) bVar).m7496a();
                    ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(listM7496a, 10));
                    int i12 = 0;
                    for (Object obj3 : listM7496a) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            Collections5.m22335w();
                        }
                        String str3 = (String) obj3;
                        Integer num2 = this.table.m7498b().get(Integer.valueOf(i12));
                        arrayList3.add(Tuples3.m21624a(str3, Integer.valueOf(num2 != null ? num2.intValue() : -1)));
                        i12 = i13;
                    }
                    arrayList.add(m7493e(iM7490a, arrayList3));
                }
                i11++;
                obj = null;
            }
        }
        _Collections.m21936z0(this.table.m7499c());
        arrayList.add(m7491b(iM7490a, '='));
        return _Collections.m21932v0(arrayList, "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: g */
    public final String m7495g(int width, String text, d gravity, int columnStartOffset) {
        StringBuilder sb = new StringBuilder();
        int i9 = e.f6230a[gravity.ordinal()];
        int i10 = 0;
        if (i9 == 1) {
            for (int i11 = 0; i11 < columnStartOffset; i11++) {
                sb.append(' ');
            }
            sb.append(text);
            int length = (width - text.length()) - columnStartOffset;
            while (i10 < length) {
                sb.append(' ');
                i10++;
            }
        } else if (i9 == 2) {
            int length2 = width - text.length();
            int i12 = length2 / 2;
            int i13 = (length2 % 2 == 0 ? 0 : 1) + i12;
            for (int i14 = 0; i14 < i12; i14++) {
                sb.append(' ');
            }
            sb.append(text);
            while (i10 < i13) {
                sb.append(' ');
                i10++;
            }
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }
}
