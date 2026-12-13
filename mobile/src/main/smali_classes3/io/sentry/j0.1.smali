.class public final synthetic Lio/sentry/j0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lio/sentry/m0$b;


# instance fields
.field public final synthetic a:Lio/sentry/m0;

.field public final synthetic b:Lio/sentry/n0;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/m0;Lio/sentry/n0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/j0;->a:Lio/sentry/m0;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/j0;->b:Lio/sentry/n0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/j0;->a:Lio/sentry/m0;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/j0;->b:Lio/sentry/n0;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lio/sentry/m0;->c(Lio/sentry/m0;Lio/sentry/n0;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
