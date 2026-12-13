.class public LO5/a$f;
.super Ljava/lang/Object;
.source "CorePlugin.java"

# interfaces
.implements LN5/l$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO5/a;->x(LN5/l$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LN5/l$c<",
        "Lm8/n;",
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
    check-cast p2, Lm8/n;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LO5/a$f;->b(LN5/l;Lm8/n;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(LN5/l;Lm8/n;)V
    .locals 4
    .param p1    # LN5/l;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lm8/n;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-interface {p1}, LN5/l;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p1, p2}, LN5/l;->g(Lm8/r;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, Lm8/n;->m()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, LO5/b;->e:LN5/o;

    .line 13
    .line 14
    invoke-interface {p1}, LN5/l;->D()LN5/q;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {v2, v3, v1}, LN5/o;->d(LN5/q;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, p2, v0}, LN5/l;->C(Lm8/r;I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
