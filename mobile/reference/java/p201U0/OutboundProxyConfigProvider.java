package p201U0;

import com.adguard.corelibs.network.OutboundProxyMode;
import java.util.List;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p234X3.JsonSerializer2;
import p334f7.Collections4;
import p488t7.InterfaceC10177a;
import p560U3.TablePrinterPackager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U0.b, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxyConfigProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LU0/b;", "", "LX3/c;", "jsonSerializer", "<init>", "(LX3/c;)V", "", "proxyPort", "", "username", "password", "LI0/c;", "c", "(ILjava/lang/String;Ljava/lang/String;)LI0/c;", "LU3/e;", "tablePrinterPackager", "LI0/d$b$a;", "outboundProxyParams", "Le7/E;", "b", "(LU3/e;LI0/d$b$a;)V", "a", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OutboundProxyConfigProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: U0.b$a */
    /* JADX INFO: compiled from: OutboundProxyConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OutboundProxyManager.ParamsForProtection.OutboundProxyParams f10268e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams) {
            super(0);
            this.f10268e = outboundProxyParams;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Outbound Proxy enabled", "$" + (this.f10268e != null));
        }
    }

    /* JADX INFO: renamed from: U0.b$b */
    /* JADX INFO: compiled from: OutboundProxyConfigProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OutboundProxyManager.ParamsForProtection.OutboundProxyParams f10269e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OutboundProxyConfigProvider f10270i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams, OutboundProxyConfigProvider outboundProxyConfigProvider) {
            super(0);
            this.f10269e = outboundProxyParams;
            this.f10270i = outboundProxyConfigProvider;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Selected Outbound Proxy", String.valueOf(this.f10270i.jsonSerializer.mo13518c(this.f10269e.getSelectedOutboundProxy())));
        }
    }

    public OutboundProxyConfigProvider(JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
    }

    /* JADX INFO: renamed from: b */
    public final void m11730b(TablePrinterPackager tablePrinterPackager, OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams) {
        Intrinsics3.m34267g(tablePrinterPackager, "tablePrinterPackager");
        tablePrinterPackager.m11788i(new a(outboundProxyParams));
        if (outboundProxyParams != null) {
            tablePrinterPackager.m11788i(new b(outboundProxyParams, this));
        }
    }

    /* JADX INFO: renamed from: c */
    public final OutboundProxy m11731c(int proxyPort, String username, String password) {
        Intrinsics3.m34267g(username, "username");
        Intrinsics3.m34267g(password, "password");
        return new OutboundProxy(51022, "AdGuard VPN Proxy", new OutboundProxy.Settings("127.0.0.1", proxyPort, OutboundProxyMode.SOCKS5, username, password, true, false, true, false, 320, null), false);
    }
}
