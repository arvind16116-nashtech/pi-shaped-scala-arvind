# pi-shaped-scala-arvind

Arvind Kumar
EmpId - 2150
Competency - Java

=========================================================== Day1 Assignment Questions ====================================================================================

Q.1. Explain what an event is in Event-Driven Architecture giving a real-world example outside of technology.

Answer 1. In Event-Driven Architecture (EDA), an event is a significant change or occurrence that is recognized by the system and often triggers a response. It typically has a clear beginning and is generated when something notable happens in a system or environment.

Event: A distinct action or change in state that is of interest and can be observed or detected. Events contain information describing what happened, when, and any relevant details.

Real World Example (School Bell rings)
    Event: The bell rings to signal the end of a class period.
    Reactions:
        Students pack up and leave the classroom.
        
        Teachers prepare for the next class.

        Hallway monitors begin supervising student movement.
The ringing bell is the event, causing coordinated actions across the school.

Q.2. Compare Event-Driven Architecture (EDA) with Request–Response Architecture. What are the key advantages and disadvantages of each approach?

Answer 2. 
EDA Advantages : 
    Loose Coupling: Producers (emitters of events) and consumers (handlers of events) do not need to know about each other; this makes systems easier to scale and maintain.

    High Scalability & Flexibility: Components can be added or modified without affecting others.

    Asynchronous Behavior: Allows for non-blocking, real-time processing; ideal for scenarios where responses are not needed immediately.

    Better for Complex Workflows: Suited for use cases involving multiple independent actions triggered by events, such as microservices and distributed systems.
    
EDA Disadvantages :
    Harder to Debug: Tracking the source and flow of events can be challenging.

    Complex Error Handling: Handling failures across asynchronous event chains can be tricky.

    Potential for Event Storms: Uncontrolled or excessive event generation may overload the system.

    Event Order Issues: The order in which events are processed is not always guaranteed.

Request–Response Architecture Advantages :
    Simple and Predictable: Straightforward control flow; responses are received immediately and directly.

    Easier to Debug: Each request and response are traceable in a simple flow.

    Synchronous Operations: Suitable for scenarios where immediate results are needed or required.

    Direct Error Handling: Errors in requests can be handled instantly and communicated back to the requester.
    
Request–Response Architecture Disadvantages :
    Tight Coupling: Each component must know about the endpoints it communicates with, making it harder to change or scale.

    Limited Scalability: Bottlenecks may arise if too many requests are made simultaneously.

    Blocking Behavior: The requester must wait (is blocked) until a response is received, which may hinder performance.

    Not Ideal for Complex Workflows: Difficult to handle scenarios where many actions may result from a single trigger.

Q.3. While developing an e-commerce application, how would you use Event-Driven Architecture (EDA) to manage the following scenarios?
        1. Placing an order
        2. Sending a confirmation email
        3. Updating inventory
        
Answer 3. 
    1. Placing an Order
        Event: OrderPlaced
            When a customer places an order, the application emits an OrderPlaced event.

        Effect:
            1. This event contains details like order ID, customer information, items purchased, etc.
            2. The system does not directly call inventory or email services—it just emits the event.
            
    2. Sending a Confirmation Email
        Event Listener: OrderPlaced event consumer
            1. The Email service listens for OrderPlaced events.
            2. When it detects such an event, it triggers the logic to send a confirmation email to the customer.

        Advantage:
            1. The email process is decoupled from the order placement logic—if the email service is down, the order can still be placed.

    3. Updating Inventory
        Event Listener: OrderPlaced event consumer
            1. The Inventory service also listens for OrderPlaced events.
            2. Upon receiving this event, it decreases the inventory count for purchased items.

        Advantage:
            1. Inventory updates happen independently, and additional services can listen to the same event if needed (e.g., analytics or warehousing).
            
Process Flow with EDA
    Customer places an order.
        OrderPlaced event is emitted.

    Email Service detects OrderPlaced event.
        Sends confirmation email.

    Inventory Service detects OrderPlaced event.
        Updates inventory accordingly.
        
Q.4. Why is Event-Driven Architecture considered a good fit for Microservices and Cloud-Native systems? Provide at least two strong reasons.

Answer 4. 
    1. Loose Coupling and Independence
        In Microservices and Cloud-Native environments, services are designed to be independent and loosely coupled.
        EDA facilitates this by allowing services to communicate asynchronously through events without needing to know about each other's implementations or availability.
        This independence reduces dependencies, enabling teams to develop, deploy, and scale services autonomously, which aligns perfectly with microservices and cloud-native principles.
    2. Scalability and Resilience
        EDA supports asynchronous communication, which helps decouple service interactions and improves system responsiveness.
        In cloud environments, this enables better handling of varying loads, as event producers and consumers can scale independently.
        Additionally, if one service is temporarily unavailable, events can be queued and processed later, improving the system’s fault tolerance and resilience.
        
Q.5. How does EDA help in building scalable systems? Write two real-world use cases where EDA is better than traditional monolithic systems.

Answer 5. 
    Event-Driven Architecture enables scalability by allowing components to operate independently and asynchronously. Systems produce events when things happen, and multiple consumers can process those events at their own pace. This decoupling allows:
        Horizontal scaling of individual services based on demand.
        Load balancing through event queues that smooth out bursts of activity.
        Elastic resource allocation in cloud environments, as services can scale up or down independently without affecting the overall system.
        
    Real-Time Financial Trading Platforms is the real-world use cases where EDA is better than traditional monolithic systems
        Scenario: A trading platform needs to react instantly to market changes, update user portfolios, send alerts, and record transactions.

        Why EDA is Better: Using event-driven models, market data events trigger multiple services like risk assessment, portfolio updates, and notifications simultaneously and independently. This ensures high throughput and low latency, which a monolithic system struggle to achieve due to synchronous, sequential processing.


