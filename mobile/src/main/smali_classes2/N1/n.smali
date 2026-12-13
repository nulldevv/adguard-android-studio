.class public final synthetic LN1/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lt7/a;


# direct methods
.method public synthetic constructor <init>(Lt7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN1/n;->e:Lt7/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LN1/n;->e:Lt7/a;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->I(Lt7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
