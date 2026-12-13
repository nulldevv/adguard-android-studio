.class public final synthetic Lio/sentry/M1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic e:Lio/sentry/Z;

.field public final synthetic i:Lio/sentry/clientreport/c;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/Z;Lio/sentry/clientreport/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/M1;->e:Lio/sentry/Z;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/M1;->i:Lio/sentry/clientreport/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/M1;->e:Lio/sentry/Z;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/M1;->i:Lio/sentry/clientreport/c;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lio/sentry/Y1;->d(Lio/sentry/Z;Lio/sentry/clientreport/c;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
