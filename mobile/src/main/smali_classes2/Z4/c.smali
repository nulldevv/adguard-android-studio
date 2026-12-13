.class public final synthetic LZ4/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/navigation/NavController$OnDestinationChangedListener;


# instance fields
.field public final synthetic a:LZ4/d;


# direct methods
.method public synthetic constructor <init>(LZ4/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ4/c;->a:LZ4/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDestinationChanged(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ4/c;->a:LZ4/d;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, LZ4/d;->T(LZ4/d;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
