package R;

import J.b;
import a3.a;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import e3.d;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import n6.q;

/** FilteringSettingsImpExData.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"LR/c$a;", "La3/a;", "LR/c;", "<init>", "()V", "c", "()LR/c;", "Lf3/a;", "view", "b", "(Lf3/a;)LR/c;", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c$a implements a {
    public c$a() {
    }

    public c$a(h value) {
        this();
    }

    public Object a(f3.a value) {
        return this.b(value);
    }

    public c b(f3.a view) {
        String text;
        Boolean value;
        Boolean value2;
        Boolean value3;
        Integer integer;
        Boolean value4;
        Boolean value5;
        String text2;
        Boolean value6;
        Integer integer2;
        Boolean value7;
        Integer integer3;
        String text3;
        Boolean value8;
        Boolean value9;
        Boolean value10;
        Boolean value11;
        Boolean value12;
        Boolean value13;
        Boolean value14;
        Boolean value15;
        Boolean value16;
        Boolean value17;
        Boolean value18;
        ClientHelloSplitStrategy clientHelloSplitStrategy;
        label47: {
            p.f(view, "view");
            value15 = view.g(b.AdBlockingEnabled.getIdentifier());
            value18 = view.g(b.AnnoyancesBlockingEnabled.getIdentifier());
            value9 = view.g(b.BrowsingSecurityEnabled.getIdentifier());
            value2 = view.g(b.LanguageSpecificAdBlockingEnabled.getIdentifier());
            value12 = view.g(b.StealthModeEnabled.getIdentifier());
            value6 = view.g(b.SelfDestructingFirstPartyCookie.getIdentifier());
            integer = view.b(b.FirstPartyCookieValue.getIdentifier());
            value5 = view.g(b.SelfDestructingThirdPartyCookie.getIdentifier());
            integer2 = view.b(b.ThirdPartyCookieValue.getIdentifier());
            value3 = view.g(b.HideUserAgent.getIdentifier());
            text = view.o(b.CustomUserAgent.getIdentifier());
            value17 = view.g(b.HideIpAddress.getIdentifier());
            text2 = view.o(b.CustomIpAddress.getIdentifier());
            value16 = view.g(b.HideRefererFromThirdParties.getIdentifier());
            text3 = view.o(b.CustomReferer.getIdentifier());
            value10 = view.g(b.BlockLocation.getIdentifier());
            value11 = view.g(b.BlockPushApi.getIdentifier());
            value14 = view.g(b.BlockWebRtc.getIdentifier());
            value = view.g(b.DisableThirdPartyRequestsAuthorization.getIdentifier());
            value13 = view.g(b.DisableCacheForThirdPartyRequests.getIdentifier());
            value4 = view.g(b.RemoveXClientDataHeader.getIdentifier());
            value7 = view.g(b.ProtectFromDpi.getIdentifier());
            value8 = view.g(b.ClientHelloSplitFragmentEnabled.getIdentifier());
            integer3 = view.b(b.ClientHelloSplitFragmentSize.getIdentifier());
            String text4 = view.o(b.ClientHelloSplitStrategy.getIdentifier());
            if (text4 != null) {
                switch (text4.hashCode()) {
                    case -1813962579:
                        if (text4.equals("SniEnd")) {
                            clientHelloSplitStrategy = ClientHelloSplitStrategy.SniEnd;
                            break label47;
                        }
                        break;
                    case -256157565:
                        if (text4.equals("SniMiddle")) {
                            clientHelloSplitStrategy = ClientHelloSplitStrategy.SniMiddle;
                            break label47;
                        }
                        break;
                    case -120101967:
                        if (text4.equals("SniRandom")) {
                            clientHelloSplitStrategy = ClientHelloSplitStrategy.SniRandom;
                            break label47;
                        }
                        break;
                    case 67893076:
                        if (text4.equals("Fixed")) {
                            clientHelloSplitStrategy = ClientHelloSplitStrategy.Fixed;
                            break label47;
                        }
                        break;
                    case 551792564:
                        if (text4.equals("SniStart")) {
                            clientHelloSplitStrategy = ClientHelloSplitStrategy.SniStart;
                            break label47;
                        }
                        break;
                    case 1310089267:
                        if (text4.equals("TcpFixed")) {
                            clientHelloSplitStrategy = ClientHelloSplitStrategy.TcpFixed;
                            break label47;
                        }
                }
            }

            clientHelloSplitStrategy = null;
        }

        Boolean value19 = view.g(b.HttpSplitFragmentEnabled.getIdentifier());
        Integer integer4 = view.b(b.HttpSplitFragmentSize.getIdentifier());
        Integer integer5 = view.b(b.SplitDelayMs.getIdentifier());
        Boolean value20 = view.g(b.HttpSpaceJuggling.getIdentifier());
        Boolean value21 = view.g(b.IncreaseFirstPacketSize.getIdentifier());
        Boolean value22 = view.g(b.SendDoNotTrackSignals.getIdentifier());
        Boolean value23 = view.g(b.HideSearchQuery.getIdentifier());
        Boolean value24 = view.g(b.WriteHar.getIdentifier());
        String identifier = b.AdBlockingPermissionsList.getIdentifier();
        e3.d$a value25 = d.j;
        Map map = (Map)view.p(identifier, value25.a());
        Map map2 = (Map)view.p(b.TrafficFilteringPermissionsList.getIdentifier(), value25.a());
        Boolean value26 = view.g(b.UserFiltersEnabled.getIdentifier());
        List list = view.m(b.AllUserRules.getIdentifier(), R.c$a$a.e);
        List list2;
        if (list != null) {
            list2 = q.j0(list);
        } else {
            list2 = null;
        }

        List list3 = view.m(b.DisabledUserRules.getIdentifier(), R.c$a$b.e);
        List list4;
        if (list3 != null) {
            list4 = q.j0(list3);
        } else {
            list4 = null;
        }

        return new c(
            value15,
            value18,
            value9,
            value2,
            value12,
            value6,
            integer,
            value5,
            integer2,
            value3,
            text,
            value17,
            text2,
            value16,
            text3,
            value10,
            value11,
            value14,
            value,
            value13,
            value4,
            value7,
            value8,
            integer3,
            clientHelloSplitStrategy,
            value19,
            integer4,
            integer5,
            value20,
            value21,
            value22,
            value23,
            value24,
            map,
            map2,
            value26,
            list2,
            list4,
            view.g(b.AllowListEnabled.getIdentifier()),
            view.o(b.AllAllowListRules.getIdentifier()),
            view.o(b.DisabledAllowListRules.getIdentifier()),
            null,
            null
        );
    }

    public final c c() {
        return new c(
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null,
            null
        );
    }
}
