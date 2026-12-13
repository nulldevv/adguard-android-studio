package io.sentry;

import io.sentry.vendor.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: renamed from: io.sentry.p0, reason: use source file name */
/* JADX INFO: compiled from: JsonObjectWriter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class JsonObjectWriter implements ObjectWriter2 {

    /* JADX INFO: renamed from: a */
    public final JsonWriter f35432a;

    /* JADX INFO: renamed from: b */
    public final JsonObjectSerializer f35433b;

    public JsonObjectWriter(Writer writer, int i10) {
        this.f35432a = new JsonWriter(writer);
        this.f35433b = new JsonObjectSerializer(i10);
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30305f(Number number) throws IOException {
        this.f35432a.m32847S0(number);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30302c(String str) throws IOException {
        this.f35432a.m32848T0(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30303d(boolean z9) throws IOException {
        this.f35432a.m32849U0(z9);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: e */
    public ObjectWriter2 mo30304e(String str) throws IOException {
        this.f35432a.m32842N(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: h */
    public void mo30307h(boolean z9) {
        this.f35432a.m32854h(z9);
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30314o() throws IOException {
        this.f35432a.m32857n();
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30312m() throws IOException {
        this.f35432a.m32858p();
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30311l() {
        this.f35432a.m32838D();
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30310k() {
        this.f35432a.m32841K();
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30313n(String str) {
        this.f35432a.m32845R(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30309j() throws IOException {
        this.f35432a.m32853f0();
        return this;
    }

    /* JADX INFO: renamed from: v */
    public void m31899v(String str) {
        this.f35432a.m32839E0(str);
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30301b(double d10) throws IOException {
        this.f35432a.m32843P0(d10);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30300a(long j10) throws IOException {
        this.f35432a.m32844Q0(j10);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30306g(ILogger iLogger, Object obj) {
        this.f35433b.m31883a(this, iLogger, obj);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo30308i(Boolean bool) throws IOException {
        this.f35432a.m32846R0(bool);
        return this;
    }
}
