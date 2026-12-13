.class public final Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$g;
.super Lkotlin/jvm/internal/r;
.source "TvMigrationSplashActivity.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->A(LZ1/a;)V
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
.field public final synthetic e:LZ1/a;

.field public final synthetic i:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;


# direct methods
.method public constructor <init>(LZ1/a;Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$g;->e:LZ1/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$g;->i:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$g;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    invoke-static {}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->p()LF2/a;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$g;->e:LZ1/a;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "App is initialized, the step after the migration: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LF2/a;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$g;->i:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    invoke-static {v0}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->r(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)LD1/b;

    move-result-object v1

    iget-object v2, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$g;->i:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    iget-object v3, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$g;->e:LZ1/a;

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, LD1/b;->g(LD1/b;Landroid/app/Activity;LZ1/a;Landroid/os/Bundle;ILjava/lang/Object;)V

    return-void
.end method
