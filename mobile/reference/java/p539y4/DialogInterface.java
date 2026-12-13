package p539y4;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p035D4.DialogProgressAnimation;
import p343g5.FileManagerWrapper;
import p539y4.DialogInterface;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: y4.d, reason: use source file name */
/* JADX INFO: compiled from: DialogInterface.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u0006\u0006\u0007\b\t\n\u000bJ\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\f"}, m34209d2 = {"Ly4/d;", "T", "", "Le7/E;", "dismiss", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DialogInterface<T extends DialogInterface<T>> {

    /* JADX INFO: renamed from: y4.d$a */
    /* JADX INFO: compiled from: DialogInterface.kt */
    @FunctionalInterface
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u00020\u0003J9\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0001H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Ly4/d$a;", "Ly4/d;", "T", "", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "dialog", "Le7/E;", "a", "(IILandroid/content/Intent;Landroid/content/Context;Ly4/d;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a<T extends DialogInterface<T>> {
        /* JADX INFO: renamed from: a */
        void mo12847a(int requestCode, int resultCode, Intent data, Context context, T dialog);
    }

    /* JADX INFO: renamed from: y4.d$b */
    /* JADX INFO: compiled from: DialogInterface.kt */
    @FunctionalInterface
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u00020\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Ly4/d$b;", "Ly4/d;", "T", "", "dialog", "LD4/j;", "progress", "Le7/E;", "a", "(Ly4/d;LD4/j;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b<T extends DialogInterface<T>> {
        /* JADX INFO: renamed from: a */
        void mo699a(T dialog, DialogProgressAnimation progress);
    }

    /* JADX INFO: renamed from: y4.d$c */
    /* JADX INFO: compiled from: DialogInterface.kt */
    @FunctionalInterface
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u00020\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0001H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Ly4/d$c;", "Ly4/d;", "T", "", "dialog", "Le7/E;", "a", "(Ly4/d;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c<T extends DialogInterface<T>> {
        /* JADX INFO: renamed from: a */
        void mo698a(T dialog);
    }

    /* JADX INFO: renamed from: y4.d$d */
    /* JADX INFO: compiled from: DialogInterface.kt */
    @FunctionalInterface
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bç\u0080\u0001\u0018\u0000*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u00020\u0003¨\u0006\u0004"}, m34209d2 = {"Ly4/d$d;", "Ly4/d;", "T", "", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface d<T extends DialogInterface<T>> {
    }

    /* JADX INFO: renamed from: y4.d$e */
    /* JADX INFO: compiled from: DialogInterface.kt */
    @FunctionalInterface
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u00020\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Ly4/d$e;", "Ly4/d;", "T", "", "dialog", "Lg5/b$a;", "permission", "Ly4/o;", "requestResult", "Le7/E;", "a", "(Ly4/d;Lg5/b$a;Ly4/o;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface e<T extends DialogInterface<T>> {
        /* JADX INFO: renamed from: a */
        void mo12848a(T dialog, FileManagerWrapper.a permission, RequestResult3 requestResult);
    }

    /* JADX INFO: renamed from: y4.d$f */
    /* JADX INFO: compiled from: DialogInterface.kt */
    @FunctionalInterface
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00012\u00020\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0001H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Ly4/d$f;", "Ly4/d;", "T", "", "dialog", "Le7/E;", "a", "(Ly4/d;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface f<T extends DialogInterface<T>> {
        /* JADX INFO: renamed from: a */
        void mo700a(T dialog);
    }

    void dismiss();
}
