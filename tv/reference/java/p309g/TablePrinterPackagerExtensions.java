package p309g;

import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p386n6.Collections5;
import p513X2.TablePrinterPackager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g.h, reason: use source file name */
/* JADX INFO: compiled from: TablePrinterPackagerExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LX2/e;", "", "title", "", "list", "Lm6/E;", "a", "(LX2/e;Ljava/lang/String;Ljava/util/List;)Lm6/E;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class TablePrinterPackagerExtensions {

    /* JADX INFO: renamed from: g.h$a */
    /* JADX INFO: compiled from: TablePrinterPackagerExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f13280e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f13280e = str;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p(this.f13280e, "");
        }
    }

    /* JADX INFO: renamed from: g.h$b */
    /* JADX INFO: compiled from: TablePrinterPackagerExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f13281e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f13281e = str;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("", this.f13281e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Unit m15002a(TablePrinterPackager tablePrinterPackager, String title, List<String> list) {
        Intrinsics.m19859f(tablePrinterPackager, "<this>");
        Intrinsics.m19859f(title, "title");
        tablePrinterPackager.m7508i(new a(title));
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            tablePrinterPackager.m7508i(new b((String) it.next()));
        }
        return Unit.f18551a;
    }
}
