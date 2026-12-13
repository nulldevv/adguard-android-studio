package p001A0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.fasterxml.jackson.core.JsonLocation;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p102K1.FilteringLogEvent_N92_fabac9d7;
import p102K1.FilteringLogTableInfo_N92_fabac9d7;
import p234X3.JsonSerializer2;
import p291c4.DeserializedJsonView;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7._Collections;
import p353h4.DatabaseAdapter;
import p353h4.DatabaseInfo;
import p353h4.Row2;
import p353h4.RowIterator;
import p367i7.Comparisons;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p466r7.AutoCloseableJVM;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N92.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0002\t\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0013"}, m34209d2 = {"LA0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "LX3/c;", "jsonSerializer", "<init>", "(Ln4/g;LX3/c;)V", "Ln4/b;", "a", "()Ln4/b;", "LK1/a;", NotificationCompat.CATEGORY_EVENT, "", DateTokenConverter.CONVERTER_KEY, "(LK1/a;)J", "LX3/c;", "e", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N92 extends Adaptation {

    /* JADX INFO: renamed from: f */
    public static final Logger2 f49f = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation_N92.class));

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: A0.a$b, reason: from toString */
    /* JADX INFO: compiled from: Adaptation_N92.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m34209d2 = {"LA0/a$b;", "", "", "id", "timestamp", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class RecordWithTimestamp {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long timestamp;

        public RecordWithTimestamp(long j10, long j11) {
            this.id = j10;
            this.timestamp = j11;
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

    /* JADX INFO: renamed from: A0.a$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Long.valueOf(((RecordWithTimestamp) t10).getTimestamp()), Long.valueOf(((RecordWithTimestamp) t11).getTimestamp()));
        }
    }

    /* JADX INFO: renamed from: A0.a$d */
    /* JADX INFO: compiled from: Adaptation_N92.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "LK1/a;", "a", "(Lc4/a;)LK1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<DeserializedJsonView, FilteringLogEvent_N92_fabac9d7> {

        /* JADX INFO: renamed from: e */
        public static final d f53e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilteringLogEvent_N92_fabac9d7 invoke(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return FilteringLogEvent_N92_fabac9d7.INSTANCE.mo0a(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N92(InterfaceC9676g adapterFactory, JsonSerializer2 jsonSerializer) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005f  */
    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() throws Exception {
        long jLongValue;
        Logger2 logger2 = f49f;
        logger2.info("Applying adaptation N92: reducing filtering_log table size to 10000 rows");
        DatabaseAdapter databaseAdapterMo9076a = getAdapterFactory().mo9076a(new DatabaseInfo(getAdapterFactory().getFsAdapter().getVirtualRootDir().mo34367b("databases").mo34367b("base.db")));
        FilteringLogTableInfo_N92_fabac9d7 filteringLogTableInfo_N92_fabac9d7 = FilteringLogTableInfo_N92_fabac9d7.f5990c;
        RowIterator rowIteratorM27612a = databaseAdapterMo9076a.mo635A(filteringLogTableInfo_N92_fabac9d7, "SELECT COUNT(*) FROM filtering_log").m27612a();
        int size = 0;
        if (rowIteratorM27612a != null) {
            try {
                Long l10 = rowIteratorM27612a.next().getLong(0);
                AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
                if (l10 != null) {
                    jLongValue = l10.longValue();
                } else {
                    jLongValue = 0;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                    throw th2;
                }
            }
        } else {
            jLongValue = 0;
        }
        logger2.info("Current records count: " + jLongValue);
        if (jLongValue <= 10000) {
            logger2.info("No cleanup needed, records count is within limit");
            return AdaptationResult.a.f37562a;
        }
        RowIterator rowIteratorM27612a2 = databaseAdapterMo9076a.mo635A(filteringLogTableInfo_N92_fabac9d7, "SELECT id, event FROM filtering_log").m27612a();
        if (rowIteratorM27612a2 == null) {
            return new AdaptationResult.c("Failed to select records from filtering log table");
        }
        ArrayList arrayList = new ArrayList();
        while (rowIteratorM27612a2.hasNext()) {
            try {
                Row2 next = rowIteratorM27612a2.next();
                Long l11 = next.getLong(0);
                if (l11 != null) {
                    long jLongValue2 = l11.longValue();
                    String strMo29551c = next.mo29551c(1);
                    if (strMo29551c != null) {
                        try {
                            FilteringLogEvent_N92_fabac9d7 filteringLogEvent_N92_fabac9d7 = (FilteringLogEvent_N92_fabac9d7) this.jsonSerializer.mo13516a(strMo29551c, d.f53e);
                            if (filteringLogEvent_N92_fabac9d7 != null) {
                                arrayList.add(new RecordWithTimestamp(jLongValue2, m17d(filteringLogEvent_N92_fabac9d7)));
                            } else {
                                f49f.warn("Failed to deserialize event for id=" + jLongValue2 + ", will keep it");
                            }
                        } catch (Exception e10) {
                            f49f.warn("Exception while deserializing event for id=" + jLongValue2 + ": " + e10.getMessage() + ", will keep it");
                        }
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AutoCloseableJVM.m37778a(rowIteratorM27612a2, th3);
                    throw th4;
                }
            }
        }
        Unit unit = Unit.f31232a;
        AutoCloseableJVM.m37778a(rowIteratorM27612a2, null);
        List listM28187U0 = _Collections.m28187U0(_Collections.m28185S0(arrayList, new c()), _Ranges.m40819c(arrayList.size() - 10000, 0));
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM28187U0, 10));
        Iterator it = listM28187U0.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((RecordWithTimestamp) it.next()).getId()));
        }
        if (arrayList2.isEmpty()) {
            f49f.info("No records to delete after parsing");
            return AdaptationResult.a.f37562a;
        }
        f49f.info("Deleting " + arrayList2.size() + " old records");
        for (List list : _Collections.m28195a0(arrayList2, JsonLocation.MAX_CONTENT_SNIPPET)) {
            String strM28223u0 = _Collections.m28223u0(list, ",", null, null, 0, null, null, 62, null);
            if (databaseAdapterMo9076a.mo657u0(FilteringLogTableInfo_N92_fabac9d7.f5990c, "DELETE FROM filtering_log WHERE id IN (" + strM28223u0 + ")")) {
                size += list.size();
            } else {
                f49f.warn("Failed to delete batch of " + list.size() + " records");
            }
        }
        f49f.info("Successfully deleted " + size + " old records from filtering_log");
        return size > 0 ? AdaptationResult.a.f37562a : new AdaptationResult.c("Failed to delete any records");
    }

    /* JADX INFO: renamed from: d */
    public final long m17d(FilteringLogEvent_N92_fabac9d7 event) {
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
