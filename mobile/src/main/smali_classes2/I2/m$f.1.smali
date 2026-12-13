.class public final LI2/m$f;
.super Lkotlin/jvm/internal/r;
.source "AssistantViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/m;->E(Ljava/lang/String;Lt1/c;Lkotlin/jvm/functions/Function1;)V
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
.field public final synthetic e:Lt1/c;

.field public final synthetic i:LI2/m;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/graphics/drawable/Drawable;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lt1/c;LI2/m;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt1/c;",
            "LI2/m;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/graphics/drawable/Drawable;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LI2/m$f;->e:Lt1/c;

    .line 2
    .line 3
    iput-object p2, p0, LI2/m$f;->i:LI2/m;

    .line 4
    .line 5
    iput-object p3, p0, LI2/m$f;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LI2/m$f;->k:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/m$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, LI2/m$f;->e:Lt1/c;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lt1/c;->e()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, LI2/m$f;->i:LI2/m;

    iget-object v2, p0, LI2/m$f;->j:Ljava/lang/String;

    iget-object v3, p0, LI2/m$f;->k:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-static {v1}, LI2/m;->g(LI2/m;)LK/a;

    move-result-object v4

    invoke-static {v1}, LI2/m;->d(LI2/m;)LW2/c;

    move-result-object v1

    invoke-virtual {v1, v2}, LW2/c;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v0, v1, v3}, LK/a;->f(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, LI2/m$f;->i:LI2/m;

    invoke-static {v0}, LI2/m;->g(LI2/m;)LK/a;

    move-result-object v0

    iget-object v1, p0, LI2/m$f;->j:Ljava/lang/String;

    const/4 v2, 0x0

    iget-object v3, p0, LI2/m$f;->k:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1, v2, v3}, LK/a;->f(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    :goto_0
    return-void
.end method
