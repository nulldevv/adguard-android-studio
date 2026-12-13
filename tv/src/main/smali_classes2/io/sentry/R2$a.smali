.class public final Lio/sentry/R2$a;
.super Ljava/lang/Object;
.source "Stack.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/R2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lio/sentry/q2;

.field public volatile b:Lio/sentry/X;

.field public volatile c:Lio/sentry/V;


# direct methods
.method public constructor <init>(Lio/sentry/R2$a;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iget-object v0, p1, Lio/sentry/R2$a;->a:Lio/sentry/q2;

    iput-object v0, p0, Lio/sentry/R2$a;->a:Lio/sentry/q2;

    .line 7
    iget-object v0, p1, Lio/sentry/R2$a;->b:Lio/sentry/X;

    iput-object v0, p0, Lio/sentry/R2$a;->b:Lio/sentry/X;

    .line 8
    iget-object p1, p1, Lio/sentry/R2$a;->c:Lio/sentry/V;

    invoke-interface {p1}, Lio/sentry/V;->j()Lio/sentry/V;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/R2$a;->c:Lio/sentry/V;

    return-void
.end method

.method public constructor <init>(Lio/sentry/q2;Lio/sentry/X;Lio/sentry/V;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "ISentryClient is required."

    invoke-static {p2, v0}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lio/sentry/X;

    iput-object p2, p0, Lio/sentry/R2$a;->b:Lio/sentry/X;

    .line 3
    const-string p2, "Scope is required."

    invoke-static {p3, p2}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lio/sentry/V;

    iput-object p2, p0, Lio/sentry/R2$a;->c:Lio/sentry/V;

    .line 4
    const-string p2, "Options is required"

    invoke-static {p1, p2}, Lio/sentry/util/p;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/q2;

    iput-object p1, p0, Lio/sentry/R2$a;->a:Lio/sentry/q2;

    return-void
.end method


# virtual methods
.method public a()Lio/sentry/X;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/R2$a;->b:Lio/sentry/X;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lio/sentry/q2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/R2$a;->a:Lio/sentry/q2;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Lio/sentry/V;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/R2$a;->c:Lio/sentry/V;

    .line 2
    .line 3
    return-object v0
.end method
