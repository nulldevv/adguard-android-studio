package lowered.android.support.customtabs;

/** android.support.customtabs.a */
public abstract class a {

    /** extraCallback(Ljava/lang/String;Landroid/os/Bundle;)V */
    public abstract void extraCallback(String arg1, Object arg2);

    /** extraCallbackWithResult(Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle; */
    public abstract Object extraCallbackWithResult(String arg1, Object arg2);

    /** onMessageChannelReady(Landroid/os/Bundle;)V */
    public abstract void onMessageChannelReady(Object arg1);

    /** onNavigationEvent(ILandroid/os/Bundle;)V */
    public abstract void onNavigationEvent(int arg1, Object arg2);

    /** onPostMessage(Ljava/lang/String;Landroid/os/Bundle;)V */
    public abstract void onPostMessage(String arg1, Object arg2);

    /** onRelationshipValidationResult(ILandroid/net/Uri;ZLandroid/os/Bundle;)V */
    public abstract void onRelationshipValidationResult(int arg1, Object arg2, boolean arg3, Object arg4);
}
