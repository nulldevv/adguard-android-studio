.class public LG6/a$b;
.super Ljava/lang/Object;
.source "CorePlugin.java"

# interfaces
.implements LF6/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/a;->t(LF6/l$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LF6/l$c<",
        "Le9/i;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LF6/l;Le9/r;)V
    .locals 0
    .param p1    # LF6/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Le9/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    check-cast p2, Le9/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LG6/a$b;->b(LF6/l;Le9/i;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LF6/l;Le9/i;)V
    .locals 4
    .param p1    # LF6/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Le9/i;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-interface {p1, p2}, LF6/l;->g(Le9/r;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, LF6/l;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-interface {p1, p2}, LF6/l;->E(Le9/r;)V

    .line 9
    .line 10
    .line 11
    sget-object v1, LG6/b;->d:LF6/o;

    .line 12
    .line 13
    invoke-interface {p1}, LF6/l;->A()LF6/q;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p2}, Le9/i;->n()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v1, v2, v3}, LF6/o;->d(LF6/q;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, p2, v0}, LF6/l;->z(Le9/r;I)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p1, p2}, LF6/l;->s(Le9/r;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
