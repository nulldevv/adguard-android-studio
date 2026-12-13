.class public final synthetic Lcom/fasterxml/jackson/datatype/jsr310/ser/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/ToIntFunction;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final applyAsInt(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Ljava/time/OffsetDateTime;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/time/OffsetDateTime;->getNano()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
