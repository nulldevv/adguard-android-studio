package p513X2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X2.a, reason: use source file name */
/* JADX INFO: compiled from: ListPrinterPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f0\b¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m19802d2 = {"LX2/a;", "LX2/d;", "Lkotlin/Function1;", "", "Lm6/E;", "print", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "block", IntegerTokenConverter.CONVERTER_KEY, "(LB6/a;)V", "", "j", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ListPrinterPackager extends PrinterPackager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListPrinterPackager(Function1<? super String, Unit> print) {
        super(print);
        Intrinsics.m19859f(print, "print");
    }

    /* JADX INFO: renamed from: i */
    public final void m7486i(InterfaceC0107a<String> block) {
        Intrinsics.m19859f(block, "block");
        m7500a(CollectionsJVM.m22317e(block.invoke()));
    }

    /* JADX INFO: renamed from: j */
    public final void m7487j(InterfaceC0107a<? extends List<String>> block) {
        Intrinsics.m19859f(block, "block");
        Iterator<T> it = block.invoke().iterator();
        while (it.hasNext()) {
            m7500a(CollectionsJVM.m22317e((String) it.next()));
        }
    }
}
