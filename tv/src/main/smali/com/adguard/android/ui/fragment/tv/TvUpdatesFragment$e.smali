.class public final Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$e;
.super Lkotlin/jvm/internal/r;
.source "TvUpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Li/a;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Li/a;",
        "it",
        "Lm6/E;",
        "a",
        "(Li/a;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Li/a;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Li/a$a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)LF4/a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_2

    .line 17
    .line 18
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateDownloaded:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, LF4/a;->a(Lx2/c;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    instance-of v0, p1, Li/a$c;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)LF4/a;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->Downloading:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, LF4/a;->a(Lx2/c;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    instance-of p1, p1, Li/a$b;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)LF4/a;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;->AppUpdateDownloadError:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$b;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, LF4/a;->a(Lx2/c;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$e;->a(Li/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
