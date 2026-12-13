.class public abstract LF6/m;
.super Ljava/lang/Object;
.source "MarkwonVisitorFactory.java"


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

.method public static b(LF6/l$b;LF6/g;)LF6/m;
    .locals 1
    .param p0    # LF6/l$b;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p1    # LF6/g;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    new-instance v0, LF6/m$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LF6/m$a;-><init>(LF6/l$b;LF6/g;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract a()LF6/l;
    .annotation build Landroidx/annotation/NonNull;
    .end annotation
.end method
