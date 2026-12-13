.class public LF6/g;
.super Ljava/lang/Object;
.source "MarkwonConfiguration.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF6/g$b;
    }
.end annotation


# instance fields
.field public final a:LG6/c;

.field public final b:LJ6/a;

.field public final c:LL6/a;

.field public final d:LF6/c;

.field public final e:LK6/a;

.field public final f:LJ6/d;

.field public final g:LF6/j;


# direct methods
.method public constructor <init>(LF6/g$b;)V
    .locals 1
    .param p1    # LF6/g$b;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, LF6/g$b;->a(LF6/g$b;)LG6/c;

    move-result-object v0

    iput-object v0, p0, LF6/g;->a:LG6/c;

    .line 4
    invoke-static {p1}, LF6/g$b;->b(LF6/g$b;)LJ6/a;

    move-result-object v0

    iput-object v0, p0, LF6/g;->b:LJ6/a;

    .line 5
    invoke-static {p1}, LF6/g$b;->c(LF6/g$b;)LL6/a;

    move-result-object v0

    iput-object v0, p0, LF6/g;->c:LL6/a;

    .line 6
    invoke-static {p1}, LF6/g$b;->d(LF6/g$b;)LF6/c;

    move-result-object v0

    iput-object v0, p0, LF6/g;->d:LF6/c;

    .line 7
    invoke-static {p1}, LF6/g$b;->e(LF6/g$b;)LK6/a;

    move-result-object v0

    iput-object v0, p0, LF6/g;->e:LK6/a;

    .line 8
    invoke-static {p1}, LF6/g$b;->f(LF6/g$b;)LJ6/d;

    move-result-object v0

    iput-object v0, p0, LF6/g;->f:LJ6/d;

    .line 9
    invoke-static {p1}, LF6/g$b;->g(LF6/g$b;)LF6/j;

    move-result-object p1

    iput-object p1, p0, LF6/g;->g:LF6/j;

    return-void
.end method

.method public synthetic constructor <init>(LF6/g$b;LF6/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LF6/g;-><init>(LF6/g$b;)V

    return-void
.end method


# virtual methods
.method public a()LK6/a;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/g;->e:LK6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LF6/c;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/g;->d:LF6/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LF6/j;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/g;->g:LF6/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LL6/a;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/g;->c:LL6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LG6/c;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LF6/g;->a:LG6/c;

    .line 2
    .line 3
    return-object v0
.end method
