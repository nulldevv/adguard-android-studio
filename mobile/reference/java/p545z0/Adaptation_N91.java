package p545z0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p082I1.DnsServerType_N90_53d8b62d;
import p082I1.DnsServer_N90_53d8b62d;
import p082I1.OptionalHolder_N90_53d8b62d;
import p092J1.DnsServerType_N91_98309020;
import p092J1.DnsServer_N91_98309020;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p291c4.SerializedJsonView;
import p320e4.StorageKeyImpl;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p528x3.CollectionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: z0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N91.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lz0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LX3/c;", "jsonSerializer", "<init>", "(Ln4/g;Landroid/content/Context;LX3/c;)V", "Ln4/b;", "a", "()Ln4/b;", "LI1/b;", "LJ1/b;", "e", "(LI1/b;)LJ1/b;", "LI1/a;", "LJ1/a;", "f", "(LI1/a;)LJ1/a;", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "LX3/c;", "", "Ljava/lang/String;", "actualPrefFileName", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N91 extends Adaptation {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String actualPrefFileName;

    /* JADX INFO: renamed from: z0.a$a */
    /* JADX INFO: compiled from: Adaptation_N91.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42261a;

        static {
            int[] iArr = new int[DnsServerType_N90_53d8b62d.values().length];
            try {
                iArr[DnsServerType_N90_53d8b62d.Regular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DnsServerType_N90_53d8b62d.Encrypted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DnsServerType_N90_53d8b62d.DoH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DnsServerType_N90_53d8b62d.DoT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DnsServerType_N90_53d8b62d.DoQ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DnsServerType_N90_53d8b62d.Multitypes.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f42261a = iArr;
        }
    }

    /* JADX INFO: renamed from: z0.a$b */
    /* JADX INFO: compiled from: Adaptation_N91.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LJ1/b;", "serverList", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends DnsServer_N91_98309020>, String> {

        /* JADX INFO: renamed from: z0.a$b$a */
        /* JADX INFO: compiled from: Adaptation_N91.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "rootView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<DnsServer_N91_98309020> f42263e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<DnsServer_N91_98309020> list) {
                super(1);
                this.f42263e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m40608a(SerializedJsonView rootView) {
                Intrinsics3.m34267g(rootView, "rootView");
                rootView.mo14005m(this.f42263e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m40608a(serializedJsonView);
                return Unit.f31232a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<DnsServer_N91_98309020> serverList) {
            Intrinsics3.m34267g(serverList, "serverList");
            return Adaptation_N91.this.jsonSerializer.mo13519d(new a(serverList));
        }
    }

    /* JADX INFO: renamed from: z0.a$c */
    /* JADX INFO: compiled from: Adaptation_N91.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "json", "LI1/c;", "LI1/b;", "a", "(Ljava/lang/String;)LI1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, OptionalHolder_N90_53d8b62d<DnsServer_N90_53d8b62d>> {
        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder_N90_53d8b62d<DnsServer_N90_53d8b62d> invoke(String json) {
            Intrinsics3.m34267g(json, "json");
            return (OptionalHolder_N90_53d8b62d) Adaptation_N91.this.jsonSerializer.mo13517b(json, OptionalHolder_N90_53d8b62d.INSTANCE.m4647a(DnsServer_N90_53d8b62d.INSTANCE));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N91(InterfaceC9676g adapterFactory, Context context, JsonSerializer2 jsonSerializer) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.context = context;
        this.jsonSerializer = jsonSerializer;
        this.actualPrefFileName = "base";
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        DnsServer_N90_53d8b62d dnsServer_N90_53d8b62d;
        PreferencesAdapter preferencesAdapterMo9080e = getAdapterFactory().mo9080e(new AbstractC9808c.a(this.actualPrefFileName, this.context));
        ArrayList arrayList = null;
        OptionalHolder_N90_53d8b62d optionalHolder_N90_53d8b62d = (OptionalHolder_N90_53d8b62d) preferencesAdapterMo9080e.mo9381c(new StorageKeyImpl("dns_selected_server"), null, new c());
        Integer numValueOf = (optionalHolder_N90_53d8b62d == null || (dnsServer_N90_53d8b62d = (DnsServer_N90_53d8b62d) optionalHolder_N90_53d8b62d.m4646a()) == null) ? null : Integer.valueOf(dnsServer_N90_53d8b62d.getId());
        if (numValueOf != null && numValueOf.intValue() != Integer.MIN_VALUE) {
            preferencesAdapterMo9080e.mo9398t(new StorageKeyImpl("selected_dns_server_id"), numValueOf);
            preferencesAdapterMo9080e.mo9388j(new StorageKeyImpl("dns_selected_server"), null);
        }
        String strMo9392n = preferencesAdapterMo9080e.mo9392n(new StorageKeyImpl("dns_custom_servers"), null);
        if (strMo9392n != null) {
            List list = (List) this.jsonSerializer.mo13517b(strMo9392n, new ListDeserializer(DnsServer_N90_53d8b62d.INSTANCE));
            if (list != null) {
                arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(m40605e((DnsServer_N90_53d8b62d) it.next()));
                }
            }
            preferencesAdapterMo9080e.mo9387i(new StorageKeyImpl("dns_custom_servers"), CollectionExtensions.m39815b(arrayList), new b());
        }
        return AdaptationResult.a.f37562a;
    }

    /* JADX INFO: renamed from: e */
    public final DnsServer_N91_98309020 m40605e(DnsServer_N90_53d8b62d dnsServer_N90_53d8b62d) {
        return new DnsServer_N91_98309020(dnsServer_N90_53d8b62d.getId(), dnsServer_N90_53d8b62d.getName(), m40606f(dnsServer_N90_53d8b62d.getType()), dnsServer_N90_53d8b62d.m4642d());
    }

    /* JADX INFO: renamed from: f */
    public final DnsServerType_N91_98309020 m40606f(DnsServerType_N90_53d8b62d dnsServerType_N90_53d8b62d) {
        switch (a.f42261a[dnsServerType_N90_53d8b62d.ordinal()]) {
            case 1:
                return DnsServerType_N91_98309020.Regular;
            case 2:
                return DnsServerType_N91_98309020.Encrypted;
            case 3:
                return DnsServerType_N91_98309020.DoH;
            case 4:
                return DnsServerType_N91_98309020.DoT;
            case 5:
                return DnsServerType_N91_98309020.DoQ;
            case 6:
                return DnsServerType_N91_98309020.Multitypes;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
