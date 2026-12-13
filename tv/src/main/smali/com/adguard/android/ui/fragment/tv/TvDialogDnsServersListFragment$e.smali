.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;
.super Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j;
.source "TvDialogDnsServersListFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j<",
        "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000f\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\u0008\t\u0010\nR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\"\u0004\u0008\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u0011\u001a\u0004\u0008\u000b\u0010\u0012R\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0011\u001a\u0004\u0008\u0014\u0010\u0012\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;",
        "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j;",
        "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;",
        "LL2/b;",
        "server",
        "Ly4/a;",
        "",
        "selected",
        "newCustomDnsServer",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL2/b;Ly4/a;Ly4/a;)V",
        "g",
        "LL2/b;",
        "h",
        "()LL2/b;",
        "setServer",
        "(LL2/b;)V",
        "Ly4/a;",
        "()Ly4/a;",
        "i",
        "getNewCustomDnsServer",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public g:LL2/b;

.field public final h:Ly4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ly4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL2/b;Ly4/a;Ly4/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL2/b;",
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selected"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "newCustomDnsServer"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;->j:Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;

    .line 17
    .line 18
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e$a;

    .line 19
    .line 20
    invoke-direct {v2, p4, p2, p3, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e$a;-><init>(Ly4/a;LL2/b;Ly4/a;Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v4, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e$b;

    .line 24
    .line 25
    invoke-direct {v4, p2}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e$b;-><init>(LL2/b;)V

    .line 26
    .line 27
    .line 28
    new-instance v5, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e$c;

    .line 29
    .line 30
    invoke-direct {v5, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e$c;-><init>(LL2/b;Ly4/a;)V

    .line 31
    .line 32
    .line 33
    const/4 v6, 0x2

    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v3, 0x0

    .line 36
    move-object v1, p0

    .line 37
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j;-><init>(LB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 38
    .line 39
    .line 40
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;->g:LL2/b;

    .line 41
    .line 42
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;->h:Ly4/a;

    .line 43
    .line 44
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;->i:Ly4/a;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final g()Ly4/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;->h:Ly4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h()LL2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;->g:LL2/b;

    .line 2
    .line 3
    return-object v0
.end method
