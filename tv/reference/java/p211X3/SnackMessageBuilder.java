package p211X3;

import androidx.annotation.DrawableRes;
import p211X3.SnackMessageBuilder;
import p220Y3.SnackbarWrapper;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X3.h, reason: use source file name */
/* JADX INFO: compiled from: SnackMessageBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000*\u0016\b\u0000\u0010\u0001 \u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004J#\u0010\t\u001a\u00028\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LX3/h;", "B", "LY3/b;", "S", "", "", "iconId", "", "startAnimation", "a", "(IZ)LX3/h;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface SnackMessageBuilder<B extends SnackMessageBuilder<? extends B, S>, S extends SnackbarWrapper> {

    /* JADX INFO: renamed from: X3.h$a */
    /* JADX INFO: compiled from: SnackMessageBuilder.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ SnackMessageBuilder m7543a(SnackMessageBuilder snackMessageBuilder, int i9, boolean z9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: icon");
            }
            if ((i10 & 2) != 0) {
                z9 = false;
            }
            return snackMessageBuilder.mo7541a(i9, z9);
        }
    }

    /* JADX INFO: renamed from: a */
    B mo7541a(@DrawableRes int iconId, boolean startAnimation);
}
