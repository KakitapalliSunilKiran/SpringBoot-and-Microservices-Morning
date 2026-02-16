Api gateway :
==================
It acts as Entry point for all the backend apis
It acts as a mediator between frontend app and backend apis
In Api gateway we will write filters + Routings 
     Filter: We can preprocess and post process logic
     Routings: to forward the request to particular backend api 


Development part:
====================
1. eureka client
2. cloud gateway
3. devtools

2. Configure discovery client at boot start class 
3. Create a filter to validate incoming request
4. Configure Routing in App.yaml file 
    /welcome ---------> WelcomeService
    /greet ----------> GreetService