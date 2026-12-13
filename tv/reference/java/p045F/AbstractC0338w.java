package p045F;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.List;
import p238a3.JsonDeserializable;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: F.w */
/* JADX INFO: compiled from: FirewallStrategies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B#\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\n\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, m19802d2 = {"LF/w;", "LF/A;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "code", "", "reason", "<init>", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ILjava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "c", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "j", "I", "b", "()I", "k", "a", "LF/k;", "LF/l;", "LF/m;", "LF/n;", "LF/o;", "LF/p;", "LF/q;", "LF/r;", "LF/s;", "LF/t;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractC0338w extends AbstractC0313A {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final NetworkType networkType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int code;

    /* JADX INFO: renamed from: F.w$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirewallStrategies.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LF/w$a;", "La3/a;", "LF/w;", "<init>", "()V", "", "E", "", Action.NAME_ATTRIBUTE, "default", "e", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", "Lf3/a;", "view", DateTokenConverter.CONVERTER_KEY, "(Lf3/a;)LF/w;", "strategy", "f", "(LF/w;)Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<AbstractC0338w> {

        /* JADX INFO: renamed from: F.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirewallStrategies.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "LF/w;", "a", "(Lf3/a;)LF/w;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7667a extends Lambda implements Function1<DeserializedJsonView, AbstractC0338w> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f1161e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7667a(String str) {
                super(1);
                this.f1161e = str;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC0338w invoke(DeserializedJsonView view) {
                NetworkType networkType;
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o("networkType");
                if (strMo10221o == null || (networkType = (NetworkType) AbstractC0338w.INSTANCE.m1379e(strMo10221o, NetworkType.None)) == null) {
                    networkType = NetworkType.None;
                }
                String str = this.f1161e;
                switch (str.hashCode()) {
                    case -2099563904:
                        if (str.equals("blockedByAppRuleOnRoaming")) {
                            return new C0328m(networkType);
                        }
                        break;
                    case -1833550843:
                        if (str.equals("blockedGloballyOnCellular")) {
                            return new C0331p(networkType);
                        }
                        break;
                    case -1615466646:
                        if (str.equals("blockedByAppRuleOnCellularWhenScreenTurnedOff")) {
                            return new C0327l(networkType);
                        }
                        break;
                    case -1572366544:
                        if (str.equals("blockedGloballyOnWifi")) {
                            return new C0334s(networkType);
                        }
                        break;
                    case -1433552354:
                        if (str.equals("blockedGloballyOnRoaming")) {
                            return new C0333r(networkType);
                        }
                        break;
                    case -1005072413:
                        if (str.equals("blockedByAppRuleOnCellular")) {
                            return new C0326k(networkType);
                        }
                        break;
                    case -696761603:
                        if (str.equals("blockedGloballyOnWifiWhenScreenTurnedOff")) {
                            return new C0335t(networkType);
                        }
                        break;
                    case -170084513:
                        if (str.equals("blockedByAppRuleOnWifiWhenScreenTurnedOff")) {
                            return new C0330o(networkType);
                        }
                        break;
                    case 534366734:
                        if (str.equals("blockedByAppRuleOnWifi")) {
                            return new C0329n(networkType);
                        }
                        break;
                    case 1783004168:
                        if (str.equals("blockedGloballyOnCellularWhenScreenTurnedOff")) {
                            return new C0332q(networkType);
                        }
                        break;
                }
                return new C0334s(networkType);
            }
        }

        public Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final <E extends Enum<E>> E m1379e(String name, E e9) {
            Class<?> cls = e9.getClass();
            Intrinsics.m19857d(cls, "null cannot be cast to non-null type java.lang.Class<E of com.adguard.android.management.firewall.FirewallBlockingStrategy.Companion.parseEnumOrDefault>");
            try {
                E e10 = (E) Enum.valueOf(cls, name);
                Intrinsics.m19856c(e10);
                return e10;
            } catch (IllegalArgumentException unused) {
                return e9;
            }
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public AbstractC0338w mo7a(DeserializedJsonView view) {
            String str;
            Intrinsics.m19859f(view, "view");
            List<String> listMo10215i = view.mo10215i();
            if (listMo10215i == null || (str = (String) _Collections.m21925o0(listMo10215i)) == null) {
                return new C0334s(NetworkType.None);
            }
            AbstractC0338w abstractC0338w = (AbstractC0338w) view.mo10217k(str, new C7667a(str));
            return abstractC0338w == null ? new C0334s(NetworkType.None) : abstractC0338w;
        }

        /* JADX INFO: renamed from: f */
        public final String m1381f(AbstractC0338w strategy) {
            if (strategy instanceof C0331p) {
                return "blockedGloballyOnCellular";
            }
            if (strategy instanceof C0332q) {
                return "blockedGloballyOnCellularWhenScreenTurnedOff";
            }
            if (strategy instanceof C0334s) {
                return "blockedGloballyOnWifi";
            }
            if (strategy instanceof C0335t) {
                return "blockedGloballyOnWifiWhenScreenTurnedOff";
            }
            if (strategy instanceof C0326k) {
                return "blockedByAppRuleOnCellular";
            }
            if (strategy instanceof C0327l) {
                return "blockedByAppRuleOnCellularWhenScreenTurnedOff";
            }
            if (strategy instanceof C0329n) {
                return "blockedByAppRuleOnWifi";
            }
            if (strategy instanceof C0330o) {
                return "blockedByAppRuleOnWifiWhenScreenTurnedOff";
            }
            if (strategy instanceof C0328m) {
                return "blockedByAppRuleOnRoaming";
            }
            if (strategy instanceof C0333r) {
                return "blockedGloballyOnRoaming";
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: F.w$b */
    /* JADX INFO: compiled from: FirewallStrategies.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "view", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SerializedJsonView, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1383a(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b("networkType", AbstractC0338w.this.getNetworkType().name());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m1383a(serializedJsonView);
            return Unit.f18551a;
        }
    }

    public /* synthetic */ AbstractC0338w(NetworkType networkType, int i9, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(networkType, i9, str);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final NetworkType getNetworkType() {
        return this.networkType;
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10235a(INSTANCE.m1381f(this), new b());
    }

    public AbstractC0338w(NetworkType networkType, int i9, String str) {
        super(str, null);
        this.networkType = networkType;
        this.code = i9;
    }
}
