# Описание 
http://localhost:8080/h2-console

http://localhost:8080/hello


# Thread state
http://localhost:8080/start-demon
http://localhost:8080/process-runnable
http://localhost:8080/process-waiting
http://localhost:8080/process-blocked
http://localhost:8080/process-park



# Stream
http://localhost:8080/start-stream
http://localhost:8080/start-parallel-stream
http://localhost:8080/start-parallel-stream/block
http://localhost:8080/start-fork-join-parallel-stream


# Synchronization thread problem
http://localhost:8080/race-condition
http://localhost:8080/race-condition/sync
http://localhost:8080/transfer-deadlock
http://localhost:8080/transfer-livelock
http://localhost:8080/transfer-livelock-max-attempt
http://localhost:8080/transfer-starvation

# Reentrant lock, semaphore, producer-consumer
http://localhost:8080/try-lock
http://localhost:8080/process-producer-consumer
http://localhost:8080/process-semaphore
http://localhost:8080/process-read-write-lock
http://localhost:8080/process-read-write-lock-downgrade

### Примеры Volatile
http://localhost:8080/volatile-race-condition
http://localhost:8080/write-and-read-volatile

### Примеры Atomic
http://localhost:8080/atomic-examples
http://localhost:8080/test-speed-sync-atomic
http://localhost:8080/atomic-reference


### Нотификация через executor service
http://localhost:8080/api/notifications/check-low-balance

### Полная инфа клиента
http://localhost:8080/api/clients-balance-and-email-async
http://localhost:8080/api/clients-balance-and-email-sync
http://localhost:8080/api/clients-invoke-by-timeout
http://localhost:8080/api/schedule-one-task-invoke
http://localhost:8080/api/schedule-demonstrate-callable

### PhoneNumberService
http://localhost:8080/api/account/ACC001/phone/delay

### CompletableFuture
http://localhost:8080/api/demonstrate-comp-future-task-client
http://localhost:8080/api/demonstrate-comp-future-task-async-client
http://localhost:8080/api/demonstrate-comp-future-combine
http://localhost:8080/api/full-clients-comp-future

http://localhost:8080/api/demonstrate-race-condition

### Fork join framework
http://localhost:8080/api/fork-join/get-balance-scoring
http://localhost:8080/api/sequential/get-balance-scoring
http://localhost:8080/api/fork-join/interest/all


### Blocking queue
http://localhost:8080/api/stat/queue


### Virtual threads
http://localhost:8080/api/full-clients-virtual-threads
http://localhost:8080/api/benchmark-ex-vt-100
http://localhost:8080/api/scope-test


# Jmeter
http://localhost:8080/api/full-clients-virtual-threads
http://localhost:8080/api/clients-balance-and-email-async
http://localhost:8080/api/clients-balance-and-email-sync


http://localhost:8080/api/fill-eden
http://localhost:8080/api/fill-survivor
http://localhost:8080/api/proceess-leak


### Включение вывода в лог gc
-Xlog:gc*,safepoint:file=gc.log:time,uptime,level,tags:filecount=5,filesize=20M


### Включение gc  Shenandoah
-XX:+UseShenandoahGC
-Xlog:gc*,safepoint:file=gc-shenandoah.log:time,uptime,level,tags:filecount=5,filesize=20M


# Prometheus
http://localhost:9090


# Jmeter
curl -i http://localhost:8080/api/full-clients-virtual-threads
curl -i http://localhost:8080/api/clients-balance-and-email-async
curl -i http://localhost:8080/api/clients-balance-and-email-sync
curl -i http://localhost:8080/api/credit/array-queue


# Jaeger
http://localhost:16686


http://localhost:8080/api/full-clients-virtual-threads


# Degradation
http://localhost:8080/api/degradation/cpu
http://localhost:8080/api/degradation/slow-io


# Websocket
http://localhost:8080/live.html


# Cache

http://localhost:8080/api/client/ACC001
http://localhost:8080/api/caffeine/client/ACC001
http://localhost:8080/api//caffeine/client/rich/ACC001



# Hexagonal Architecture

http://localhost:8080/api/aggregate/grpc
http://localhost:8080/api/aggregate/rest


# DB problem
http://localhost:8080/api/jpa/problems/account-bad
http://localhost:8080/api/jpa/problems/account-good

http://localhost:8080/api/jpa/problems/mongo/profile/ACC001


# Jpa problems
http://localhost:8080/api/jpa/problems/h2/profile/filter?status=ACTIVE&minRisk=50
http://localhost:8080/api/jpa/problems/mongo/profile/filter?status=ACTIVE&minRisk=50
http://localhost:8080/api/jpa/problems/account-pagination?page=0&size=30

http://localhost:8080/api/jpa/problems/account-pagination?page=0&size=30&sort=balance


http://localhost:8080/api/jpa/problems/account-pagination?page=0&size=30&sort=balance&direction=desc

