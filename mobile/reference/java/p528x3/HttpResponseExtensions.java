package p528x3;

import java.util.List;
import kotlin.Logger2;
import p164Q3.HttpResponse;
import p323e7.Unit;
import p334f7.Collections4;
import p488t7.InterfaceC10177a;
import p530x5.ResponseBodyMasker;
import p530x5.Urlizer;
import p560U3.TablePrinterPackager;
import p560U3.TablePrinterPackager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x3.l, reason: use source file name */
/* JADX INFO: compiled from: HttpResponseExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LQ3/l;", "LC3/n;", "logger", "Le7/E;", "a", "(LQ3/l;LC3/n;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class HttpResponseExtensions {

    /* JADX INFO: renamed from: x3.l$a */
    /* JADX INFO: compiled from: HttpResponseExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
        public a(Object obj) {
            super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m39823b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).debug(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m39823b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: x3.l$b */
    /* JADX INFO: compiled from: HttpResponseExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpResponse f41734e;

        /* JADX INFO: renamed from: x3.l$b$a */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpResponse f41735e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpResponse httpResponse) {
                super(0);
                this.f41735e = httpResponse;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("URL", Urlizer.f41809a.m39971i(this.f41735e.getUrl()));
            }
        }

        /* JADX INFO: renamed from: x3.l$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class C11738b extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpResponse f41736e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11738b(HttpResponse httpResponse) {
                super(0);
                this.f41736e = httpResponse;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Success", this.f41736e.m10215e() ? "true" : "false");
            }
        }

        /* JADX INFO: renamed from: x3.l$b$c */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpResponse f41737e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HttpResponse httpResponse) {
                super(0);
                this.f41737e = httpResponse;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Status code", String.valueOf(this.f41737e.getStatusCode()));
            }
        }

        /* JADX INFO: renamed from: x3.l$b$d */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class d extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpResponse f41738e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(HttpResponse httpResponse) {
                super(0);
                this.f41738e = httpResponse;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                ResponseBodyMasker responseBodyMasker = ResponseBodyMasker.f41799a;
                String strM10211a = this.f41738e.m10211a();
                if (strM10211a == null) {
                    strM10211a = "";
                }
                return Collections4.m28627p("Response", responseBodyMasker.m39943m(strM10211a));
            }
        }

        /* JADX INFO: renamed from: x3.l$b$e */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class e extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Exception f41739e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Exception exc) {
                super(0);
                this.f41739e = exc;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                String message = this.f41739e.getMessage();
                if (message == null && (message = Reflection.m34216b(this.f41739e.getClass()).mo2019o()) == null) {
                    message = "";
                }
                return Collections4.m28627p("Exception", message);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HttpResponse httpResponse) {
            super(1);
            this.f41734e = httpResponse;
        }

        /* JADX INFO: renamed from: a */
        public final void m39824a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h("Request execution status");
            tablePrinter.m11788i(new a(this.f41734e));
            tablePrinter.m11788i(new C11738b(this.f41734e));
            tablePrinter.m11788i(new c(this.f41734e));
            tablePrinter.m11788i(new d(this.f41734e));
            Exception exception = this.f41734e.getException();
            if (exception != null) {
                tablePrinter.m11788i(new e(exception));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m39824a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m39822a(HttpResponse httpResponse, Logger2 logger) {
        Intrinsics3.m34267g(httpResponse, "<this>");
        Intrinsics3.m34267g(logger, "logger");
        if (logger.mo1122c()) {
            TablePrinterPackager2.m11789a(Collections4.m28627p("Name", "Value"), new a(logger), new b(httpResponse));
        }
    }
}
