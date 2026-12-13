.class public final LT7/b$a;
.super Lkotlin/jvm/internal/r;
.source "JavaAnnotationMapper.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT7/b;-><init>(LV7/g;LZ7/a;Li8/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LV7/g;

.field public final synthetic i:LT7/b;


# direct methods
.method public constructor <init>(LV7/g;LT7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LT7/b$a;->e:LV7/g;

    .line 2
    .line 3
    iput-object p2, p0, LT7/b$a;->i:LT7/b;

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
.method public final a()LA8/O;
    .locals 2

    .line 1
    iget-object v0, p0, LT7/b$a;->e:LV7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LV7/g;->d()LJ7/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LJ7/H;->o()LG7/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, LT7/b$a;->i:LT7/b;

    .line 12
    .line 13
    invoke-virtual {v1}, LT7/b;->d()Li8/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LG7/h;->o(Li8/c;)LJ7/e;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, LJ7/e;->r()LA8/O;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "getDefaultType(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LT7/b$a;->a()LA8/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
