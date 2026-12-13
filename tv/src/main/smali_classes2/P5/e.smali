.class public LP5/e;
.super Ljava/lang/Object;
.source "HeadingSpanFactory.java"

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
    .locals 2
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
    new-instance v0, LQ5/f;

    .line 2
    .line 3
    invoke-virtual {p1}, LN5/g;->e()LO5/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v1, LO5/b;->d:LN5/o;

    .line 8
    .line 9
    invoke-virtual {v1, p2}, LN5/o;->c(LN5/q;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-direct {v0, p1, p2}, LQ5/f;-><init>(LO5/c;I)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
