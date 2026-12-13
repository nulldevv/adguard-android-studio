.class public final LS6/j$a;
.super Lkotlin/jvm/internal/r;
.source "BuiltInAnnotationDescriptor.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS6/j;-><init>(LO6/h;Lq7/c;Ljava/util/Map;Z)V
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
.field public final synthetic e:LS6/j;


# direct methods
.method public constructor <init>(LS6/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS6/j$a;->e:LS6/j;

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
.method public final a()LI7/O;
    .locals 2

    .line 1
    iget-object v0, p0, LS6/j$a;->e:LS6/j;

    .line 2
    .line 3
    invoke-static {v0}, LS6/j;->b(LS6/j;)LO6/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LS6/j$a;->e:LS6/j;

    .line 8
    .line 9
    invoke-virtual {v1}, LS6/j;->d()Lq7/c;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, LO6/h;->o(Lq7/c;)LR6/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, LR6/e;->r()LI7/O;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS6/j$a;->a()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
