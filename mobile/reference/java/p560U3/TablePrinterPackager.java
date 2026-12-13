package p560U3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p323e7.Unit;
import p334f7.Collections4;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U3.e, reason: use source file name */
/* JADX INFO: compiled from: TablePrinterPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LU3/e;", "LU3/d;", "", "", "columns", "Lkotlin/Function1;", "Le7/E;", "print", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "block", IntegerTokenConverter.CONVERTER_KEY, "(Lt7/a;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TablePrinterPackager extends PrinterPackager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TablePrinterPackager(List<String> columns, Function1<? super String, Unit> print) {
        super(print);
        Intrinsics3.m34267g(columns, "columns");
        Intrinsics3.m34267g(print, "print");
        m11786g(columns);
        int i10 = 0;
        for (Object obj : columns) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            m11783d().put(Integer.valueOf(i10), Integer.valueOf(((String) obj).length() + getColumnStartOffset() + getColumnEndOffset()));
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11788i(InterfaceC10177a<? extends List<String>> block) {
        Intrinsics3.m34267g(block, "block");
        m11780a(block.invoke());
    }
}
