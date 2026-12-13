.class public LF6/m$a;
.super LF6/m;
.source "MarkwonVisitorFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF6/m;->b(LF6/l$b;LF6/g;)LF6/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LF6/l$b;

.field public final synthetic b:LF6/g;


# direct methods
.method public constructor <init>(LF6/l$b;LF6/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF6/m$a;->a:LF6/l$b;

    .line 2
    .line 3
    iput-object p2, p0, LF6/m$a;->b:LF6/g;

    .line 4
    .line 5
    invoke-direct {p0}, LF6/m;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()LF6/l;
    .locals 3
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/m$a;->a:LF6/l$b;

    .line 2
    .line 3
    iget-object v1, p0, LF6/m$a;->b:LF6/g;

    .line 4
    .line 5
    new-instance v2, LF6/r;

    .line 6
    .line 7
    invoke-direct {v2}, LF6/r;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, LF6/l$b;->b(LF6/g;LF6/q;)LF6/l;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method
