package p560U3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.List;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U3.a, reason: use source file name */
/* JADX INFO: compiled from: ListPrinterPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f0\b¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m34209d2 = {"LU3/a;", "LU3/d;", "Lkotlin/Function1;", "", "Le7/E;", "print", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "block", IntegerTokenConverter.CONVERTER_KEY, "(Lt7/a;)V", "", "j", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ListPrinterPackager extends PrinterPackager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListPrinterPackager(Function1<? super String, Unit> print) {
        super(print);
        Intrinsics3.m34267g(print, "print");
    }

    /* JADX INFO: renamed from: i */
    public final void m11766i(InterfaceC10177a<String> block) {
        Intrinsics3.m34267g(block, "block");
        m11780a(CollectionsJVM.m28616e(block.invoke()));
    }

    /* JADX INFO: renamed from: j */
    public final void m11767j(InterfaceC10177a<? extends List<String>> block) {
        Intrinsics3.m34267g(block, "block");
        Iterator<T> it = block.invoke().iterator();
        while (it.hasNext()) {
            m11780a(CollectionsJVM.m28616e((String) it.next()));
        }
    }
}
