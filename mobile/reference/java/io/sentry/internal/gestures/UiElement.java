package io.sentry.internal.gestures;

import io.sentry.util.Objects;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: io.sentry.internal.gestures.b, reason: use source file name */
/* JADX INFO: compiled from: UiElement.java */
/* JADX INFO: loaded from: classes3.dex */
public final class UiElement {

    /* JADX INFO: renamed from: a */
    public final WeakReference<Object> f35344a;

    /* JADX INFO: renamed from: b */
    public final String f35345b;

    /* JADX INFO: renamed from: c */
    public final String f35346c;

    /* JADX INFO: renamed from: d */
    public final String f35347d;

    /* JADX INFO: renamed from: e */
    public final String f35348e;

    /* JADX INFO: renamed from: io.sentry.internal.gestures.b$a */
    /* JADX INFO: compiled from: UiElement.java */
    public enum a {
        CLICKABLE,
        SCROLLABLE
    }

    public UiElement(Object obj, String str, String str2, String str3, String str4) {
        this.f35344a = new WeakReference<>(obj);
        this.f35345b = str;
        this.f35346c = str2;
        this.f35347d = str3;
        this.f35348e = str4;
    }

    /* JADX INFO: renamed from: a */
    public String m31794a() {
        return this.f35345b;
    }

    /* JADX INFO: renamed from: b */
    public String m31795b() {
        String str = this.f35346c;
        return str != null ? str : (String) Objects.m32754c(this.f35347d, "UiElement.tag can't be null");
    }

    /* JADX INFO: renamed from: c */
    public String m31796c() {
        return this.f35348e;
    }

    /* JADX INFO: renamed from: d */
    public String m31797d() {
        return this.f35346c;
    }

    /* JADX INFO: renamed from: e */
    public String m31798e() {
        return this.f35347d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UiElement.class != obj.getClass()) {
            return false;
        }
        UiElement uiElement = (UiElement) obj;
        return Objects.m32752a(this.f35345b, uiElement.f35345b) && Objects.m32752a(this.f35346c, uiElement.f35346c) && Objects.m32752a(this.f35347d, uiElement.f35347d);
    }

    /* JADX INFO: renamed from: f */
    public Object m31799f() {
        return this.f35344a.get();
    }

    public int hashCode() {
        return Objects.m32753b(this.f35344a, this.f35346c, this.f35347d);
    }
}
