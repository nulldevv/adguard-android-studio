package p557N4;

import com.google.android.material.snackbar.Snackbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.X, reason: use source file name */
/* JADX INFO: compiled from: SnackBehaviorManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR0\u0010\u000e\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\nj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b`\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, m34209d2 = {"LN4/X;", "", "<init>", "()V", "Le7/E;", "a", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "b", "(Lcom/google/android/material/snackbar/Snackbar;)V", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "snackRefs", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SnackBehaviorManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ArrayList<WeakReference<Snackbar>> snackRefs = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m8683a() {
        Iterator<T> it = this.snackRefs.iterator();
        while (it.hasNext()) {
            try {
                Snackbar snackbar = (Snackbar) ((WeakReference) it.next()).get();
                if (snackbar != null) {
                    snackbar.dismiss();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8684b(Snackbar snackbar) {
        Intrinsics3.m34267g(snackbar, "snackbar");
        this.snackRefs.add(new WeakReference<>(snackbar));
    }
}
