package androidx.core.view.contentcapture;

import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewStructureCompat;
import androidx.core.view.autofill.AutofillIdCompat;
import androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api23Impl;
import androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api29Impl;
import androidx.core.view.contentcapture.ContentCaptureSessionCompat$Api34Impl;
import java.util.List;
import java.util.Objects;

public class ContentCaptureSessionCompat {
    private static final String KEY_VIEW_TREE_APPEARED = "TREAT_AS_VIEW_TREE_APPEARED";
    private static final String KEY_VIEW_TREE_APPEARING = "TREAT_AS_VIEW_TREE_APPEARING";
    private final View mView;
    private final Object mWrappedObj;

    private ContentCaptureSessionCompat(ContentCaptureSession mWrappedObj, View mView) {
        this.mWrappedObj = mWrappedObj;
        this.mView = mView;
    }

    public static ContentCaptureSessionCompat toContentCaptureSessionCompat(ContentCaptureSession contentCaptureSession, View view) {
        return new ContentCaptureSessionCompat(contentCaptureSession, view);
    }

    public AutofillId newAutofillId(long number) {
        if (VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSession = a.a(this.mWrappedObj);
            AutofillIdCompat autofillId = ViewCompat.getAutofillId(this.mView);
            Objects.requireNonNull(autofillId);
            return ContentCaptureSessionCompat$Api29Impl.newAutofillId(contentCaptureSession, autofillId.toAutofillId(), number);
        } else {
            return null;
        }
    }

    public ViewStructureCompat newVirtualViewStructure(AutofillId autofillId, long number) {
        return VERSION.SDK_INT >= 29 ? ViewStructureCompat.toViewStructureCompat(ContentCaptureSessionCompat$Api29Impl.newVirtualViewStructure(a.a(this.mWrappedObj), autofillId, number)) : null;
    }

    public void notifyViewTextChanged(AutofillId autofillId, CharSequence charSequence) {
        if (VERSION.SDK_INT >= 29) {
            ContentCaptureSessionCompat$Api29Impl.notifyViewTextChanged(a.a(this.mWrappedObj), autofillId, charSequence);
        }
    }

    public void notifyViewsAppeared(List list) {
        int number = VERSION.SDK_INT;
        if (number >= 34) {
            ContentCaptureSessionCompat$Api34Impl.notifyViewsAppeared(a.a(this.mWrappedObj), list);
        } else if (number >= 29) {
            ViewStructure viewStructure = ContentCaptureSessionCompat$Api29Impl.newViewStructure(a.a(this.mWrappedObj), this.mView);
            ContentCaptureSessionCompat$Api23Impl.getExtras(viewStructure).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(a.a(this.mWrappedObj), viewStructure);

            for (int index = 0; index < list.size(); index++) {
                ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(a.a(this.mWrappedObj), (ViewStructure)list.get(index));
            }

            ViewStructure viewStructure2 = ContentCaptureSessionCompat$Api29Impl.newViewStructure(a.a(this.mWrappedObj), this.mView);
            ContentCaptureSessionCompat$Api23Impl.getExtras(viewStructure2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(a.a(this.mWrappedObj), viewStructure2);
        }
    }

    public void notifyViewsDisappeared(long[] values) {
        int number = VERSION.SDK_INT;
        if (number >= 34) {
            ContentCaptureSession contentCaptureSession = a.a(this.mWrappedObj);
            AutofillIdCompat autofillId = ViewCompat.getAutofillId(this.mView);
            Objects.requireNonNull(autofillId);
            ContentCaptureSessionCompat$Api29Impl.notifyViewsDisappeared(contentCaptureSession, autofillId.toAutofillId(), values);
        } else if (number >= 29) {
            ViewStructure viewStructure = ContentCaptureSessionCompat$Api29Impl.newViewStructure(a.a(this.mWrappedObj), this.mView);
            ContentCaptureSessionCompat$Api23Impl.getExtras(viewStructure).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(a.a(this.mWrappedObj), viewStructure);
            ContentCaptureSession contentCaptureSession2 = a.a(this.mWrappedObj);
            AutofillIdCompat autofillId2 = ViewCompat.getAutofillId(this.mView);
            Objects.requireNonNull(autofillId2);
            ContentCaptureSessionCompat$Api29Impl.notifyViewsDisappeared(contentCaptureSession2, autofillId2.toAutofillId(), values);
            ViewStructure viewStructure2 = ContentCaptureSessionCompat$Api29Impl.newViewStructure(a.a(this.mWrappedObj), this.mView);
            ContentCaptureSessionCompat$Api23Impl.getExtras(viewStructure2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            ContentCaptureSessionCompat$Api29Impl.notifyViewAppeared(a.a(this.mWrappedObj), viewStructure2);
        }
    }

    public ContentCaptureSession toContentCaptureSession() {
        return a.a(this.mWrappedObj);
    }
}
