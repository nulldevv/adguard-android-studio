package androidx.core.app;

/** RemoteActionCompat.java */
public final class RemoteActionCompat implements androidx.versionedparcelable.VersionedParcelable {
    public android.app.PendingIntent mActionIntent;
    public CharSequence mContentDescription;
    public boolean mEnabled;
    public androidx.core.graphics.drawable.IconCompat mIcon;
    public boolean mShouldShowIcon;
    public CharSequence mTitle;

    public RemoteActionCompat() {}

    public RemoteActionCompat(androidx.core.app.RemoteActionCompat remoteActionCompat) {
        androidx.core.util.Preconditions.checkNotNull((Object) remoteActionCompat);
        androidx.core.graphics.drawable.IconCompat iconCompat = remoteActionCompat.mIcon;
        this.mIcon = iconCompat;
        CharSequence charSequence = remoteActionCompat.mTitle;
        this.mTitle = charSequence;
        CharSequence charSequence2 = remoteActionCompat.mContentDescription;
        this.mContentDescription = charSequence2;
        android.app.PendingIntent pendingIntent = remoteActionCompat.mActionIntent;
        this.mActionIntent = pendingIntent;
        boolean flag = remoteActionCompat.mEnabled;
        this.mEnabled = flag;
        boolean flag2 = remoteActionCompat.mShouldShowIcon;
        this.mShouldShowIcon = flag2;
    }

    public RemoteActionCompat(androidx.core.graphics.drawable.IconCompat iconCompat, CharSequence charSequence, CharSequence charSequence2, android.app.PendingIntent pendingIntent) {
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) iconCompat);
        androidx.core.graphics.drawable.IconCompat iconCompat2 = (androidx.core.graphics.drawable.IconCompat) object;
        this.mIcon = iconCompat2;
        Object object2 = androidx.core.util.Preconditions.checkNotNull((Object) charSequence);
        CharSequence charSequence3 = (CharSequence) object2;
        this.mTitle = charSequence3;
        Object object3 = androidx.core.util.Preconditions.checkNotNull((Object) charSequence2);
        CharSequence charSequence4 = (CharSequence) object3;
        this.mContentDescription = charSequence4;
        Object object4 = androidx.core.util.Preconditions.checkNotNull((Object) pendingIntent);
        android.app.PendingIntent pendingIntent2 = (android.app.PendingIntent) object4;
        this.mActionIntent = pendingIntent2;
        this.mEnabled = true;
        this.mShouldShowIcon = true;
    }

    public static androidx.core.app.RemoteActionCompat createFromRemoteAction(android.app.RemoteAction remoteAction) {
        androidx.core.util.Preconditions.checkNotNull((Object) remoteAction);
        android.graphics.drawable.Icon icon = androidx.core.app.RemoteActionCompat$Api26Impl.getIcon(remoteAction);
        androidx.core.graphics.drawable.IconCompat iconCompat = androidx.core.graphics.drawable.IconCompat.createFromIcon(icon);
        CharSequence charSequence = androidx.core.app.RemoteActionCompat$Api26Impl.getTitle(remoteAction);
        CharSequence charSequence2 = androidx.core.app.RemoteActionCompat$Api26Impl.getContentDescription(remoteAction);
        android.app.PendingIntent pendingIntent = androidx.core.app.RemoteActionCompat$Api26Impl.getActionIntent(remoteAction);
        androidx.core.app.RemoteActionCompat remoteActionCompat = new androidx.core.app.RemoteActionCompat(iconCompat, charSequence, charSequence2, pendingIntent);
        boolean flag = androidx.core.app.RemoteActionCompat$Api26Impl.isEnabled(remoteAction);
        remoteActionCompat.setEnabled(flag);
        boolean flag2 = androidx.core.app.RemoteActionCompat$Api28Impl.shouldShowIcon(remoteAction);
        remoteActionCompat.setShouldShowIcon(flag2);
        return remoteActionCompat;
    }

    public android.app.PendingIntent getActionIntent() {
        return this.mActionIntent;
    }

    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    public androidx.core.graphics.drawable.IconCompat getIcon() {
        return this.mIcon;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public void setEnabled(boolean flag) {
        this.mEnabled = flag;
    }

    public void setShouldShowIcon(boolean flag) {
        this.mShouldShowIcon = flag;
    }

    public boolean shouldShowIcon() {
        return this.mShouldShowIcon;
    }

    public android.app.RemoteAction toRemoteAction() {
        androidx.core.graphics.drawable.IconCompat iconCompat = this.mIcon;
        android.graphics.drawable.Icon icon = iconCompat.toIcon();
        CharSequence charSequence = this.mTitle;
        CharSequence charSequence2 = this.mContentDescription;
        android.app.PendingIntent pendingIntent = this.mActionIntent;
        android.app.RemoteAction remoteAction = androidx.core.app.RemoteActionCompat$Api26Impl.createRemoteAction(icon, charSequence, charSequence2, pendingIntent);
        boolean flag = this.isEnabled();
        androidx.core.app.RemoteActionCompat$Api26Impl.setEnabled(remoteAction, flag);
        boolean flag2 = this.shouldShowIcon();
        androidx.core.app.RemoteActionCompat$Api28Impl.setShouldShowIcon(remoteAction, flag2);
        return remoteAction;
    }
}
