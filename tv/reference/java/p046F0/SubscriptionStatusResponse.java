package p046F0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F0.g, reason: use source file name and from toString */
/* JADX INFO: compiled from: SubscriptionStatusResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0003$ \u001cB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m19802d2 = {"LF0/g;", "La3/b;", "LF0/g$c;", NotificationCompat.CATEGORY_STATUS, "Ljava/util/Date;", "nextBillDate", "LF0/g$b;", "duration", "<init>", "(LF0/g$c;Ljava/util/Date;LF0/g$b;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "LF0/g$c;", "c", "()LF0/g$c;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Date;", "b", "()Ljava/util/Date;", "j", "LF0/g$b;", "a", "()LF0/g$b;", "k", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class SubscriptionStatusResponse implements JsonSerializable2 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final c status;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Date nextBillDate;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final b duration;

    /* JADX INFO: renamed from: F0.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SubscriptionStatusResponse.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LF0/g$a;", "La3/a;", "LF0/g;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LF0/g;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<SubscriptionStatusResponse> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubscriptionStatusResponse mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            c cVarM1482a = c.INSTANCE.m1482a(view.mo10221o(NotificationCompat.CATEGORY_STATUS));
            Long lMo10207a = view.mo10207a("next_bill_time_millis");
            return new SubscriptionStatusResponse(cVarM1482a, lMo10207a != null ? new Date(lMo10207a.longValue()) : null, b.INSTANCE.m1481a(view.mo10221o("duration")));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: F0.g$b */
    /* JADX INFO: compiled from: SubscriptionStatusResponse.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m19802d2 = {"LF0/g$b;", "", "", "wire", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getWire", "()Ljava/lang/String;", "Companion", "a", "Monthly", "Yearly", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum b {
        Monthly("MONTHLY"),
        Yearly("YEARLY");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: F0.g$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: SubscriptionStatusResponse.kt */
        @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LF0/g$b$a;", "", "<init>", "()V", "", "value", "LF0/g$b;", "a", "(Ljava/lang/String;)LF0/g$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final b m1481a(String value) {
                if (Intrinsics.m19854a(value, "MONTHLY")) {
                    return b.Monthly;
                }
                if (Intrinsics.m19854a(value, "YEARLY")) {
                    return b.Yearly;
                }
                return null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        b(String str) {
            this.wire = str;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public final String getWire() {
            return this.wire;
        }
    }

    /* JADX INFO: renamed from: F0.g$c */
    /* JADX INFO: compiled from: SubscriptionStatusResponse.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m19802d2 = {"LF0/g$c;", "", "", "wire", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getWire", "()Ljava/lang/String;", "Companion", "a", "Active", "PastDue", "Deleted", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum c {
        Active("ACTIVE"),
        PastDue("PAST_DUE"),
        Deleted("DELETED");

        private final String wire;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: F0.g$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: SubscriptionStatusResponse.kt */
        @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LF0/g$c$a;", "", "<init>", "()V", "", "value", "LF0/g$c;", "a", "(Ljava/lang/String;)LF0/g$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final c m1482a(String value) {
                if (value != null) {
                    int iHashCode = value.hashCode();
                    if (iHashCode != -2026521607) {
                        if (iHashCode != 1925346054) {
                            if (iHashCode == 2000763943 && value.equals("PAST_DUE")) {
                                return c.PastDue;
                            }
                        } else if (value.equals("ACTIVE")) {
                            return c.Active;
                        }
                    } else if (value.equals("DELETED")) {
                        return c.Deleted;
                    }
                }
                return null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        c(String str) {
            this.wire = str;
        }

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        public final String getWire() {
            return this.wire;
        }
    }

    public SubscriptionStatusResponse(c cVar, Date date, b bVar) {
        this.status = cVar;
        this.nextBillDate = date;
        this.duration = bVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Date getNextBillDate() {
        return this.nextBillDate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final c getStatus() {
        return this.status;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionStatusResponse)) {
            return false;
        }
        SubscriptionStatusResponse subscriptionStatusResponse = (SubscriptionStatusResponse) other;
        return this.status == subscriptionStatusResponse.status && Intrinsics.m19854a(this.nextBillDate, subscriptionStatusResponse.nextBillDate) && this.duration == subscriptionStatusResponse.duration;
    }

    public int hashCode() {
        c cVar = this.status;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        Date date = this.nextBillDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        b bVar = this.duration;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        c cVar = this.status;
        view.mo10236b(NotificationCompat.CATEGORY_STATUS, cVar != null ? cVar.getWire() : null);
        Date date = this.nextBillDate;
        view.mo10237c("next_bill_time_millis", date != null ? Long.valueOf(date.getTime()) : null);
        b bVar = this.duration;
        view.mo10236b("duration", bVar != null ? bVar.getWire() : null);
    }

    public String toString() {
        return "SubscriptionStatusResponse(status=" + this.status + ", nextBillDate=" + this.nextBillDate + ", duration=" + this.duration + ")";
    }
}
