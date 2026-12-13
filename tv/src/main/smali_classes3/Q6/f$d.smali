.class public final LQ6/f$d;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltIns.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ6/f;-><init>(LH7/n;LQ6/f$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LQ6/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LQ6/f;

.field public final synthetic i:LH7/n;


# direct methods
.method public constructor <init>(LQ6/f;LH7/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ6/f$d;->e:LQ6/f;

    .line 2
    .line 3
    iput-object p2, p0, LQ6/f$d;->i:LH7/n;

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
.method public final a()LQ6/i;
    .locals 5

    .line 1
    new-instance v0, LQ6/i;

    .line 2
    .line 3
    iget-object v1, p0, LQ6/f$d;->e:LQ6/f;

    .line 4
    .line 5
    invoke-virtual {v1}, LO6/h;->r()LU6/x;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "getBuiltInsModule(...)"

    .line 10
    .line 11
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, LQ6/f$d;->i:LH7/n;

    .line 15
    .line 16
    new-instance v3, LQ6/f$d$a;

    .line 17
    .line 18
    iget-object v4, p0, LQ6/f$d;->e:LQ6/f;

    .line 19
    .line 20
    invoke-direct {v3, v4}, LQ6/f$d$a;-><init>(LQ6/f;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {v0, v1, v2, v3}, LQ6/i;-><init>(LR6/H;LH7/n;LB6/a;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LQ6/f$d;->a()LQ6/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
