package io.sentry;

import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.util.Objects;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.sentry.B1, reason: use source file name */
/* JADX INFO: compiled from: SentryEnvelope.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryEnvelope {

    /* JADX INFO: renamed from: a */
    public final SentryEnvelopeHeader f14069a;

    /* JADX INFO: renamed from: b */
    public final Iterable<SentryEnvelopeItem> f14070b;

    public SentryEnvelope(SentryEnvelopeHeader sentryEnvelopeHeader, Iterable<SentryEnvelopeItem> iterable) {
        this.f14069a = (SentryEnvelopeHeader) Objects.m18574c(sentryEnvelopeHeader, "SentryEnvelopeHeader is required.");
        this.f14070b = (Iterable) Objects.m18574c(iterable, "SentryEnvelope items are required.");
    }

    /* JADX INFO: renamed from: a */
    public static SentryEnvelope m15864a(ISerializer iSerializer, Session session, SdkVersion sdkVersion) {
        Objects.m18574c(iSerializer, "Serializer is required.");
        Objects.m18574c(session, "session is required.");
        return new SentryEnvelope(null, sdkVersion, SentryEnvelopeItem.m16326C(iSerializer, session));
    }

    /* JADX INFO: renamed from: b */
    public SentryEnvelopeHeader m15865b() {
        return this.f14069a;
    }

    /* JADX INFO: renamed from: c */
    public Iterable<SentryEnvelopeItem> m15866c() {
        return this.f14070b;
    }

    public SentryEnvelope(SentryId sentryId, SdkVersion sdkVersion, SentryEnvelopeItem sentryEnvelopeItem) {
        Objects.m18574c(sentryEnvelopeItem, "SentryEnvelopeItem is required.");
        this.f14069a = new SentryEnvelopeHeader(sentryId, sdkVersion);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(sentryEnvelopeItem);
        this.f14070b = arrayList;
    }
}
