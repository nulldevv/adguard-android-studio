.class public final LI2/k$r;
.super Lkotlin/jvm/internal/r;
.source "AppsManagementViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/k;->J(Ljava/util/List;Z)V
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
.field public final synthetic e:LI2/k;

.field public final synthetic i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LI2/k;Ljava/util/List;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/k;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/k$r;->e:LI2/k;

    .line 2
    .line 3
    iput-object p2, p0, LI2/k$r;->i:Ljava/util/List;

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/k$r;->j:Z

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/k$r;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/k$r;->e:LI2/k;

    invoke-static {v0}, LI2/k;->f(LI2/k;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LI2/k$r;->i:Ljava/util/List;

    iget-boolean v2, p0, LI2/k$r;->j:Z

    invoke-interface {v0, v1, v2}, Lcom/adguard/android/management/filtering/a;->w7(Ljava/util/List;Z)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 3
    iget-object v0, p0, LI2/k$r;->e:LI2/k;

    invoke-static {v0}, LI2/k;->o(LI2/k;)V

    return-void
.end method
