## JACKPOT APP

For running app it is required to have docker, java 17+, maven and any browser or curl.

### 1. Docker

Start kafka docker image from `docker-compose.yaml` with this command 

```shell
# Start
docker-compose up -d
```

```shell
# Shutdown
docker-compose down
```

### 2. Run app

Run app from command line or import project in IDE and run from it

```shell
# Run app
mvn spring-boot:run
```
### 3. Swagger

Go to swagger and use api http://localhost:9876/swagger-ui/index.html

or from curl, examples: 

jackpotId can be `FIXED` or `VARIABLE`


```shell 
# submitting bet
curl -X 'POST' \
  'http://localhost:9876/api/v1/jackpot/submit-bet' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "betId": 1,
  "userId": 0,
  "jackpotId": "FIXED",
  "amount": 120
}'
```

```shell
# checking if bet is rewarded
curl -X 'POST' \
  'http://localhost:9876/api/v1/jackpot/evaluate-bet' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "betId": 1
}'
```

### AI disclosure

During work on this project chat with mistral AI (https://chat.mistral.ai/chat)
for discussing about ideas, errors ect. All code was written by human.