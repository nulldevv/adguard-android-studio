package p560U3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p323e7.Unit;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U3.d, reason: use source file name */
/* JADX INFO: compiled from: PrinterPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"\"\u0004\b#\u0010$R\"\u0010'\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b\u0010\u0010\"\"\u0004\b&\u0010$R(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u000eR>\u00103\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0-j\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f`.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010/\u001a\u0004\b \u00100\"\u0004\b1\u00102R$\u00108\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`68\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00107¨\u00069"}, m34209d2 = {"LU3/d;", "", "Lkotlin/Function1;", "", "Le7/E;", "print", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "e", "()V", "f", "", "row", "a", "(Ljava/util/List;)V", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "title", "LU3/c$d;", "c", "LU3/c$d;", "getTitleGravity", "()LU3/c$d;", "setTitleGravity", "(LU3/c$d;)V", "titleGravity", "", DateTokenConverter.CONVERTER_KEY, "I", "()I", "setColumnStartOffset", "(I)V", "columnStartOffset", "setColumnEndOffset", "columnEndOffset", "Ljava/util/List;", "getColumns", "()Ljava/util/List;", "g", "columns", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "setMaxLengths", "(Ljava/util/HashMap;)V", "maxLengths", "Ljava/util/ArrayList;", "LU3/c$b;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "rows", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PrinterPackager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<String, Unit> print;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Printer.d titleGravity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int columnStartOffset;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int columnEndOffset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<String> columns;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public HashMap<Integer, Integer> maxLengths;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ArrayList<Printer.b> rows;

    /* JADX WARN: Multi-variable type inference failed */
    public PrinterPackager(Function1<? super String, Unit> print) {
        Intrinsics3.m34267g(print, "print");
        this.print = print;
        this.titleGravity = Printer.d.Center;
        this.columnStartOffset = 1;
        this.columnEndOffset = 1;
        this.columns = new ArrayList();
        this.maxLengths = new HashMap<>();
        this.rows = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m11780a(List<String> row) {
        Intrinsics3.m34267g(row, "row");
        int i10 = 0;
        for (Object obj : row) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            Integer num = this.maxLengths.get(Integer.valueOf(i10));
            int length = ((String) obj).length() + this.columnStartOffset + this.columnEndOffset;
            if (num == null || num.intValue() < length) {
                this.maxLengths.put(Integer.valueOf(i10), Integer.valueOf(length));
            }
            i10 = i11;
        }
        this.rows.add(new Printer.b.a(row));
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getColumnEndOffset() {
        return this.columnEndOffset;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getColumnStartOffset() {
        return this.columnStartOffset;
    }

    /* JADX INFO: renamed from: d */
    public final HashMap<Integer, Integer> m11783d() {
        return this.maxLengths;
    }

    /* JADX INFO: renamed from: e */
    public final void m11784e() {
        ArrayList<Printer.b> arrayList = this.rows;
        int size = this.columns.isEmpty() ? 1 : this.columns.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add("");
        }
        arrayList.add(new Printer.b.a(arrayList2));
    }

    /* JADX INFO: renamed from: f */
    public final void m11785f() {
        this.print.invoke(new Printer(this.title, this.titleGravity, new Printer.c(this.columns, this.rows, this.maxLengths), this.columnStartOffset, this.columnEndOffset).m11774f());
    }

    /* JADX INFO: renamed from: g */
    public final void m11786g(List<String> list) {
        Intrinsics3.m34267g(list, "<set-?>");
        this.columns = list;
    }

    /* JADX INFO: renamed from: h */
    public final void m11787h(String str) {
        this.title = str;
    }
}
