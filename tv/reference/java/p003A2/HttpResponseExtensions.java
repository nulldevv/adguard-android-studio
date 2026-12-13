package p003A2;

import java.util.List;
import p016B6.InterfaceC0107a;
import p174T2.HttpResponse;
import p376m6.Unit;
import p386n6.Collections5;
import p444t4.ResponseBodyMasker;
import p444t4.Urlizer;
import p509F2.Logger2;
import p513X2.TablePrinterPackager;
import p513X2.TablePrinterPackager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A2.l, reason: use source file name */
/* JADX INFO: compiled from: HttpResponseExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"LT2/l;", "LF2/n;", "logger", "Lm6/E;", "a", "(LT2/l;LF2/n;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class HttpResponseExtensions {

    /* JADX INFO: renamed from: A2.l$a */
    /* JADX INFO: compiled from: HttpResponseExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
        public a(Object obj) {
            super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m93t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m93t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).debug(p9);
        }
    }

    /* JADX INFO: renamed from: A2.l$b */
    /* JADX INFO: compiled from: HttpResponseExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/e;", "Lm6/E;", "a", "(LX2/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpResponse f81e;

        /* JADX INFO: renamed from: A2.l$b$a */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpResponse f82e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpResponse httpResponse) {
                super(0);
                this.f82e = httpResponse;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("URL", Urlizer.f20800a.m24776i(this.f82e.getUrl()));
            }
        }

        /* JADX INFO: renamed from: A2.l$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class C7651b extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpResponse f83e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7651b(HttpResponse httpResponse) {
                super(0);
                this.f83e = httpResponse;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Success", this.f83e.m6278e() ? "true" : "false");
            }
        }

        /* JADX INFO: renamed from: A2.l$b$c */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class c extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpResponse f84e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HttpResponse httpResponse) {
                super(0);
                this.f84e = httpResponse;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Status code", String.valueOf(this.f84e.getStatusCode()));
            }
        }

        /* JADX INFO: renamed from: A2.l$b$d */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class d extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpResponse f85e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(HttpResponse httpResponse) {
                super(0);
                this.f85e = httpResponse;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                ResponseBodyMasker responseBodyMasker = ResponseBodyMasker.f20794a;
                String strM6274a = this.f85e.m6274a();
                if (strM6274a == null) {
                    strM6274a = "";
                }
                return Collections5.m22328p("Response", responseBodyMasker.m24752m(strM6274a));
            }
        }

        /* JADX INFO: renamed from: A2.l$b$e */
        /* JADX INFO: compiled from: HttpResponseExtensions.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class e extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Exception f86e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Exception exc) {
                super(0);
                this.f86e = exc;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                String message = this.f86e.getMessage();
                if (message == null && (message = Reflection.m19809b(this.f86e.getClass()).mo3863o()) == null) {
                    message = "";
                }
                return Collections5.m22328p("Exception", message);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(HttpResponse httpResponse) {
            super(1);
            this.f81e = httpResponse;
        }

        /* JADX INFO: renamed from: a */
        public final void m94a(TablePrinterPackager tablePrinter) {
            Intrinsics.m19859f(tablePrinter, "$this$tablePrinter");
            tablePrinter.m7507h("Request execution status");
            tablePrinter.m7508i(new a(this.f81e));
            tablePrinter.m7508i(new C7651b(this.f81e));
            tablePrinter.m7508i(new c(this.f81e));
            tablePrinter.m7508i(new d(this.f81e));
            Exception exception = this.f81e.getException();
            if (exception != null) {
                tablePrinter.m7508i(new e(exception));
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m94a(tablePrinterPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m92a(HttpResponse httpResponse, Logger2 logger) {
        Intrinsics.m19859f(httpResponse, "<this>");
        Intrinsics.m19859f(logger, "logger");
        if (logger.mo1492d()) {
            TablePrinterPackager2.m7509a(Collections5.m22328p("Name", "Value"), new a(logger), new b(httpResponse));
        }
    }
}
