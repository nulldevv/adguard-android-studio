package p344j4;

import android.text.Editable;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: j4.a, reason: use source file name */
/* JADX INFO: compiled from: Edit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lj4/a;", "", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface Edit {

    /* JADX INFO: renamed from: j4.a$a */
    /* JADX INFO: compiled from: Edit.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m18841a(Edit edit) {
            Editable text = edit.getText();
            return !(text == null || text.length() == 0);
        }
    }

    Editable getText();
}
