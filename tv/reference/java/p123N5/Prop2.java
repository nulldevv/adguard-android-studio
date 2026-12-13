package p123N5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: N5.o, reason: use source file name */
/* JADX INFO: compiled from: Prop.java */
/* JADX INFO: loaded from: classes2.dex */
public class Prop2<T> {

    /* JADX INFO: renamed from: a */
    public final String f3871a;

    public Prop2(@NonNull String str) {
        this.f3871a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static <T> Prop2<T> m4639b(@NonNull String str) {
        return new Prop2<>(str);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public T m4640a(@NonNull RenderProps renderProps) {
        return (T) renderProps.mo4645a(this);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public T m4641c(@NonNull RenderProps renderProps) {
        T tM4640a = m4640a(renderProps);
        if (tM4640a != null) {
            return tM4640a;
        }
        throw new NullPointerException(this.f3871a);
    }

    /* JADX INFO: renamed from: d */
    public void m4642d(@NonNull RenderProps renderProps, @Nullable T t9) {
        renderProps.mo4646b(this, t9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f3871a.equals(((Prop2) obj).f3871a);
    }

    public int hashCode() {
        return this.f3871a.hashCode();
    }

    public String toString() {
        return "Prop{name='" + this.f3871a + CoreConstants.SINGLE_QUOTE_CHAR + CoreConstants.CURLY_RIGHT;
    }
}
