.class public final Lb2/j;
.super Landroidx/lifecycle/ViewModel;
.source "TvDialogAllowlistAddItemViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010!\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00148BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lb2/j;",
        "Landroidx/lifecycle/ViewModel;",
        "Lcom/adguard/android/management/filtering/a;",
        "filteringManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Lcom/adguard/android/management/filtering/a;Lp2/M;)V",
        "",
        "domain",
        "Lp2/r;",
        "Lb2/l$a;",
        "c",
        "(Ljava/lang/String;)Lp2/r;",
        "a",
        "Lcom/adguard/android/management/filtering/a;",
        "Lp2/K;",
        "b",
        "Lp2/K;",
        "singleThread",
        "",
        "d",
        "()Ljava/util/List;",
        "allowList",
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
.field public final a:Lcom/adguard/android/management/filtering/a;

.field public final b:Lp2/K;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "filteringManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "threading"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Landroidx/lifecycle/ViewModel;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lb2/j;->a:Lcom/adguard/android/management/filtering/a;

    .line 16
    .line 17
    const-string/jumbo p1, "tv-allow-list-add-item-view-model"

    .line 18
    .line 19
    .line 20
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lb2/j;->b:Lp2/K;

    .line 25
    .line 26
    return-void
.end method

.method public static final synthetic a(Lb2/j;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lb2/j;->d()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lb2/j;)Lcom/adguard/android/management/filtering/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lb2/j;->a:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/lang/String;)Lp2/r;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lp2/r<",
            "Lb2/l$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/j;->b:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lb2/j$a;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lb2/j$a;-><init>(Ljava/lang/String;Lb2/j;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lp2/P;->a(Lp2/O;LB6/a;)Lp2/r;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final d()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb2/j;->a:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->v1()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x0

    .line 9
    const-string v3, "\n"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {v0, v3, v4, v1, v2}, LA2/e;->e(Ljava/lang/CharSequence;Ljava/lang/String;ZILjava/lang/Object;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
