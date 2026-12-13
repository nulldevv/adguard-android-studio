package io.sentry;

import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.util.Objects;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.sentry.B1, reason: use source file name */
/* JADX INFO: compiled from: SentryEnvelope.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryEnvelope {

    /* JADX INFO: renamed from: a */
    public final SentryEnvelopeHeader f33921a;

    /* JADX INFO: renamed from: b */
    public final Iterable<SentryEnvelopeItem> f33922b;

    public SentryEnvelope(SentryEnvelopeHeader sentryEnvelopeHeader, Iterable<SentryEnvelopeItem> iterable) {
        this.f33921a = (SentryEnvelopeHeader) Objects.m32754c(sentryEnvelopeHeader, "SentryEnvelopeHeader is required.");
        this.f33922b = (Iterable) Objects.m32754c(iterable, "SentryEnvelope items are required.");
    }

    /* JADX INFO: renamed from: a */
    public static SentryEnvelope m30044a(ISerializer iSerializer, Session session, SdkVersion sdkVersion) {
        Objects.m32754c(iSerializer, "Serializer is required.");
        Objects.m32754c(session, "session is required.");
        return new SentryEnvelope(null, sdkVersion, SentryEnvelopeItem.m30506C(iSerializer, session));
    }

    /* JADX INFO: renamed from: b */
    public SentryEnvelopeHeader m30045b() {
        return this.f33921a;
    }

    /* JADX INFO: renamed from: c */
    public Iterable<SentryEnvelopeItem> m30046c() {
        return this.f33922b;
    }

    public SentryEnvelope(SentryId sentryId, SdkVersion sdkVersion, SentryEnvelopeItem sentryEnvelopeItem) {
        Objects.m32754c(sentryEnvelopeItem, "SentryEnvelopeItem is required.");
        this.f33921a = new SentryEnvelopeHeader(sentryId, sdkVersion);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(sentryEnvelopeItem);
        this.f33922b = arrayList;
    }
}
