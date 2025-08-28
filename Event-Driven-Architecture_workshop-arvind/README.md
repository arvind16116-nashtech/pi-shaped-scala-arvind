Steps to test.

Day1 Assignment : 
    1. Need to up and running the RabbitMQ
    2. Create and exchange with name "orderEvents"
    3. Create an Queue with name "order" and bind it with "order.placed" routing key with exchange "orderEvents"

Day2 Assignment :
    1. Kafka should up and running on localhost:9092
    2. Start both the Day2 Producer and Consumer API
    
Once applicate are running for the both Day1 and Day2 Assignment, verifier can test the below request via postman.

POST API : http://localhost:8181/api/v1/order/placed
Sample Request 
{
    "orderName" : "Earphone",
    "orderBrand" : "Boat",
    "price": "1200",
    "accesories" : "Electronics",
    "version": "Latest"
}

Sample Response

{
    "orderName": "Earphone",
    "orderBrand": "Boat",
    "price": "1200",
    "accesories": "Electronics",
    "version": "Latest",
    "orderId": "c7041f15-6178-405f-84ec-078c7f973166",
    "status": "placed"
}
