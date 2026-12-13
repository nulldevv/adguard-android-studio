package p450u0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.CollectionExtensions;
import p238a3.JsonSerializer2;
import p283d3.ListDeserializer;
import p303f3.SerializedJsonView;
import p323h3.StorageKeyImpl;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Iterables2;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p423r3.AbstractC7007c;
import p423r3.PreferencesAdapter;
import p481x1.DnsServerType_N90_53d8b62d;
import p481x1.DnsServer_N90_53d8b62d;
import p481x1.OptionalHolder_N90_53d8b62d;
import p491y1.DnsServerType_N91_98309020;
import p491y1.DnsServer_N91_98309020;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: u0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N91.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001b"}, m19802d2 = {"Lu0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "La3/c;", "jsonSerializer", "<init>", "(Lq3/g;Landroid/content/Context;La3/c;)V", "Lq3/b;", "a", "()Lq3/b;", "Lx1/b;", "Ly1/b;", "e", "(Lx1/b;)Ly1/b;", "Lx1/a;", "Ly1/a;", "f", "(Lx1/a;)Ly1/a;", DateTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "La3/c;", "", "Ljava/lang/String;", "actualPrefFileName", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N91 extends Adaptation {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String actualPrefFileName;

    /* JADX INFO: renamed from: u0.a$a */
    /* JADX INFO: compiled from: Adaptation_N91.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20935a;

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
            f20935a = iArr;
        }
    }

    /* JADX INFO: renamed from: u0.a$b */
    /* JADX INFO: compiled from: Adaptation_N91.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Ly1/b;", "serverList", "", "a", "(Ljava/util/List;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends DnsServer_N91_98309020>, String> {

        /* JADX INFO: renamed from: u0.a$b$a */
        /* JADX INFO: compiled from: Adaptation_N91.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/b;", "rootView", "Lm6/E;", "a", "(Lf3/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SerializedJsonView, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<DnsServer_N91_98309020> f20937e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<DnsServer_N91_98309020> list) {
                super(1);
                this.f20937e = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m25095a(SerializedJsonView rootView) {
                Intrinsics.m19859f(rootView, "rootView");
                rootView.mo10244j(this.f20937e);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
                m25095a(serializedJsonView);
                return Unit.f18551a;
            }
        }

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(List<DnsServer_N91_98309020> serverList) {
            Intrinsics.m19859f(serverList, "serverList");
            return Adaptation_N91.this.jsonSerializer.mo8709d(new a(serverList));
        }
    }

    /* JADX INFO: renamed from: u0.a$c */
    /* JADX INFO: compiled from: Adaptation_N91.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "json", "Lx1/c;", "Lx1/b;", "a", "(Ljava/lang/String;)Lx1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, OptionalHolder_N90_53d8b62d<DnsServer_N90_53d8b62d>> {
        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder_N90_53d8b62d<DnsServer_N90_53d8b62d> invoke(String json) {
            Intrinsics.m19859f(json, "json");
            return (OptionalHolder_N90_53d8b62d) Adaptation_N91.this.jsonSerializer.mo8706a(json, OptionalHolder_N90_53d8b62d.INSTANCE.m25722a(DnsServer_N90_53d8b62d.INSTANCE));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N91(InterfaceC6946g adapterFactory, Context context, JsonSerializer2 jsonSerializer) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.context = context;
        this.jsonSerializer = jsonSerializer;
        this.actualPrefFileName = "base";
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        DnsServer_N90_53d8b62d dnsServer_N90_53d8b62d;
        PreferencesAdapter preferencesAdapterMo21177a = getAdapterFactory().mo21177a(new AbstractC7007c.a(this.actualPrefFileName, this.context));
        ArrayList arrayList = null;
        OptionalHolder_N90_53d8b62d optionalHolder_N90_53d8b62d = (OptionalHolder_N90_53d8b62d) preferencesAdapterMo21177a.mo18794o(new StorageKeyImpl("dns_selected_server"), null, new c());
        Integer numValueOf = (optionalHolder_N90_53d8b62d == null || (dnsServer_N90_53d8b62d = (DnsServer_N90_53d8b62d) optionalHolder_N90_53d8b62d.m25721a()) == null) ? null : Integer.valueOf(dnsServer_N90_53d8b62d.getId());
        if (numValueOf != null && numValueOf.intValue() != Integer.MIN_VALUE) {
            preferencesAdapterMo21177a.mo18793n(new StorageKeyImpl("selected_dns_server_id"), numValueOf);
            preferencesAdapterMo21177a.mo18797r(new StorageKeyImpl("dns_selected_server"), null);
        }
        String strMo18782c = preferencesAdapterMo21177a.mo18782c(new StorageKeyImpl("dns_custom_servers"), null);
        if (strMo18782c != null) {
            List list = (List) this.jsonSerializer.mo8706a(strMo18782c, new ListDeserializer(DnsServer_N90_53d8b62d.INSTANCE));
            if (list != null) {
                arrayList = new ArrayList(Iterables2.m22336x(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(m25092e((DnsServer_N90_53d8b62d) it.next()));
                }
            }
            preferencesAdapterMo21177a.mo18798s(new StorageKeyImpl("dns_custom_servers"), CollectionExtensions.m86b(arrayList), new b());
        }
        return AdaptationResult.a.f19660a;
    }

    /* JADX INFO: renamed from: e */
    public final DnsServer_N91_98309020 m25092e(DnsServer_N90_53d8b62d dnsServer_N90_53d8b62d) {
        return new DnsServer_N91_98309020(dnsServer_N90_53d8b62d.getId(), dnsServer_N90_53d8b62d.getName(), m25093f(dnsServer_N90_53d8b62d.getType()), dnsServer_N90_53d8b62d.m25717d());
    }

    /* JADX INFO: renamed from: f */
    public final DnsServerType_N91_98309020 m25093f(DnsServerType_N90_53d8b62d dnsServerType_N90_53d8b62d) {
        switch (a.f20935a[dnsServerType_N90_53d8b62d.ordinal()]) {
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
