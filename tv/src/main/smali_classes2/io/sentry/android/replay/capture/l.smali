.class public final synthetic Lio/sentry/android/replay/capture/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/replay/capture/m;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:J

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/replay/capture/m;Lkotlin/jvm/functions/Function2;JII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/replay/capture/l;->e:Lio/sentry/android/replay/capture/m;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/replay/capture/l;->i:Lkotlin/jvm/functions/Function2;

    .line 7
    .line 8
    iput-wide p3, p0, Lio/sentry/android/replay/capture/l;->j:J

    .line 9
    .line 10
    iput p5, p0, Lio/sentry/android/replay/capture/l;->k:I

    .line 11
    .line 12
    iput p6, p0, Lio/sentry/android/replay/capture/l;->l:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lio/sentry/android/replay/capture/l;->e:Lio/sentry/android/replay/capture/m;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/replay/capture/l;->i:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iget-wide v2, p0, Lio/sentry/android/replay/capture/l;->j:J

    .line 6
    .line 7
    iget v4, p0, Lio/sentry/android/replay/capture/l;->k:I

    .line 8
    .line 9
    iget v5, p0, Lio/sentry/android/replay/capture/l;->l:I

    .line 10
    .line 11
    invoke-static/range {v0 .. v5}, Lio/sentry/android/replay/capture/m;->F(Lio/sentry/android/replay/capture/m;Lkotlin/jvm/functions/Function2;JII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
