.class public final LI2/G$v;
.super Lkotlin/jvm/internal/r;
.source "HomeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/G;->c0(Lcom/adguard/android/model/Card;)V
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
.field public final synthetic e:LI2/G;

.field public final synthetic i:Lcom/adguard/android/model/Card;


# direct methods
.method public constructor <init>(LI2/G;Lcom/adguard/android/model/Card;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/G$v;->e:LI2/G;

    .line 2
    .line 3
    iput-object p2, p0, LI2/G$v;->i:Lcom/adguard/android/model/Card;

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
    invoke-virtual {p0}, LI2/G$v;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/G$v;->e:LI2/G;

    invoke-static {v0}, LI2/G;->w(LI2/G;)Lj1/c;

    move-result-object v0

    iget-object v1, p0, LI2/G$v;->e:LI2/G;

    invoke-static {v1}, LI2/G;->w(LI2/G;)Lj1/c;

    move-result-object v1

    invoke-interface {v1}, Lj1/c;->z1()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, LI2/G$v;->i:Lcom/adguard/android/model/Card;

    invoke-static {v1, v2}, Lf7/q;->I0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Lj1/c;->H0(Ljava/util/List;)V

    .line 3
    iget-object v0, p0, LI2/G$v;->e:LI2/G;

    const-wide/16 v1, 0x64

    invoke-virtual {v0, v1, v2}, LI2/G;->o0(J)V

    return-void
.end method
