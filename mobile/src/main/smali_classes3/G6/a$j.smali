.class public LG6/a$j;
.super Ljava/lang/Object;
.source "CorePlugin.java"

# interfaces
.implements LF6/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/a;->m(LF6/l$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LF6/l$c<",
        "Le9/b;",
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
    check-cast p2, Le9/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LG6/a$j;->b(LF6/l;Le9/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LF6/l;Le9/b;)V
    .locals 1
    .param p1    # LF6/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Le9/b;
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
    invoke-interface {p1, p2, v0}, LF6/l;->z(Le9/r;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p2}, LF6/l;->s(Le9/r;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
