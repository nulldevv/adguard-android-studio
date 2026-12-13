package p387k5;

import androidx.annotation.ColorInt;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: k5.h, reason: use source file name and from toString */
/* JADX INFO: compiled from: SwitchColorScheme.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m34209d2 = {"Lk5/h;", "", "", "enabled", "disabled", "pause", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class SwitchColorScheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int disabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int pause;

    public SwitchColorScheme(@ColorInt int i10, @ColorInt int i11, @ColorInt int i12) {
        this.enabled = i10;
        this.disabled = i11;
        this.pause = i12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDisabled() {
        return this.disabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getPause() {
        return this.pause;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SwitchColorScheme)) {
            return false;
        }
        SwitchColorScheme switchColorScheme = (SwitchColorScheme) other;
        return this.enabled == switchColorScheme.enabled && this.disabled == switchColorScheme.disabled && this.pause == switchColorScheme.pause;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.enabled) * 31) + Integer.hashCode(this.disabled)) * 31) + Integer.hashCode(this.pause);
    }

    public String toString() {
        return "SwitchColorScheme(enabled=" + this.enabled + ", disabled=" + this.disabled + ", pause=" + this.pause + ")";
    }
}
