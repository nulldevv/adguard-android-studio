package p343g5;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g5.b, reason: use source file name */
/* JADX INFO: compiled from: FileManagerWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J)\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"¨\u0006$"}, m34209d2 = {"Lg5/b;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "requestCode", "Lkotlin/Function0;", "", "fileNameGetter", "mimeType", "Le7/E;", "j", "(Landroidx/fragment/app/Fragment;ILt7/a;Ljava/lang/String;)V", "h", "(Landroidx/fragment/app/Fragment;ILjava/lang/String;)V", "Landroid/app/Activity;", "activity", "g", "(Landroid/app/Activity;I)V", "fragmentName", "fileName", "c", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "e", DateTokenConverter.CONVERTER_KEY, "(Landroid/app/Activity;ILjava/lang/String;)V", "Landroid/content/Intent;", "b", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "a", "(Ljava/lang/String;)Landroid/content/Intent;", "LC3/a;", "LC3/a;", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FileManagerWrapper {

    /* JADX INFO: renamed from: a */
    public static final FileManagerWrapper f32338a = new FileManagerWrapper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AsyncLoggerDecorator LOG = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(FileManagerWrapper.class)));

    /* JADX INFO: renamed from: g5.b$a */
    /* JADX INFO: compiled from: FileManagerWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m34209d2 = {"Lg5/b$a;", "", "", "requestCode", "", "manifestValue", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getRequestCode$common_release", "()I", "Ljava/lang/String;", "getManifestValue$common_release", "()Ljava/lang/String;", "Companion", "a", "READ", "WRITE", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        READ(2, "android.permission.READ_EXTERNAL_STORAGE"),
        WRITE(1, "android.permission.WRITE_EXTERNAL_STORAGE");

        private final String manifestValue;
        private final int requestCode;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: g5.b$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: FileManagerWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lg5/b$a$a;", "", "<init>", "()V", "", "requestCode", "Lg5/b$a;", "a", "(I)Lg5/b$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final a m29012a(int requestCode) {
                for (a aVar : a.values()) {
                    if (aVar.getRequestCode() == requestCode) {
                        return aVar;
                    }
                }
                return null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        a(int i10, String str) {
            this.requestCode = i10;
            this.manifestValue = str;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getManifestValue$common_release, reason: from getter */
        public final String getManifestValue() {
            return this.manifestValue;
        }

        /* JADX INFO: renamed from: getRequestCode$common_release, reason: from getter */
        public final int getRequestCode() {
            return this.requestCode;
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m29001f(FileManagerWrapper fileManagerWrapper, Activity activity, int i10, String str, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "*/*";
        }
        fileManagerWrapper.m29007d(activity, i10, str);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m29002i(FileManagerWrapper fileManagerWrapper, Fragment fragment, int i10, String str, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "*/*";
        }
        fileManagerWrapper.m29010h(fragment, i10, str);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m29003k(FileManagerWrapper fileManagerWrapper, Fragment fragment, int i10, InterfaceC10177a interfaceC10177a, String str, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str = "*/*";
        }
        fileManagerWrapper.m29011j(fragment, i10, interfaceC10177a, str);
    }

    /* JADX INFO: renamed from: a */
    public final Intent m29004a(String mimeType) {
        Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType(mimeType);
        Intrinsics3.m34266f(type, "setType(...)");
        return type;
    }

    /* JADX INFO: renamed from: b */
    public final Intent m29005b(String mimeType, String fileName) {
        Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType(mimeType).putExtra("android.intent.extra.TITLE", fileName);
        Intrinsics3.m34266f(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    /* JADX INFO: renamed from: c */
    public final void m29006c(Fragment fragment, String fragmentName, String fileName, int requestCode, String mimeType) {
        try {
            fragment.startActivityForResult(m29005b(mimeType, fileName), requestCode);
        } catch (ActivityNotFoundException e10) {
            LOG.warn("Cannot show a CREATE_DOCUMENT dialog for a fragment " + fragmentName + ", looks like DocumentProvider doesn't exist", e10);
        } catch (IllegalStateException e11) {
            LOG.warn("Cannot show a CREATE_DOCUMENT dialog, looks like fragment " + fragmentName + " not attached to Activity", e11);
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivityForResult' function", th);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29007d(Activity activity, int requestCode, String mimeType) {
        try {
            activity.startActivityForResult(m29004a(mimeType), requestCode);
        } catch (ActivityNotFoundException e10) {
            LOG.warn("Cannot show a OPEN_DOCUMENT dialog for an activity, looks like DocumentProvider does not exist", e10);
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivityForResult' function", th);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29008e(Fragment fragment, int requestCode, String mimeType) {
        try {
            fragment.startActivityForResult(m29004a(mimeType), requestCode);
        } catch (ActivityNotFoundException e10) {
            LOG.warn("Cannot show a OPEN_DOCUMENT dialog for a fragment, looks like DocumentProvider does not exist", e10);
        } catch (IllegalStateException e11) {
            LOG.warn("Cannot show a OPEN_DOCUMENT dialog, looks like fragment is not attached to Activity", e11);
        } catch (Throwable th) {
            LOG.error("Failed to execute the 'startActivityForResult' function", th);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m29009g(Activity activity, int requestCode) {
        Intrinsics3.m34267g(activity, "activity");
        m29001f(this, activity, requestCode, null, 4, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m29010h(Fragment fragment, int requestCode, String mimeType) {
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(mimeType, "mimeType");
        m29008e(fragment, requestCode, mimeType);
    }

    /* JADX INFO: renamed from: j */
    public final void m29011j(Fragment fragment, int requestCode, InterfaceC10177a<String> fileNameGetter, String mimeType) {
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(fileNameGetter, "fileNameGetter");
        Intrinsics3.m34267g(mimeType, "mimeType");
        String canonicalName = fragment.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = fragment.getClass().getSimpleName();
        }
        try {
            String strInvoke = fileNameGetter.invoke();
            Intrinsics3.m34264d(canonicalName);
            m29006c(fragment, canonicalName, strInvoke, requestCode, mimeType);
        } catch (Exception e10) {
            LOG.error("The error occurred while starting the Android File manager for a fragment " + canonicalName, e10);
        }
    }
}
