.class public final LQ6/f$e;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltIns.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ6/f;->J0(LR6/H;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LQ6/f$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LR6/H;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LR6/H;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ6/f$e;->e:LR6/H;

    .line 2
    .line 3
    iput-boolean p2, p0, LQ6/f$e;->i:Z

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
.method public final a()LQ6/f$b;
    .locals 3

    .line 1
    new-instance v0, LQ6/f$b;

    .line 2
    .line 3
    iget-object v1, p0, LQ6/f$e;->e:LR6/H;

    .line 4
    .line 5
    iget-boolean v2, p0, LQ6/f$e;->i:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LQ6/f$b;-><init>(LR6/H;Z)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LQ6/f$e;->a()LQ6/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
