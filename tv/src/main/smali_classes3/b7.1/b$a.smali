.class public final Lb7/b$a;
.super Lkotlin/jvm/internal/r;
.source "JavaAnnotationMapper.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb7/b;-><init>(Ld7/g;Lh7/a;Lq7/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LI7/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Ld7/g;

.field public final synthetic i:Lb7/b;


# direct methods
.method public constructor <init>(Ld7/g;Lb7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/b$a;->e:Ld7/g;

    .line 2
    .line 3
    iput-object p2, p0, Lb7/b$a;->i:Lb7/b;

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
.method public final a()LI7/O;
    .locals 2

    .line 1
    iget-object v0, p0, Lb7/b$a;->e:Ld7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Ld7/g;->d()LR6/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LR6/H;->n()LO6/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lb7/b$a;->i:Lb7/b;

    .line 12
    .line 13
    invoke-virtual {v1}, Lb7/b;->d()Lq7/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LO6/h;->o(Lq7/c;)LR6/e;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, LR6/e;->r()LI7/O;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "getDefaultType(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb7/b$a;->a()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
