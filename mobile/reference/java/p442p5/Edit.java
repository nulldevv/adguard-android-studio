package p442p5;

import android.text.Editable;
import android.text.TextWatcher;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: p5.c, reason: use source file name */
/* JADX INFO: compiled from: Edit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lp5/c;", "", "Landroid/text/TextWatcher;", "listener", "Le7/E;", "k", "(Landroid/text/TextWatcher;)V", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Edit {

    /* JADX INFO: renamed from: p5.c$a */
    /* JADX INFO: compiled from: Edit.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m37251a(Edit edit) {
            Editable text = edit.getText();
            return !(text == null || text.length() == 0);
        }
    }

    Editable getText();

    /* JADX INFO: renamed from: k */
    void mo23417k(TextWatcher listener);
}
