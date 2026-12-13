package io.sentry;

import io.sentry.vendor.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: renamed from: io.sentry.p0, reason: use source file name */
/* JADX INFO: compiled from: JsonObjectWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonObjectWriter implements ObjectWriter2 {

    /* JADX INFO: renamed from: a */
    public final JsonWriter f15580a;

    /* JADX INFO: renamed from: b */
    public final JsonObjectSerializer f15581b;

    public JsonObjectWriter(Writer writer, int i9) {
        this.f15580a = new JsonWriter(writer);
        this.f15581b = new JsonObjectSerializer(i9);
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16125f(Number number) throws IOException {
        this.f15580a.m18666N0(number);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16122c(String str) throws IOException {
        this.f15580a.m18667O0(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16123d(boolean z9) throws IOException {
        this.f15580a.m18668P0(z9);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: e */
    public ObjectWriter2 mo16124e(String str) throws IOException {
        this.f15580a.m18665N(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: h */
    public void mo16127h(boolean z9) {
        this.f15580a.m18675h(z9);
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16134o() throws IOException {
        this.f15580a.m18677m();
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16131l() throws IOException {
        this.f15580a.m18678o();
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16132m() {
        this.f15580a.m18659B();
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16129j() {
        this.f15580a.m18662J();
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16133n(String str) {
        this.f15580a.m18670S(str);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16130k() throws IOException {
        this.f15580a.m18672W();
        return this;
    }

    /* JADX INFO: renamed from: v */
    public void m17719v(String str) {
        this.f15580a.m18658A0(str);
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16121b(double d9) throws IOException {
        this.f15580a.m18661H0(d9);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16120a(long j9) throws IOException {
        this.f15580a.m18663L0(j9);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16126g(ILogger iLogger, Object obj) {
        this.f15581b.m17703a(this, iLogger, obj);
        return this;
    }

    @Override // io.sentry.ObjectWriter2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public JsonObjectWriter mo16128i(Boolean bool) throws IOException {
        this.f15580a.m18664M0(bool);
        return this;
    }
}
