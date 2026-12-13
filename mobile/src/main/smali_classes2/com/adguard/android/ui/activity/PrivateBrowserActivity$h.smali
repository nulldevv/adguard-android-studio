.class public final Lcom/adguard/android/ui/activity/PrivateBrowserActivity$h;
.super Lkotlin/jvm/internal/r;
.source "PrivateBrowserActivity.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->l0(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

.field public final synthetic i:J


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$h;->e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

    .line 2
    .line 3
    iput-wide p2, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$h;->i:J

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    invoke-static {}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->M()LC3/a;

    move-result-object v0

    const-string v1, "Splash: cookies cleared callback invoked"

    invoke-virtual {v0, v1}, LC3/a;->debug(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$h;->e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

    invoke-virtual {v0}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->d0()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    move-result-object v0

    iget-wide v1, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$h;->i:J

    invoke-virtual {v0, v1, v2}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->a0(J)V

    return-void
.end method
