package p057F6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: F6.o, reason: use source file name */
/* JADX INFO: compiled from: Prop.java */
/* JADX INFO: loaded from: classes3.dex */
public class Prop2<T> {

    /* JADX INFO: renamed from: a */
    public final String f2131a;

    public Prop2(@NonNull String str) {
        this.f2131a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static <T> Prop2<T> m3268b(@NonNull String str) {
        return new Prop2<>(str);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public T m3269a(@NonNull RenderProps renderProps) {
        return (T) renderProps.mo3274a(this);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public T m3270c(@NonNull RenderProps renderProps) {
        T tM3269a = m3269a(renderProps);
        if (tM3269a != null) {
            return tM3269a;
        }
        throw new NullPointerException(this.f2131a);
    }

    /* JADX INFO: renamed from: d */
    public void m3271d(@NonNull RenderProps renderProps, @Nullable T t10) {
        renderProps.mo3275b(this, t10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f2131a.equals(((Prop2) obj).f2131a);
    }

    public int hashCode() {
        return this.f2131a.hashCode();
    }

    public String toString() {
        return "Prop{name='" + this.f2131a + CoreConstants.SINGLE_QUOTE_CHAR + CoreConstants.CURLY_RIGHT;
    }
}
