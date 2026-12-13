package p560U3;

import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U3.b, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: ListPrinterPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lkotlin/Function1;", "", "Le7/E;", "print", "LU3/a;", "block", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Function1 {
    /* JADX INFO: renamed from: a */
    public static final void m11768a(p568kotlin.jvm.functions.Function1<? super String, Unit> print, p568kotlin.jvm.functions.Function1<? super ListPrinterPackager, Unit> block) {
        Intrinsics3.m34267g(print, "print");
        Intrinsics3.m34267g(block, "block");
        ListPrinterPackager listPrinterPackager = new ListPrinterPackager(print);
        block.invoke(listPrinterPackager);
        listPrinterPackager.m11785f();
    }
}
