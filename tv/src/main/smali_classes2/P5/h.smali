.class public LP5/h;
.super Ljava/lang/Object;
.source "StrongEmphasisSpanFactory.java"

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
    .locals 0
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
    new-instance p1, LQ5/i;

    .line 2
    .line 3
    invoke-direct {p1}, LQ5/i;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method
