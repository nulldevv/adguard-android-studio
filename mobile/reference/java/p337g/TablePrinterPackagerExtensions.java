package p337g;

import java.util.Iterator;
import java.util.List;
import p323e7.Unit;
import p334f7.Collections4;
import p488t7.InterfaceC10177a;
import p560U3.TablePrinterPackager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g.p, reason: use source file name */
/* JADX INFO: compiled from: TablePrinterPackagerExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LU3/e;", "", "title", "", "list", "Le7/E;", "a", "(LU3/e;Ljava/lang/String;Ljava/util/List;)Le7/E;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class TablePrinterPackagerExtensions {

    /* JADX INFO: renamed from: g.p$a */
    /* JADX INFO: compiled from: TablePrinterPackagerExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32017e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f32017e = str;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p(this.f32017e, "");
        }
    }

    /* JADX INFO: renamed from: g.p$b */
    /* JADX INFO: compiled from: TablePrinterPackagerExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32018e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f32018e = str;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("", this.f32018e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Unit m28756a(TablePrinterPackager tablePrinterPackager, String title, List<String> list) {
        Intrinsics3.m34267g(tablePrinterPackager, "<this>");
        Intrinsics3.m34267g(title, "title");
        tablePrinterPackager.m11788i(new a(title));
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            tablePrinterPackager.m11788i(new b((String) it.next()));
        }
        return Unit.f31232a;
    }
}
