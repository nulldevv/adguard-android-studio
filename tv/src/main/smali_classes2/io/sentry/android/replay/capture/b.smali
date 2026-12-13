.class public final synthetic Lio/sentry/android/replay/capture/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/replay/capture/f;

.field public final synthetic i:J

.field public final synthetic j:Ljava/util/Date;

.field public final synthetic k:Lio/sentry/protocol/r;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/capture/f;JLjava/util/Date;Lio/sentry/protocol/r;IIILkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/replay/capture/b;->e:Lio/sentry/android/replay/capture/f;

    .line 5
    .line 6
    iput-wide p2, p0, Lio/sentry/android/replay/capture/b;->i:J

    .line 7
    .line 8
    iput-object p4, p0, Lio/sentry/android/replay/capture/b;->j:Ljava/util/Date;

    .line 9
    .line 10
    iput-object p5, p0, Lio/sentry/android/replay/capture/b;->k:Lio/sentry/protocol/r;

    .line 11
    .line 12
    iput p6, p0, Lio/sentry/android/replay/capture/b;->l:I

    .line 13
    .line 14
    iput p7, p0, Lio/sentry/android/replay/capture/b;->m:I

    .line 15
    .line 16
    iput p8, p0, Lio/sentry/android/replay/capture/b;->n:I

    .line 17
    .line 18
    iput-object p9, p0, Lio/sentry/android/replay/capture/b;->o:Lkotlin/jvm/functions/Function1;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lio/sentry/android/replay/capture/b;->e:Lio/sentry/android/replay/capture/f;

    .line 2
    .line 3
    iget-wide v1, p0, Lio/sentry/android/replay/capture/b;->i:J

    .line 4
    .line 5
    iget-object v3, p0, Lio/sentry/android/replay/capture/b;->j:Ljava/util/Date;

    .line 6
    .line 7
    iget-object v4, p0, Lio/sentry/android/replay/capture/b;->k:Lio/sentry/protocol/r;

    .line 8
    .line 9
    iget v5, p0, Lio/sentry/android/replay/capture/b;->l:I

    .line 10
    .line 11
    iget v6, p0, Lio/sentry/android/replay/capture/b;->m:I

    .line 12
    .line 13
    iget v7, p0, Lio/sentry/android/replay/capture/b;->n:I

    .line 14
    .line 15
    iget-object v8, p0, Lio/sentry/android/replay/capture/b;->o:Lkotlin/jvm/functions/Function1;

    .line 16
    .line 17
    invoke-static/range {v0 .. v8}, Lio/sentry/android/replay/capture/f;->G(Lio/sentry/android/replay/capture/f;JLjava/util/Date;Lio/sentry/protocol/r;IIILkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
