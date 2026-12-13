.class public final LI7/f$e;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltIns.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/f;->J0(LJ7/H;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LI7/f$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LJ7/H;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LJ7/H;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/f$e;->e:LJ7/H;

    .line 2
    .line 3
    iput-boolean p2, p0, LI7/f$e;->i:Z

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
.method public final a()LI7/f$b;
    .locals 3

    .line 1
    new-instance v0, LI7/f$b;

    .line 2
    .line 3
    iget-object v1, p0, LI7/f$e;->e:LJ7/H;

    .line 4
    .line 5
    iget-boolean v2, p0, LI7/f$e;->i:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, LI7/f$b;-><init>(LJ7/H;Z)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/f$e;->a()LI7/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
