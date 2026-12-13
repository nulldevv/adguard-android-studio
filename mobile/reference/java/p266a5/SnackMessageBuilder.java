package p266a5;

import androidx.annotation.DrawableRes;
import p266a5.SnackMessageBuilder;
import p281b5.SnackbarWrapper;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: a5.j, reason: use source file name */
/* JADX INFO: compiled from: SnackMessageBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u0000*\u0016\b\u0000\u0010\u0001 \u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004J)\u0010\n\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00028\u00002\b\b\u0001\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"La5/j;", "B", "Lb5/c;", "S", "", "", "addCloseIcon", "Lkotlin/Function0;", "Le7/E;", "onClose", "b", "(ZLt7/a;)La5/j;", "", "iconId", "startAnimation", "a", "(IZ)La5/j;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SnackMessageBuilder<B extends SnackMessageBuilder<? extends B, S>, S extends SnackbarWrapper> {

    /* JADX INFO: renamed from: a5.j$a */
    /* JADX INFO: compiled from: SnackMessageBuilder.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ SnackMessageBuilder m14392a(SnackMessageBuilder snackMessageBuilder, boolean z9, InterfaceC10177a interfaceC10177a, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCloseIcon");
            }
            if ((i10 & 2) != 0) {
                interfaceC10177a = null;
            }
            return snackMessageBuilder.mo14386b(z9, interfaceC10177a);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ SnackMessageBuilder m14393b(SnackMessageBuilder snackMessageBuilder, int i10, boolean z9, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: icon");
            }
            if ((i11 & 2) != 0) {
                z9 = false;
            }
            return snackMessageBuilder.mo14385a(i10, z9);
        }
    }

    /* JADX INFO: renamed from: a */
    B mo14385a(@DrawableRes int iconId, boolean startAnimation);

    /* JADX INFO: renamed from: b */
    B mo14386b(boolean addCloseIcon, InterfaceC10177a<Unit> onClose);
}
