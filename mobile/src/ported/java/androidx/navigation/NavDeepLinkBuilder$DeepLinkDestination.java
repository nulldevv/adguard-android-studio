package androidx.navigation;

/** NavDeepLinkBuilder.kt */
final class NavDeepLinkBuilder$DeepLinkDestination {
    private final android.os.Bundle arguments;
    private final int destinationId;

    public NavDeepLinkBuilder$DeepLinkDestination(int value, android.os.Bundle bundle) {
        this.destinationId = value;
        this.arguments = bundle;
    }

    public final android.os.Bundle getArguments() {
        return this.arguments;
    }

    public final int getDestinationId() {
        return this.destinationId;
    }
}
