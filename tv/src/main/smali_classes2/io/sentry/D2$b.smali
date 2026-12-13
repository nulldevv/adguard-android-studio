.class public Lio/sentry/D2$b;
.super Ljava/util/TimerTask;
.source "SentryTracer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lio/sentry/D2;->c0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic e:Lio/sentry/D2;


# direct methods
.method public constructor <init>(Lio/sentry/D2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/D2$b;->e:Lio/sentry/D2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/D2$b;->e:Lio/sentry/D2;

    .line 2
    .line 3
    invoke-static {v0}, Lio/sentry/D2;->E(Lio/sentry/D2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
