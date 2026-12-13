.class public final Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;
.super LN1/a;
.source "TvAppsManagementFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN1/a<",
        "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u001a\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;",
        "LN1/a;",
        "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;",
        "Lb2/e$b;",
        "appGroup",
        "Ly4/a;",
        "",
        "enabled",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$b;Ly4/a;)V",
        "g",
        "Lb2/e$b;",
        "h",
        "Ly4/a;",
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
.field public final g:Lb2/e$b;

.field public final h:Ly4/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$b;Ly4/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb2/e$b;",
            "Ly4/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "appGroup"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "enabled"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;

    .line 12
    .line 13
    sget v2, Le/f;->m0:I

    .line 14
    .line 15
    new-instance v3, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;

    .line 16
    .line 17
    invoke-direct {v3, p2, p3, p1}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$a;-><init>(Lb2/e$b;Ly4/a;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)V

    .line 18
    .line 19
    .line 20
    new-instance v5, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$b;

    .line 21
    .line 22
    invoke-direct {v5, p2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$b;-><init>(Lb2/e$b;)V

    .line 23
    .line 24
    .line 25
    new-instance v6, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$c;

    .line 26
    .line 27
    invoke-direct {v6, p3, p2}, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b$c;-><init>(Ly4/a;Lb2/e$b;)V

    .line 28
    .line 29
    .line 30
    const/4 v7, 0x4

    .line 31
    const/4 v8, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    move-object v1, p0

    .line 34
    invoke-direct/range {v1 .. v8}, LN1/a;-><init>(ILB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;->g:Lb2/e$b;

    .line 38
    .line 39
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;->h:Ly4/a;

    .line 40
    .line 41
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;)Lb2/e$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;->g:Lb2/e$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;)Ly4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;->h:Ly4/a;

    .line 2
    .line 3
    return-object p0
.end method
