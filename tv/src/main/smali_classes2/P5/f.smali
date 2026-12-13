.class public LP5/f;
.super Ljava/lang/Object;
.source "LinkSpanFactory.java"

# interfaces
.implements LN5/s;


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
.method public a(LN5/g;LN5/q;)Ljava/lang/Object;
    .locals 3
    .param p1    # LN5/g;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # LN5/q;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    new-instance v0, Lio/noties/markwon/core/spans/LinkSpan;

    .line 2
    .line 3
    invoke-virtual {p1}, LN5/g;->e()LO5/c;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, LO5/b;->e:LN5/o;

    .line 8
    .line 9
    invoke-virtual {v2, p2}, LN5/o;->c(LN5/q;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1}, LN5/g;->b()LN5/c;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, v1, p2, p1}, Lio/noties/markwon/core/spans/LinkSpan;-><init>(LO5/c;Ljava/lang/String;LN5/c;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
