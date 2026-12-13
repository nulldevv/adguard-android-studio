.class public final synthetic Lio/sentry/cache/p;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/cache/q;

.field public final synthetic i:Lio/sentry/L2;

.field public final synthetic j:Lio/sentry/V;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/cache/q;Lio/sentry/L2;Lio/sentry/V;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/cache/p;->e:Lio/sentry/cache/q;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/cache/p;->i:Lio/sentry/L2;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/cache/p;->j:Lio/sentry/V;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/cache/p;->e:Lio/sentry/cache/q;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/cache/p;->i:Lio/sentry/L2;

    .line 4
    .line 5
    iget-object v2, p0, Lio/sentry/cache/p;->j:Lio/sentry/V;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lio/sentry/cache/q;->k(Lio/sentry/cache/q;Lio/sentry/L2;Lio/sentry/V;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
