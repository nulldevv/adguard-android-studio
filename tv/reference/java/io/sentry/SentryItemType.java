package io.sentry;

import androidx.core.app.NotificationCompat;
import io.sentry.clientreport.ClientReport;
import io.sentry.protocol.SentryTransaction;
import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.g2, reason: use source file name */
/* JADX INFO: compiled from: SentryItemType.java */
/* JADX INFO: loaded from: classes2.dex */
public enum SentryItemType implements JsonSerializable3 {
    Session("session"),
    Event(NotificationCompat.CATEGORY_EVENT),
    UserFeedback("user_report"),
    Attachment("attachment"),
    Transaction("transaction"),
    Profile("profile"),
    ClientReport("client_report"),
    ReplayEvent("replay_event"),
    ReplayRecording("replay_recording"),
    ReplayVideo("replay_video"),
    CheckIn("check_in"),
    Statsd("statsd"),
    Feedback("feedback"),
    Unknown("__unknown__");

    private final String itemType;

    /* JADX INFO: renamed from: io.sentry.g2$a */
    /* JADX INFO: compiled from: SentryItemType.java */
    public static final class a implements JsonDeserializer2<SentryItemType> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryItemType mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            return SentryItemType.valueOfLabel(objectReader2.mo16113q().toLowerCase(Locale.ROOT));
        }
    }

    SentryItemType(String str) {
        this.itemType = str;
    }

    public static SentryItemType resolve(Object obj) {
        if (obj instanceof SentryEvent) {
            return Event;
        }
        if (obj instanceof SentryTransaction) {
            return Transaction;
        }
        if (obj instanceof Session) {
            return Session;
        }
        return obj instanceof ClientReport ? ClientReport : Attachment;
    }

    public static SentryItemType valueOfLabel(String str) {
        for (SentryItemType sentryItemType : values()) {
            if (sentryItemType.itemType.equals(str)) {
                return sentryItemType;
            }
        }
        return Unknown;
    }

    public String getItemType() {
        return this.itemType;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16122c(this.itemType);
    }
}
