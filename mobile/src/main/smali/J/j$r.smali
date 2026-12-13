.class public final LJ/j$r;
.super Lkotlin/jvm/internal/r;
.source "HttpsFilteringManagerImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/j;->c8(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "Ljava/lang/String;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "",
        "",
        "it",
        "Le7/E;",
        "invoke",
        "(Ljava/util/List;)V",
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
.field public final synthetic e:Lkotlin/jvm/internal/E;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:LJ/j;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/E;Ljava/lang/String;LJ/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/j$r;->e:Lkotlin/jvm/internal/E;

    .line 2
    .line 3
    iput-object p2, p0, LJ/j$r;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LJ/j$r;->j:LJ/j;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, LJ/j$r;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, LJ/j$r;->e:Lkotlin/jvm/internal/E;

    iget-object v1, p0, LJ/j$r;->i:Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v1

    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 3
    iget-object v0, p0, LJ/j$r;->e:Lkotlin/jvm/internal/E;

    iget v0, v0, Lkotlin/jvm/internal/E;->e:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    .line 4
    invoke-interface {p1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_0

    .line 5
    :cond_0
    iget-object p1, p0, LJ/j$r;->j:LJ/j;

    invoke-virtual {p1}, LJ/j;->eb()Ljava/util/List;

    move-result-object p1

    iget-object v0, p0, LJ/j$r;->i:Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p0, LJ/j$r;->j:LJ/j;

    new-instance v0, LJ/j$r$a;

    iget-object v1, p0, LJ/j$r;->i:Ljava/lang/String;

    invoke-direct {v0, v1}, LJ/j$r$a;-><init>(Ljava/lang/String;)V

    invoke-static {p1, v0}, LJ/j;->S2(LJ/j;Lkotlin/jvm/functions/Function1;)V

    :cond_1
    :goto_0
    return-void
.end method
