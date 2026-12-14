package lowered.android.support.customtabs;

/** android.support.customtabs.b */
public abstract class b {

    /** extraCommand(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public abstract Object extraCommand(String arg1, Object arg2);

    /** mayLaunchUrl(Landroid/support/customtabs/a;Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/List;)Z */
    public abstract boolean mayLaunchUrl(Object arg1, Object arg2, Object arg3, Object arg4);

    /** newSession(Landroid/support/customtabs/a;)Z */
    public abstract boolean newSession(Object arg1);

    /** newSessionWithExtras(Landroid/support/customtabs/a;Landroid/os/Bundle;)Z */
    public abstract boolean newSessionWithExtras(Object arg1, Object arg2);

    /** postMessage(Landroid/support/customtabs/a;Ljava/lang/String;Landroid/os/Bundle;)I */
    public abstract int postMessage(Object arg1, String arg2, Object arg3);

    /** receiveFile(Landroid/support/customtabs/a;Landroid/net/Uri;ILandroid/os/Bundle;)Z */
    public abstract boolean receiveFile(Object arg1, Object arg2, int arg3, Object arg4);

    /** requestPostMessageChannel(Landroid/support/customtabs/a;Landroid/net/Uri;)Z */
    public abstract boolean requestPostMessageChannel(Object arg1, Object arg2);

    /** requestPostMessageChannelWithExtras(Landroid/support/customtabs/a;Landroid/net/Uri;Landroid/os/Bundle;)Z */
    public abstract boolean requestPostMessageChannelWithExtras(Object arg1, Object arg2, Object arg3);

    /** updateVisuals(Landroid/support/customtabs/a;Landroid/os/Bundle;)Z */
    public abstract boolean updateVisuals(Object arg1, Object arg2);

    /** validateRelationship(Landroid/support/customtabs/a;ILandroid/net/Uri;Landroid/os/Bundle;)Z */
    public abstract boolean validateRelationship(Object arg1, int arg2, Object arg3, Object arg4);

    /** warmup(J)Z */
    public abstract boolean warmup(long arg1);
}
