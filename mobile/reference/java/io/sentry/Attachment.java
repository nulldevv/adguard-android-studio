package io.sentry;

import io.sentry.protocol.ViewHierarchy;

/* JADX INFO: renamed from: io.sentry.b, reason: use source file name */
/* JADX INFO: compiled from: Attachment.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Attachment {

    /* JADX INFO: renamed from: a */
    public byte[] f35162a;

    /* JADX INFO: renamed from: b */
    public final JsonSerializable3 f35163b;

    /* JADX INFO: renamed from: c */
    public String f35164c;

    /* JADX INFO: renamed from: d */
    public final String f35165d;

    /* JADX INFO: renamed from: e */
    public final String f35166e;

    /* JADX INFO: renamed from: f */
    public final boolean f35167f;

    /* JADX INFO: renamed from: g */
    public String f35168g;

    public Attachment(byte[] bArr, String str, String str2, boolean z9) {
        this(bArr, str, str2, "event.attachment", z9);
    }

    /* JADX INFO: renamed from: a */
    public static Attachment m31528a(byte[] bArr) {
        return new Attachment(bArr, "screenshot.png", "image/png", false);
    }

    /* JADX INFO: renamed from: b */
    public static Attachment m31529b(byte[] bArr) {
        return new Attachment(bArr, "thread-dump.txt", "text/plain", false);
    }

    /* JADX INFO: renamed from: c */
    public static Attachment m31530c(ViewHierarchy viewHierarchy) {
        return new Attachment((JsonSerializable3) viewHierarchy, "view-hierarchy.json", "application/json", "event.view_hierarchy", false);
    }

    /* JADX INFO: renamed from: d */
    public String m31531d() {
        return this.f35168g;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m31532e() {
        return this.f35162a;
    }

    /* JADX INFO: renamed from: f */
    public String m31533f() {
        return this.f35166e;
    }

    /* JADX INFO: renamed from: g */
    public String m31534g() {
        return this.f35165d;
    }

    /* JADX INFO: renamed from: h */
    public String m31535h() {
        return this.f35164c;
    }

    /* JADX INFO: renamed from: i */
    public JsonSerializable3 m31536i() {
        return this.f35163b;
    }

    /* JADX INFO: renamed from: j */
    public boolean m31537j() {
        return this.f35167f;
    }

    public Attachment(byte[] bArr, String str, String str2, String str3, boolean z9) {
        this.f35162a = bArr;
        this.f35163b = null;
        this.f35165d = str;
        this.f35166e = str2;
        this.f35168g = str3;
        this.f35167f = z9;
    }

    public Attachment(JsonSerializable3 jsonSerializable3, String str, String str2, String str3, boolean z9) {
        this.f35162a = null;
        this.f35163b = jsonSerializable3;
        this.f35165d = str;
        this.f35166e = str2;
        this.f35168g = str3;
        this.f35167f = z9;
    }
}
