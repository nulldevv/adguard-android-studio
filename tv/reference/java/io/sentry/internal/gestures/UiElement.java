package io.sentry.internal.gestures;

import io.sentry.util.Objects;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: io.sentry.internal.gestures.b, reason: use source file name */
/* JADX INFO: compiled from: UiElement.java */
/* JADX INFO: loaded from: classes2.dex */
public final class UiElement {

    /* JADX INFO: renamed from: a */
    public final WeakReference<Object> f15492a;

    /* JADX INFO: renamed from: b */
    public final String f15493b;

    /* JADX INFO: renamed from: c */
    public final String f15494c;

    /* JADX INFO: renamed from: d */
    public final String f15495d;

    /* JADX INFO: renamed from: e */
    public final String f15496e;

    /* JADX INFO: renamed from: io.sentry.internal.gestures.b$a */
    /* JADX INFO: compiled from: UiElement.java */
    public enum a {
        CLICKABLE,
        SCROLLABLE
    }

    public UiElement(Object obj, String str, String str2, String str3, String str4) {
        this.f15492a = new WeakReference<>(obj);
        this.f15493b = str;
        this.f15494c = str2;
        this.f15495d = str3;
        this.f15496e = str4;
    }

    /* JADX INFO: renamed from: a */
    public String m17614a() {
        return this.f15493b;
    }

    /* JADX INFO: renamed from: b */
    public String m17615b() {
        String str = this.f15494c;
        return str != null ? str : (String) Objects.m18574c(this.f15495d, "UiElement.tag can't be null");
    }

    /* JADX INFO: renamed from: c */
    public String m17616c() {
        return this.f15496e;
    }

    /* JADX INFO: renamed from: d */
    public String m17617d() {
        return this.f15494c;
    }

    /* JADX INFO: renamed from: e */
    public String m17618e() {
        return this.f15495d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || UiElement.class != obj.getClass()) {
            return false;
        }
        UiElement uiElement = (UiElement) obj;
        return Objects.m18572a(this.f15493b, uiElement.f15493b) && Objects.m18572a(this.f15494c, uiElement.f15494c) && Objects.m18572a(this.f15495d, uiElement.f15495d);
    }

    /* JADX INFO: renamed from: f */
    public Object m17619f() {
        return this.f15492a.get();
    }

    public int hashCode() {
        return Objects.m18573b(this.f15492a, this.f15494c, this.f15495d);
    }
}
