.class public LG6/a$a;
.super Ljava/lang/Object;
.source "CorePlugin.java"

# interfaces
.implements LF6/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/a;->F(LF6/l$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LF6/l$c<",
        "Le9/x;",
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
    check-cast p2, Le9/x;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LG6/a$a;->b(LF6/l;Le9/x;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LF6/l;Le9/x;)V
    .locals 3
    .param p1    # LF6/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Le9/x;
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
    invoke-interface {p1}, LF6/l;->builder()LF6/t;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/16 v2, 0xa0

    .line 13
    .line 14
    invoke-virtual {v1, v2}, LF6/t;->a(C)LF6/t;

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, p2, v0}, LF6/l;->z(Le9/r;I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, p2}, LF6/l;->s(Le9/r;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
