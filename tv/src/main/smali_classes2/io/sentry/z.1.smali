.class public final Lio/sentry/z;
.super Ljava/lang/Object;
.source "ExperimentalOptions.java"


# instance fields
.field public a:Lio/sentry/s2;


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/sentry/s2;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lio/sentry/s2;-><init>(Z)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lio/sentry/z;->a:Lio/sentry/s2;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Lio/sentry/s2;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z;->a:Lio/sentry/s2;

    .line 2
    .line 3
    return-object v0
.end method
