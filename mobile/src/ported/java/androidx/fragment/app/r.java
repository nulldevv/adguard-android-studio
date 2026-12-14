package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class r implements androidx.core.util.Consumer {
    public final androidx.fragment.app.FragmentManager e;

    public r(androidx.fragment.app.FragmentManager fragmentManager) {
        this.e = fragmentManager;
    }

    public final void accept(Object object) {
        androidx.fragment.app.FragmentManager fragmentManager = this.e;
        androidx.core.app.PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (androidx.core.app.PictureInPictureModeChangedInfo) object;
        androidx.fragment.app.FragmentManager.c(fragmentManager, pictureInPictureModeChangedInfo);
    }
}
