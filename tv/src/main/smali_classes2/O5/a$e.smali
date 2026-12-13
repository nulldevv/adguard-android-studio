.class public LO5/a$e;
.super Ljava/lang/Object;
.source "CorePlugin.java"

# interfaces
.implements LN5/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO5/a;->B(LN5/l$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LN5/l$c<",
        "Lm8/t;",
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
.method public bridge synthetic a(LN5/l;Lm8/r;)V
    .locals 0
    .param p1    # LN5/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lm8/r;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    check-cast p2, Lm8/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LO5/a$e;->b(LN5/l;Lm8/t;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LN5/l;Lm8/t;)V
    .locals 5
    .param p1    # LN5/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lm8/t;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-static {p2}, LO5/a;->l(Lm8/t;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p2}, LN5/l;->w(Lm8/r;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-interface {p1}, LN5/l;->length()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-interface {p1, p2}, LN5/l;->g(Lm8/r;)V

    .line 15
    .line 16
    .line 17
    sget-object v2, LO5/b;->f:LN5/o;

    .line 18
    .line 19
    invoke-interface {p1}, LN5/l;->D()LN5/q;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v2, v3, v4}, LN5/o;->d(LN5/q;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, p2, v1}, LN5/l;->C(Lm8/r;I)V

    .line 31
    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    invoke-interface {p1, p2}, LN5/l;->s(Lm8/r;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method
