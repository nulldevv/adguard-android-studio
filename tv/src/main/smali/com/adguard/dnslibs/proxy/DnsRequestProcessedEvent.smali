.class public Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;
.super Ljava/lang/Object;
.source "DnsRequestProcessedEvent.java"


# instance fields
.field private answer:Ljava/lang/String;

.field private blockingReason:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

.field private bytesReceived:I

.field private bytesSent:I

.field private cacheHit:Z

.field private dnssec:Z

.field private domain:Ljava/lang/String;

.field private elapsed:I

.field private error:Ljava/lang/String;

.field private filterListIds:[I

.field private originalAnswer:Ljava/lang/String;

.field private rules:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private startTime:J

.field private status:Ljava/lang/String;

.field private type:Ljava/lang/String;

.field private upstreamId:Ljava/lang/Integer;

.field private whitelist:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->rules:Ljava/util/List;

    .line 10
    .line 11
    sget-object v0, Lcom/adguard/dnslibs/proxy/DnsBlockingReason;->NONE:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->blockingReason:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public getAnswer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->answer:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBlockingReason()Lcom/adguard/dnslibs/proxy/DnsBlockingReason;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->blockingReason:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBytesReceived()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->bytesReceived:I

    .line 2
    .line 3
    return v0
.end method

.method public getBytesSent()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->bytesSent:I

    .line 2
    .line 3
    return v0
.end method

.method public getDomain()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->domain:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getElapsed()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->elapsed:I

    .line 2
    .line 3
    return v0
.end method

.method public getError()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->error:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFilterListIds()[I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->filterListIds:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public getOriginalAnswer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->originalAnswer:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRules()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->rules:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStartTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->startTime:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getStatus()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpstreamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->upstreamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public isCacheHit()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->cacheHit:Z

    .line 2
    .line 3
    return v0
.end method

.method public isDNSSEC()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->dnssec:Z

    .line 2
    .line 3
    return v0
.end method

.method public isWhitelist()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->whitelist:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAnswer(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->answer:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBlockingReason(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->blockingReason:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 2
    .line 3
    return-void
.end method

.method public setBytesReceived(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->bytesReceived:I

    .line 2
    .line 3
    return-void
.end method

.method public setBytesSent(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->bytesSent:I

    .line 2
    .line 3
    return-void
.end method

.method public setCacheHit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->cacheHit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDNSSEC(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->dnssec:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDomain(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->domain:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setElapsed(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->elapsed:I

    .line 2
    .line 3
    return-void
.end method

.method public setError(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->error:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFilterListIds([I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->filterListIds:[I

    .line 2
    .line 3
    return-void
.end method

.method public setOriginalAnswer(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->originalAnswer:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRules(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->rules:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setStartTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->startTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setStatus(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUpstreamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->upstreamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setWhitelist(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->whitelist:Z

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "DnsRequestProcessedEvent{domain=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->domain:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, ", type=\'"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->type:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ", startTime="

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-wide v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->startTime:J

    .line 40
    .line 41
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, ", elapsed="

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->elapsed:I

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, ", status=\'"

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->status:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v2, ", answer=\'"

    .line 68
    .line 69
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->answer:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, ", originalAnswer=\'"

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->originalAnswer:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v2, ", upstreamId="

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->upstreamId:Ljava/lang/Integer;

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v2, ", bytesSent="

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->bytesSent:I

    .line 109
    .line 110
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v2, ", bytesReceived="

    .line 114
    .line 115
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->bytesReceived:I

    .line 119
    .line 120
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v2, ", rules="

    .line 124
    .line 125
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->rules:Ljava/util/List;

    .line 129
    .line 130
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v2, ", filterListIds="

    .line 134
    .line 135
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->filterListIds:[I

    .line 139
    .line 140
    invoke-static {v2}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v2, ", whitelist="

    .line 148
    .line 149
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    iget-boolean v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->whitelist:Z

    .line 153
    .line 154
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v2, ", error=\'"

    .line 158
    .line 159
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    iget-object v2, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->error:Ljava/lang/String;

    .line 163
    .line 164
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v1, ", cacheHit="

    .line 171
    .line 172
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    iget-boolean v1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->cacheHit:Z

    .line 176
    .line 177
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v1, ", dnssec="

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    iget-boolean v1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->dnssec:Z

    .line 186
    .line 187
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    const-string v1, ", blockingReason="

    .line 191
    .line 192
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    iget-object v1, p0, Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;->blockingReason:Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 196
    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    const/16 v1, 0x7d

    .line 201
    .line 202
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    return-object v0
.end method
