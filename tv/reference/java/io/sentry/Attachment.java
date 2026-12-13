package io.sentry;

import io.sentry.protocol.ViewHierarchy;

/* JADX INFO: renamed from: io.sentry.b, reason: use source file name */
/* JADX INFO: compiled from: Attachment.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Attachment {

    /* JADX INFO: renamed from: a */
    public byte[] f15310a;

    /* JADX INFO: renamed from: b */
    public final JsonSerializable3 f15311b;

    /* JADX INFO: renamed from: c */
    public String f15312c;

    /* JADX INFO: renamed from: d */
    public final String f15313d;

    /* JADX INFO: renamed from: e */
    public final String f15314e;

    /* JADX INFO: renamed from: f */
    public final boolean f15315f;

    /* JADX INFO: renamed from: g */
    public String f15316g;

    public Attachment(byte[] bArr, String str, String str2, boolean z9) {
        this(bArr, str, str2, "event.attachment", z9);
    }

    /* JADX INFO: renamed from: a */
    public static Attachment m17348a(byte[] bArr) {
        return new Attachment(bArr, "screenshot.png", "image/png", false);
    }

    /* JADX INFO: renamed from: b */
    public static Attachment m17349b(byte[] bArr) {
        return new Attachment(bArr, "thread-dump.txt", "text/plain", false);
    }

    /* JADX INFO: renamed from: c */
    public static Attachment m17350c(ViewHierarchy viewHierarchy) {
        return new Attachment((JsonSerializable3) viewHierarchy, "view-hierarchy.json", "application/json", "event.view_hierarchy", false);
    }

    /* JADX INFO: renamed from: d */
    public String m17351d() {
        return this.f15316g;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m17352e() {
        return this.f15310a;
    }

    /* JADX INFO: renamed from: f */
    public String m17353f() {
        return this.f15314e;
    }

    /* JADX INFO: renamed from: g */
    public String m17354g() {
        return this.f15313d;
    }

    /* JADX INFO: renamed from: h */
    public String m17355h() {
        return this.f15312c;
    }

    /* JADX INFO: renamed from: i */
    public JsonSerializable3 m17356i() {
        return this.f15311b;
    }

    /* JADX INFO: renamed from: j */
    public boolean m17357j() {
        return this.f15315f;
    }

    public Attachment(byte[] bArr, String str, String str2, String str3, boolean z9) {
        this.f15310a = bArr;
        this.f15311b = null;
        this.f15313d = str;
        this.f15314e = str2;
        this.f15316g = str3;
        this.f15315f = z9;
    }

    public Attachment(JsonSerializable3 jsonSerializable3, String str, String str2, String str3, boolean z9) {
        this.f15310a = null;
        this.f15311b = jsonSerializable3;
        this.f15313d = str;
        this.f15314e = str2;
        this.f15316g = str3;
        this.f15315f = z9;
    }
}
