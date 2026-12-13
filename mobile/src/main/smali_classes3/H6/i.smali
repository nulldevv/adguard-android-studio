.class public LH6/i;
.super Ljava/lang/Object;
.source "ThematicBreakSpanFactory.java"

# interfaces
.implements LF6/s;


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
.method public a(LF6/g;LF6/q;)Ljava/lang/Object;
    .locals 0
    .param p1    # LF6/g;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # LF6/q;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    new-instance p2, LI6/j;

    .line 2
    .line 3
    invoke-virtual {p1}, LF6/g;->e()LG6/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, LI6/j;-><init>(LG6/c;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method
