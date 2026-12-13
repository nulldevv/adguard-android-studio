package p070H;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.List;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: H.w */
/* JADX INFO: compiled from: FirewallStrategies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B#\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u0082\u0001\n\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, m34209d2 = {"LH/w;", "LH/A;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "code", "", "reason", "<init>", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ILjava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "c", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "j", "I", "b", "()I", "k", "a", "LH/k;", "LH/l;", "LH/m;", "LH/n;", "LH/o;", "LH/p;", "LH/q;", "LH/r;", "LH/s;", "LH/t;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractC0712w extends AbstractC0687A {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final NetworkType networkType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int code;

    /* JADX INFO: renamed from: H.w$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirewallStrategies.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LH/w$a;", "LX3/a;", "LH/w;", "<init>", "()V", "", "E", "", Action.NAME_ATTRIBUTE, "default", "e", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", "Lc4/a;", "view", DateTokenConverter.CONVERTER_KEY, "(Lc4/a;)LH/w;", "strategy", "f", "(LH/w;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<AbstractC0712w> {

        /* JADX INFO: renamed from: H.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirewallStrategies.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LH/w;", "a", "(Lc4/a;)LH/w;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10892a extends Lambda implements Function1<DeserializedJsonView, AbstractC0712w> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f2877e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10892a(String str) {
                super(1);
                this.f2877e = str;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC0712w invoke(DeserializedJsonView view) {
                NetworkType networkType;
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("networkType");
                if (strMo13978p == null || (networkType = (NetworkType) AbstractC0712w.INSTANCE.m4079e(strMo13978p, NetworkType.None)) == null) {
                    networkType = NetworkType.None;
                }
                String str = this.f2877e;
                switch (str.hashCode()) {
                    case -2099563904:
                        if (str.equals("blockedByAppRuleOnRoaming")) {
                            return new C0702m(networkType);
                        }
                        break;
                    case -1833550843:
                        if (str.equals("blockedGloballyOnCellular")) {
                            return new C0705p(networkType);
                        }
                        break;
                    case -1615466646:
                        if (str.equals("blockedByAppRuleOnCellularWhenScreenTurnedOff")) {
                            return new C0701l(networkType);
                        }
                        break;
                    case -1572366544:
                        if (str.equals("blockedGloballyOnWifi")) {
                            return new C0708s(networkType);
                        }
                        break;
                    case -1433552354:
                        if (str.equals("blockedGloballyOnRoaming")) {
                            return new C0707r(networkType);
                        }
                        break;
                    case -1005072413:
                        if (str.equals("blockedByAppRuleOnCellular")) {
                            return new C0700k(networkType);
                        }
                        break;
                    case -696761603:
                        if (str.equals("blockedGloballyOnWifiWhenScreenTurnedOff")) {
                            return new C0709t(networkType);
                        }
                        break;
                    case -170084513:
                        if (str.equals("blockedByAppRuleOnWifiWhenScreenTurnedOff")) {
                            return new C0704o(networkType);
                        }
                        break;
                    case 534366734:
                        if (str.equals("blockedByAppRuleOnWifi")) {
                            return new C0703n(networkType);
                        }
                        break;
                    case 1783004168:
                        if (str.equals("blockedGloballyOnCellularWhenScreenTurnedOff")) {
                            return new C0706q(networkType);
                        }
                        break;
                }
                return new C0708s(networkType);
            }
        }

        public Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final <E extends Enum<E>> E m4079e(String name, E e10) {
            Class<?> cls = e10.getClass();
            Intrinsics3.m34265e(cls, "null cannot be cast to non-null type java.lang.Class<E of com.adguard.android.management.firewall.FirewallBlockingStrategy.Companion.parseEnumOrDefault>");
            try {
                E e11 = (E) Enum.valueOf(cls, name);
                Intrinsics3.m34264d(e11);
                return e11;
            } catch (IllegalArgumentException unused) {
                return e10;
            }
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public AbstractC0712w mo0a(DeserializedJsonView view) {
            String str;
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null || (str = (String) _Collections.m28216n0(listMo13971i)) == null) {
                return new C0708s(NetworkType.None);
            }
            AbstractC0712w abstractC0712w = (AbstractC0712w) view.mo13973k(str, new C10892a(str));
            return abstractC0712w == null ? new C0708s(NetworkType.None) : abstractC0712w;
        }

        /* JADX INFO: renamed from: f */
        public final String m4081f(AbstractC0712w strategy) {
            if (strategy instanceof C0705p) {
                return "blockedGloballyOnCellular";
            }
            if (strategy instanceof C0706q) {
                return "blockedGloballyOnCellularWhenScreenTurnedOff";
            }
            if (strategy instanceof C0708s) {
                return "blockedGloballyOnWifi";
            }
            if (strategy instanceof C0709t) {
                return "blockedGloballyOnWifiWhenScreenTurnedOff";
            }
            if (strategy instanceof C0700k) {
                return "blockedByAppRuleOnCellular";
            }
            if (strategy instanceof C0701l) {
                return "blockedByAppRuleOnCellularWhenScreenTurnedOff";
            }
            if (strategy instanceof C0703n) {
                return "blockedByAppRuleOnWifi";
            }
            if (strategy instanceof C0704o) {
                return "blockedByAppRuleOnWifiWhenScreenTurnedOff";
            }
            if (strategy instanceof C0702m) {
                return "blockedByAppRuleOnRoaming";
            }
            if (strategy instanceof C0707r) {
                return "blockedGloballyOnRoaming";
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: H.w$b */
    /* JADX INFO: compiled from: FirewallStrategies.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SerializedJsonView, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4083a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("networkType", AbstractC0712w.this.getNetworkType().name());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m4083a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    public /* synthetic */ AbstractC0712w(NetworkType networkType, int i10, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(networkType, i10, str);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final NetworkType getNetworkType() {
        return this.networkType;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13994b(INSTANCE.m4081f(this), new b());
    }

    public AbstractC0712w(NetworkType networkType, int i10, String str) {
        super(str, null);
        this.networkType = networkType;
        this.code = i10;
    }
}
