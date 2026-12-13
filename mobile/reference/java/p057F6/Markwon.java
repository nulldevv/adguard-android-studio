package p057F6;

import android.content.Context;
import android.text.Spanned;
import androidx.annotation.NonNull;
import p067G6.CorePlugin;
import p325e9.Node2;

/* JADX INFO: renamed from: F6.e, reason: use source file name */
/* JADX INFO: compiled from: Markwon.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Markwon {

    /* JADX INFO: renamed from: F6.e$a */
    /* JADX INFO: compiled from: Markwon.java */
    public interface a {
        @NonNull
        /* JADX INFO: renamed from: a */
        a mo3214a(@NonNull MarkwonPlugin markwonPlugin);

        @NonNull
        Markwon build();
    }

    /* JADX INFO: renamed from: F6.e$b */
    /* JADX INFO: compiled from: Markwon.java */
    public interface b {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m3211a(@NonNull Context context) {
        return new MarkwonBuilderImpl(context).mo3214a(CorePlugin.m3816p());
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public abstract Node2 mo3212b(@NonNull String str);

    @NonNull
    /* JADX INFO: renamed from: c */
    public abstract Spanned mo3213c(@NonNull Node2 node2);
}
