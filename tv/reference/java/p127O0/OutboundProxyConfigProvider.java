package p127O0;

import com.adguard.corelibs.network.OutboundProxyMode;
import java.util.List;
import p016B6.InterfaceC0107a;
import p019C0.OutboundProxy;
import p019C0.OutboundProxyManager;
import p238a3.JsonSerializer2;
import p386n6.Collections5;
import p513X2.TablePrinterPackager;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: O0.b, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxyConfigProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"LO0/b;", "", "La3/c;", "jsonSerializer", "<init>", "(La3/c;)V", "", "proxyPort", "", "username", "password", "LC0/c;", "c", "(ILjava/lang/String;Ljava/lang/String;)LC0/c;", "LX2/e;", "tablePrinterPackager", "LC0/d$b$a;", "outboundProxyParams", "Lm6/E;", "b", "(LX2/e;LC0/d$b$a;)V", "a", "La3/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class OutboundProxyConfigProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: O0.b$a */
    /* JADX INFO: compiled from: OutboundProxyConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OutboundProxyManager.ParamsForProtection.OutboundProxyParams f3927e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams) {
            super(0);
            this.f3927e = outboundProxyParams;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Outbound Proxy enabled", "$" + (this.f3927e != null));
        }
    }

    /* JADX INFO: renamed from: O0.b$b */
    /* JADX INFO: compiled from: OutboundProxyConfigProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OutboundProxyManager.ParamsForProtection.OutboundProxyParams f3928e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OutboundProxyConfigProvider f3929i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams, OutboundProxyConfigProvider outboundProxyConfigProvider) {
            super(0);
            this.f3928e = outboundProxyParams;
            this.f3929i = outboundProxyConfigProvider;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Selected Outbound Proxy", String.valueOf(this.f3929i.jsonSerializer.mo8708c(this.f3928e.getSelectedOutboundProxy())));
        }
    }

    public OutboundProxyConfigProvider(JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
    }

    /* JADX INFO: renamed from: b */
    public final void m4712b(TablePrinterPackager tablePrinterPackager, OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams) {
        Intrinsics.m19859f(tablePrinterPackager, "tablePrinterPackager");
        tablePrinterPackager.m7508i(new a(outboundProxyParams));
        if (outboundProxyParams != null) {
            tablePrinterPackager.m7508i(new b(outboundProxyParams, this));
        }
    }

    /* JADX INFO: renamed from: c */
    public final OutboundProxy m4713c(int proxyPort, String username, String password) {
        Intrinsics.m19859f(username, "username");
        Intrinsics.m19859f(password, "password");
        return new OutboundProxy(51022, "AdGuard VPN Proxy", new OutboundProxy.Settings("127.0.0.1", proxyPort, OutboundProxyMode.SOCKS5, username, password, true, false, true, false, 320, null), false);
    }
}
