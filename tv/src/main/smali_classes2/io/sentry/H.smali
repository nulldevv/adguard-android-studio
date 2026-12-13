.class public final synthetic Lio/sentry/H;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/J;

.field public final synthetic i:Lio/sentry/Y;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/J;Lio/sentry/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/H;->e:Lio/sentry/J;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/H;->i:Lio/sentry/Y;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/H;->e:Lio/sentry/J;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/H;->i:Lio/sentry/Y;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lio/sentry/J;->a(Lio/sentry/J;Lio/sentry/Y;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
