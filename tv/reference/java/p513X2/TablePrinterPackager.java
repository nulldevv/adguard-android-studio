package p513X2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X2.e, reason: use source file name */
/* JADX INFO: compiled from: TablePrinterPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LX2/e;", "LX2/d;", "", "", "columns", "Lkotlin/Function1;", "Lm6/E;", "print", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "block", IntegerTokenConverter.CONVERTER_KEY, "(LB6/a;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TablePrinterPackager extends PrinterPackager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TablePrinterPackager(List<String> columns, Function1<? super String, Unit> print) {
        super(print);
        Intrinsics.m19859f(columns, "columns");
        Intrinsics.m19859f(print, "print");
        m7506g(columns);
        int i9 = 0;
        for (Object obj : columns) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            m7503d().put(Integer.valueOf(i9), Integer.valueOf(((String) obj).length() + getColumnStartOffset() + getColumnEndOffset()));
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7508i(InterfaceC0107a<? extends List<String>> block) {
        Intrinsics.m19859f(block, "block");
        m7500a(block.invoke());
    }
}
