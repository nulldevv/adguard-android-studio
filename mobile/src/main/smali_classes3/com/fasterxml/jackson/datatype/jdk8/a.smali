.class public final synthetic Lcom/fasterxml/jackson/datatype/jdk8/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/DoubleConsumer;


# instance fields
.field public final synthetic a:Lcom/fasterxml/jackson/core/JsonGenerator;


# direct methods
.method public synthetic constructor <init>(Lcom/fasterxml/jackson/core/JsonGenerator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/fasterxml/jackson/datatype/jdk8/a;->a:Lcom/fasterxml/jackson/core/JsonGenerator;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(D)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/datatype/jdk8/a;->a:Lcom/fasterxml/jackson/core/JsonGenerator;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;->a(Lcom/fasterxml/jackson/core/JsonGenerator;D)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
