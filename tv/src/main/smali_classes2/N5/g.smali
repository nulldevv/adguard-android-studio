.class public LN5/g;
.super Ljava/lang/Object;
.source "MarkwonConfiguration.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN5/g$b;
    }
.end annotation


# instance fields
.field public final a:LO5/c;

.field public final b:LR5/a;

.field public final c:LT5/a;

.field public final d:LN5/c;

.field public final e:LS5/a;

.field public final f:LR5/d;

.field public final g:LN5/j;


# direct methods
.method public constructor <init>(LN5/g$b;)V
    .locals 1
    .param p1    # LN5/g$b;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, LN5/g$b;->a(LN5/g$b;)LO5/c;

    move-result-object v0

    iput-object v0, p0, LN5/g;->a:LO5/c;

    .line 4
    invoke-static {p1}, LN5/g$b;->b(LN5/g$b;)LR5/a;

    move-result-object v0

    iput-object v0, p0, LN5/g;->b:LR5/a;

    .line 5
    invoke-static {p1}, LN5/g$b;->c(LN5/g$b;)LT5/a;

    move-result-object v0

    iput-object v0, p0, LN5/g;->c:LT5/a;

    .line 6
    invoke-static {p1}, LN5/g$b;->d(LN5/g$b;)LN5/c;

    move-result-object v0

    iput-object v0, p0, LN5/g;->d:LN5/c;

    .line 7
    invoke-static {p1}, LN5/g$b;->e(LN5/g$b;)LS5/a;

    move-result-object v0

    iput-object v0, p0, LN5/g;->e:LS5/a;

    .line 8
    invoke-static {p1}, LN5/g$b;->f(LN5/g$b;)LR5/d;

    move-result-object v0

    iput-object v0, p0, LN5/g;->f:LR5/d;

    .line 9
    invoke-static {p1}, LN5/g$b;->g(LN5/g$b;)LN5/j;

    move-result-object p1

    iput-object p1, p0, LN5/g;->g:LN5/j;

    return-void
.end method

.method public synthetic constructor <init>(LN5/g$b;LN5/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LN5/g;-><init>(LN5/g$b;)V

    return-void
.end method


# virtual methods
.method public a()LS5/a;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LN5/g;->e:LS5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LN5/c;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LN5/g;->d:LN5/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LN5/j;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LN5/g;->g:LN5/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LT5/a;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LN5/g;->c:LT5/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LO5/c;
    .locals 1
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .line 1
    iget-object v0, p0, LN5/g;->a:LO5/c;

    .line 2
    .line 3
    return-object v0
.end method
