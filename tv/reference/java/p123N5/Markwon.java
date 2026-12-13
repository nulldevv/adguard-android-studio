package p123N5;

import android.content.Context;
import android.text.Spanned;
import androidx.annotation.NonNull;
import p132O5.CorePlugin;
import p378m8.Node2;

/* JADX INFO: renamed from: N5.e, reason: use source file name */
/* JADX INFO: compiled from: Markwon.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Markwon {

    /* JADX INFO: renamed from: N5.e$a */
    /* JADX INFO: compiled from: Markwon.java */
    public interface a {
        @NonNull
        /* JADX INFO: renamed from: a */
        a mo4585a(@NonNull MarkwonPlugin markwonPlugin);

        @NonNull
        Markwon build();
    }

    /* JADX INFO: renamed from: N5.e$b */
    /* JADX INFO: compiled from: Markwon.java */
    public interface b {
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m4582a(@NonNull Context context) {
        return new MarkwonBuilderImpl(context).mo4585a(CorePlugin.m4758p());
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public abstract Node2 mo4583b(@NonNull String str);

    @NonNull
    /* JADX INFO: renamed from: c */
    public abstract Spanned mo4584c(@NonNull Node2 node2);
}
