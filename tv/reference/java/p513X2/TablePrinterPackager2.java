package p513X2;

import java.util.List;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X2.f, reason: use source file name */
/* JADX INFO: compiled from: TablePrinterPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\b\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"", "", "columns", "Lkotlin/Function1;", "Lm6/E;", "print", "LX2/e;", "block", "a", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class TablePrinterPackager2 {
    /* JADX INFO: renamed from: a */
    public static final void m7509a(List<String> columns, Function1<? super String, Unit> print, Function1<? super TablePrinterPackager, Unit> block) {
        Intrinsics.m19859f(columns, "columns");
        Intrinsics.m19859f(print, "print");
        Intrinsics.m19859f(block, "block");
        TablePrinterPackager tablePrinterPackager = new TablePrinterPackager(columns, print);
        block.invoke(tablePrinterPackager);
        tablePrinterPackager.m7505f();
    }
}
