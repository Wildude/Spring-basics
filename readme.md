# Spring Basics learning
# P2: Implementation  

## U111: Consuming REST endpoints
There are 3 ways to call REST endpoints from a Spring app:  
1. __OpenFeign__ - a tool from **Spring Cloud** project (recommended).  
It has simple syntax and makes calling endpoints straightforward.
2. __RestTemplate__ - used since Spring 3, still used but not best for new apps.  
⚠ It has been put in maintenance mode from Spring 5, and will eventually be deprecated.  
ℹ Sometimes the time needed to replace RestTemplate with a newer solution might be too costly, so learning it is still a must for a Spring developer.
3. __WebClient__ - a Spring feature presented as an alternative to RestTemplate. It uses a different programming approach named __reactive programming__.
