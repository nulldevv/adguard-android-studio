.class public LF6/b;
.super Ljava/lang/Object;
.source "BlockHandlerDef.java"

# interfaces
.implements LF6/l$a;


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
.method public a(LF6/l;Le9/r;)V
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
    invoke-interface {p1}, LF6/l;->t()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b(LF6/l;Le9/r;)V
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
    invoke-interface {p1, p2}, LF6/l;->x(Le9/r;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, LF6/l;->t()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, LF6/l;->m()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
