# Sporty Events - Backend Engineer Home Assignment

## Overview - 
This service acts as a feed standardization layer for a sports betting platform.
It ingests real-time feed messages from multiple third-party providers, normalizes them into a common internal format, and publishes the standardized messages to a mocked message queue.

The system currently supports two providers:

- Provider Alpha
- Provider Beta

Both providers send two types of messages:

- ODDS_CHANGE – updates to odds for the 1X2 market 
- BET_SETTLEMENT – final settlement result for an event

## How to Run the Application

Step 1- open the terminal and type in the below command 

**mvn clean spring-boot:run**

Step 2- The application will start on:

**http://localhost:8080**

Step 3- Open a new terminal without closing the existing one. And type in the below curl command for respective providers.

- odds_update

curl -X POST http://localhost:8080/provider-alpha/feed \
-H "Content-Type: application/json" \
-d '{
"msg_type": "odds_update",
"event_id": "ev123",
"values": {
"1": 2.0,
"X": 3.1,
"2": 3.8
}
}'

Request - ![Odd request](images/odds_update.png)

- Bet_Settlement

curl -X POST http://localhost:8080/provider-beta/feed \
-H "Content-Type: application/json" \
-d '{
"type": "SETTLEMENT",
"event_id": "ev456",
"result": "away"
}'

Request - ![BetSettlement](images/settlement.png)



Output -
![Output](images/output.png)



