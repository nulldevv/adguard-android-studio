.class public final LI7/V$a;
.super Lkotlin/jvm/internal/r;
.source "StarProjectionImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/V;-><init>(LR6/g0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LI7/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LI7/V;


# direct methods
.method public constructor <init>(LI7/V;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/V$a;->e:LI7/V;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LI7/G;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/V$a;->e:LI7/V;

    .line 2
    .line 3
    invoke-static {v0}, LI7/V;->c(LI7/V;)LR6/g0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, LI7/W;->b(LR6/g0;)LI7/G;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/V$a;->a()LI7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
