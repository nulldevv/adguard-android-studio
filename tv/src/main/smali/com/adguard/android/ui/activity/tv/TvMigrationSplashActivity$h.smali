.class public final Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$h;
.super Lkotlin/jvm/internal/r;
.source "TvMigrationSplashActivity.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$h;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;LZ1/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$h;->b(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;LZ1/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;LZ1/b;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "$viewModel"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->l(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;LZ1/b;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$h;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$h;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    invoke-static {v0}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->u(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)LZ1/b;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$h;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    new-instance v2, LE1/g;

    invoke-direct {v2, v1, v0}, LE1/g;-><init>(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;LZ1/b;)V

    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
