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

/* JADX INFO: renamed from: H.v */
/* JADX INFO: compiled from: FirewallStrategies.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u001b\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\n\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, m34209d2 = {"LH/v;", "LH/A;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "", "reason", "<init>", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "b", "()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "j", "a", "LH/a;", "LH/b;", "LH/c;", "LH/d;", "LH/e;", "LH/f;", "LH/g;", "LH/h;", "LH/i;", "LH/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractC0711v extends AbstractC0687A {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final NetworkType networkType;

    /* JADX INFO: renamed from: H.v$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FirewallStrategies.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LH/v$a;", "LX3/a;", "LH/v;", "<init>", "()V", "Lc4/a;", "view", DateTokenConverter.CONVERTER_KEY, "(Lc4/a;)LH/v;", "strategy", "", "f", "(LH/v;)Ljava/lang/String;", "", "E", Action.NAME_ATTRIBUTE, "default", "e", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<AbstractC0711v> {

        /* JADX INFO: renamed from: H.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FirewallStrategies.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LH/v;", "a", "(Lc4/a;)LH/v;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10891a extends Lambda implements Function1<DeserializedJsonView, AbstractC0711v> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f2872e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10891a(String str) {
                super(1);
                this.f2872e = str;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC0711v invoke(DeserializedJsonView view) {
                NetworkType networkType;
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p("networkType");
                if (strMo13978p == null || (networkType = (NetworkType) AbstractC0711v.INSTANCE.m4071e(strMo13978p, NetworkType.None)) == null) {
                    networkType = NetworkType.None;
                }
                String str = this.f2872e;
                switch (str.hashCode()) {
                    case -1917023774:
                        if (str.equals("allowedGloballyOnRoaming")) {
                            return new C0697h(networkType);
                        }
                        break;
                    case -1764639065:
                        if (str.equals("allowedByAppRuleOnCellular")) {
                            return new C0690a(networkType);
                        }
                        break;
                    case -1119765806:
                        if (str.equals("allowedByAppRuleOnWifi")) {
                            return new C0693d(networkType);
                        }
                        break;
                    case 92691260:
                        if (str.equals("allowedByAppRuleOnRoaming")) {
                            return new C0692c(networkType);
                        }
                        break;
                    case 281945613:
                        if (str.equals("allowedByAppRuleOnWifiWhenScreenIsOff")) {
                            return new C0694e(networkType);
                        }
                        break;
                    case 358704321:
                        if (str.equals("allowedGloballyOnCellular")) {
                            return new C0695f(networkType);
                        }
                        break;
                    case 729578988:
                        if (str.equals("allowedGloballyOnWifi")) {
                            return new C0698i(networkType);
                        }
                        break;
                    case 740658099:
                        if (str.equals("allowedGloballyOnWifiWhenScreenIsOff")) {
                            return new C0699j(networkType);
                        }
                        break;
                    case 1228234136:
                        if (str.equals("allowedByAppRuleOnCellularWhenScreenIsOff")) {
                            return new C0691b(networkType);
                        }
                        break;
                    case 2037743678:
                        if (str.equals("allowedGloballyOnCellularWhenScreenIsOff")) {
                            return new C0696g(networkType);
                        }
                        break;
                }
                return new C0698i(networkType);
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public AbstractC0711v mo0a(DeserializedJsonView view) {
            String str;
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null || (str = (String) _Collections.m28216n0(listMo13971i)) == null) {
                return new C0698i(NetworkType.None);
            }
            AbstractC0711v abstractC0711v = (AbstractC0711v) view.mo13973k(str, new C10891a(str));
            return abstractC0711v == null ? new C0698i(NetworkType.None) : abstractC0711v;
        }

        /* JADX INFO: renamed from: e */
        public final <E extends Enum<E>> E m4071e(String name, E e10) {
            Class<?> cls = e10.getClass();
            Intrinsics3.m34265e(cls, "null cannot be cast to non-null type java.lang.Class<E of com.adguard.android.management.firewall.FirewallAllowingStrategy.Companion.parseEnumOrDefault>");
            try {
                E e11 = (E) Enum.valueOf(cls, name);
                Intrinsics3.m34264d(e11);
                return e11;
            } catch (IllegalArgumentException unused) {
                return e10;
            }
        }

        /* JADX INFO: renamed from: f */
        public final String m4072f(AbstractC0711v strategy) {
            if (strategy instanceof C0698i) {
                return "allowedGloballyOnWifi";
            }
            if (strategy instanceof C0699j) {
                return "allowedGloballyOnWifiWhenScreenIsOff";
            }
            if (strategy instanceof C0695f) {
                return "allowedGloballyOnCellular";
            }
            if (strategy instanceof C0696g) {
                return "allowedGloballyOnCellularWhenScreenIsOff";
            }
            if (strategy instanceof C0693d) {
                return "allowedByAppRuleOnWifi";
            }
            if (strategy instanceof C0694e) {
                return "allowedByAppRuleOnWifiWhenScreenIsOff";
            }
            if (strategy instanceof C0690a) {
                return "allowedByAppRuleOnCellular";
            }
            if (strategy instanceof C0691b) {
                return "allowedByAppRuleOnCellularWhenScreenIsOff";
            }
            if (strategy instanceof C0692c) {
                return "allowedByAppRuleOnRoaming";
            }
            if (strategy instanceof C0697h) {
                return "allowedGloballyOnRoaming";
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: H.v$b */
    /* JADX INFO: compiled from: FirewallStrategies.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "view", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SerializedJsonView, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4074a(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e("networkType", AbstractC0711v.this.getNetworkType().name());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m4074a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    public /* synthetic */ AbstractC0711v(NetworkType networkType, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(networkType, str);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final NetworkType getNetworkType() {
        return this.networkType;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13994b(INSTANCE.m4072f(this), new b());
    }

    public AbstractC0711v(NetworkType networkType, String str) {
        super(str, null);
        this.networkType = networkType;
    }
}
