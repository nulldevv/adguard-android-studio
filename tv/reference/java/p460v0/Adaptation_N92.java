package p460v0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.fasterxml.jackson.core.JsonLocation;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p070H6._Ranges;
import p238a3.JsonSerializer2;
import p303f3.DeserializedJsonView;
import p353k3.DatabaseAdapter;
import p353k3.DatabaseInfo;
import p353k3.Row2;
import p353k3.RowIterator;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6._Collections;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p416q6.Comparisons3;
import p501z1.FilteringLogEvent_N92_fabac9d7;
import p501z1.FilteringLogTableInfo_N92_fabac9d7;
import p506z6.AutoCloseableJVM;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: v0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N92.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0002\t\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0013"}, m19802d2 = {"Lv0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "La3/c;", "jsonSerializer", "<init>", "(Lq3/g;La3/c;)V", "Lq3/b;", "a", "()Lq3/b;", "Lz1/a;", NotificationCompat.CATEGORY_EVENT, "", DateTokenConverter.CONVERTER_KEY, "(Lz1/a;)J", "La3/c;", "e", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N92 extends Adaptation {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f21061f = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation_N92.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: v0.a$b, reason: from toString */
    /* JADX INFO: compiled from: Adaptation_N92.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"Lv0/a$b;", "", "", "id", "timestamp", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class RecordWithTimestamp {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long timestamp;

        public RecordWithTimestamp(long j9, long j10) {
            this.id = j9;
            this.timestamp = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecordWithTimestamp)) {
                return false;
            }
            RecordWithTimestamp recordWithTimestamp = (RecordWithTimestamp) other;
            return this.id == recordWithTimestamp.id && this.timestamp == recordWithTimestamp.timestamp;
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + Long.hashCode(this.timestamp);
        }

        public String toString() {
            return "RecordWithTimestamp(id=" + this.id + ", timestamp=" + this.timestamp + ")";
        }
    }

    /* JADX INFO: renamed from: v0.a$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d(Long.valueOf(((RecordWithTimestamp) t9).getTimestamp()), Long.valueOf(((RecordWithTimestamp) t10).getTimestamp()));
        }
    }

    /* JADX INFO: renamed from: v0.a$d */
    /* JADX INFO: compiled from: Adaptation_N92.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "view", "Lz1/a;", "a", "(Lf3/a;)Lz1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<DeserializedJsonView, FilteringLogEvent_N92_fabac9d7> {

        /* JADX INFO: renamed from: e */
        public static final d f21065e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilteringLogEvent_N92_fabac9d7 invoke(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return FilteringLogEvent_N92_fabac9d7.INSTANCE.mo7a(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N92(InterfaceC6946g adapterFactory, JsonSerializer2 jsonSerializer) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005f  */
    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() throws Exception {
        long jLongValue;
        Logger2 logger2 = f21061f;
        logger2.info("Applying adaptation N92: reducing filtering_log table size to 10000 rows");
        DatabaseAdapter databaseAdapterMo21178c = getAdapterFactory().mo21178c(new DatabaseInfo(getAdapterFactory().getFsAdapter().mo18832q().mo22546b("databases").mo22546b("base.db")));
        FilteringLogTableInfo_N92_fabac9d7 filteringLogTableInfo_N92_fabac9d7 = FilteringLogTableInfo_N92_fabac9d7.f21920c;
        RowIterator rowIteratorM15359a = databaseAdapterMo21178c.mo19230R(filteringLogTableInfo_N92_fabac9d7, "SELECT COUNT(*) FROM filtering_log").m15359a();
        int size = 0;
        if (rowIteratorM15359a != null) {
            try {
                Long l9 = rowIteratorM15359a.next().getLong(0);
                AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
                if (l9 != null) {
                    jLongValue = l9.longValue();
                } else {
                    jLongValue = 0;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                    throw th2;
                }
            }
        } else {
            jLongValue = 0;
        }
        logger2.info("Current records count: " + jLongValue);
        if (jLongValue <= 10000) {
            logger2.info("No cleanup needed, records count is within limit");
            return AdaptationResult.a.f19660a;
        }
        RowIterator rowIteratorM15359a2 = databaseAdapterMo21178c.mo19230R(filteringLogTableInfo_N92_fabac9d7, "SELECT id, event FROM filtering_log").m15359a();
        if (rowIteratorM15359a2 == null) {
            return new AdaptationResult.c("Failed to select records from filtering log table");
        }
        ArrayList arrayList = new ArrayList();
        while (rowIteratorM15359a2.hasNext()) {
            try {
                Row2 next = rowIteratorM15359a2.next();
                Long l10 = next.getLong(0);
                if (l10 != null) {
                    long jLongValue2 = l10.longValue();
                    String strMo19271c = next.mo19271c(1);
                    if (strMo19271c != null) {
                        try {
                            FilteringLogEvent_N92_fabac9d7 filteringLogEvent_N92_fabac9d7 = (FilteringLogEvent_N92_fabac9d7) this.jsonSerializer.mo8707b(strMo19271c, d.f21065e);
                            if (filteringLogEvent_N92_fabac9d7 != null) {
                                arrayList.add(new RecordWithTimestamp(jLongValue2, m25418d(filteringLogEvent_N92_fabac9d7)));
                            } else {
                                f21061f.warn("Failed to deserialize event for id=" + jLongValue2 + ", will keep it");
                            }
                        } catch (Exception e9) {
                            f21061f.warn("Exception while deserializing event for id=" + jLongValue2 + ": " + e9.getMessage() + ", will keep it");
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AutoCloseableJVM.m26383a(rowIteratorM15359a2, th3);
                    throw th4;
                }
            }
        }
        Unit unit = Unit.f18551a;
        AutoCloseableJVM.m26383a(rowIteratorM15359a2, null);
        List listM21895U0 = _Collections.m21895U0(_Collections.m21893S0(arrayList, new c()), _Ranges.m2279c(arrayList.size() - 10000, 0));
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM21895U0, 10));
        Iterator it = listM21895U0.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((RecordWithTimestamp) it.next()).getId()));
        }
        if (arrayList2.isEmpty()) {
            f21061f.info("No records to delete after parsing");
            return AdaptationResult.a.f19660a;
        }
        f21061f.info("Deleting " + arrayList2.size() + " old records");
        for (List list : _Collections.m21903a0(arrayList2, JsonLocation.MAX_CONTENT_SNIPPET)) {
            String strM21932v0 = _Collections.m21932v0(list, ",", null, null, 0, null, null, 62, null);
            if (databaseAdapterMo21178c.mo19229K0(FilteringLogTableInfo_N92_fabac9d7.f21920c, "DELETE FROM filtering_log WHERE id IN (" + strM21932v0 + ")")) {
                size += list.size();
            } else {
                f21061f.warn("Failed to delete batch of " + list.size() + " records");
            }
        }
        f21061f.info("Successfully deleted " + size + " old records from filtering_log");
        return size > 0 ? AdaptationResult.a.f19660a : new AdaptationResult.c("Failed to delete any records");
    }

    /* JADX INFO: renamed from: d */
    public final long m25418d(FilteringLogEvent_N92_fabac9d7 event) {
        if (event instanceof FilteringLogEvent_N92_fabac9d7.BlockedByFirewallRequest) {
            return ((FilteringLogEvent_N92_fabac9d7.BlockedByFirewallRequest) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.BlockedByNetworkRuleRequest) {
            return ((FilteringLogEvent_N92_fabac9d7.BlockedByNetworkRuleRequest) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.BlockedGQuicRequest) {
            return ((FilteringLogEvent_N92_fabac9d7.BlockedGQuicRequest) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.BlockedStunRequest) {
            return ((FilteringLogEvent_N92_fabac9d7.BlockedStunRequest) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.BypassedRequest) {
            return ((FilteringLogEvent_N92_fabac9d7.BypassedRequest) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.WhitelistedByNetworkRuleRequest) {
            return ((FilteringLogEvent_N92_fabac9d7.WhitelistedByNetworkRuleRequest) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.ProcessedProxyRequest) {
            return ((FilteringLogEvent_N92_fabac9d7.ProcessedProxyRequest) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.RemovedHtmlElement) {
            return ((FilteringLogEvent_N92_fabac9d7.RemovedHtmlElement) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.ModifiedCookie) {
            return ((FilteringLogEvent_N92_fabac9d7.ModifiedCookie) event).getCreationTime();
        }
        if (event instanceof FilteringLogEvent_N92_fabac9d7.DnsRequest) {
            return ((FilteringLogEvent_N92_fabac9d7.DnsRequest) event).getStartTime();
        }
        throw new NoWhenBranchMatchedException();
    }
}
