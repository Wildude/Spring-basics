# Spring Basics learning
# P2: Implementation  

## U11: Consuming REST endpoints
**11.1 Using OpenFeign**  
With OpenFeign, you only write an interface and it will provide you with the implementation.  
The interface has the methods that consume the REST endpoints. You only annotate the methods to define: path, request parameters, request headers and request bodies.  
These methods are implemented by Spring itself.  
These interfaces are called __OpenFeign clients__.  

Add the following tag in [pom.xml](pom.xml) after `<properties>`:  
```
<!-- dependency management tags -->
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-dependencies</artifactId>
            <version>2026.0.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```
`spring-boot-starter-parent` only manages Spring Boot versions. It does not contain version numbers for Spring Cloud starters.  
So adding `<dependencyManagement>` with spring-cloud-dependencies (`<type>pom</type>` and `<scope>import</scope>`) is required for Maven to resolve `spring-cloud-starter-openfeign` without a `<version>` tag.  
Now you add the following dependency starter tag:
```
<!-- for OpenFeign -->
		<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-starter-openfeign</artifactId>
		</dependency>

```
You mark the interface to be implemented by OpenFeign:   
```
@FeignClient (name = "<OpenFeignClient-name>", url = "<url>")
```

make sure you put "url" in a separate file, (in this case: [application.properties](src/main/resources/application.properties)), and define a variable to store the url.  
```
name.services.url=localhost:8080
```
now refer to the `property-name` as:  
```url = "${name.service.url}```  
although you can hardcode the url, it's not recommended.  
You also need to tell Spring where to find the Feign clients, add this in the [config](src/main/java/com/example/bsx/config/WebConfig2.java) file:  
```
@EnableFeignClients (
    basePackages = "com.example.bsx.proxy"
)
```

> now see [PaymentsProxy](src/main/java/com/example/bsx/proxy/PaymentsProxy.java), which is an OpenFeignClient, so Feign implements the `createPayment()` method.  

Now, it's important to understand that we are consuming the endpoint provided by [PaymentsController](src/main/java/com/example/bsx/controller/PaymentsController.java) (AKA `PaymentService`), from a different app.  
This app expects only a `@RequestBody` (which is [Payment](src/main/java/com/example/bsx/model/Payment.java)), randomly generates a `requestId` and sends it as `@RequestHeader` along with the `Payment` as a `@ResponseBody` using the Feign implemented method:  
```
PaymentsProxy.createPayment(
    @RequestHeader String requestId,
    @RequestBody Payment payment
);
```
so, we run each app in different ports.  
to acheive that we can create separate projects, have different `PaymentsController` for each, and set their ports using their [application.properties](src/main/resources/application.properties) files as:
```server.port=<port>```  

or we can have them in the same folder (as with this case): however the following changes need to be made:

> [MainWeb](src/main/java/com/example/bsx/MainWeb.java) runs the `PaymentService` project (app1).  
> It uses the [WebConfig](src/main/java/com/example/bsx/config/WebConfig.java) configuration class, which only scans [PaymentsController](src/main/java/com/example/bsx/controller/PaymentsController.java) (the endpoint to consume by app2).  
> It also uses a different properties file: [application-PaymentService.properties](src/main/resources/application-PaymentService.properties) and port 8080.  

> [MainWeb2](src/main/java/com/example/bsx/MainWeb2.java) (app2) runs the app which consumes the endpoint from app1.  
> It uses the [WebConfig2](src/main/java/com/example/bsx/config/WebConfig2.java) configuration class, which only scans [PaymentsController2](src/main/java/com/example/bsx/controller/PaymentsController2.java) and [PaymentsProxy](src/main/java/com/example/bsx/proxy/PaymentsProxy.java).  
> It uses the default [application.properties](src/main/resources/application.properties) file that the we used so far with port 8081.

Both apps are `@SpringBootApplication`s, and thus Spring scans the entire project directory for beans, even with `@Import(config.class)`, which is not good since it will scan the two controllers which refer to the same path causing ambiguity problems.  
Thus, in both Main classes we will have:  
```@SpringBootApplication (scanBasePackages = "null")```  
so that Spring won't find packages to scan, and will be forced to use the ones scanned by the configuration file in `@Import`.  
However, even in the config files, Spring normally scans the entire package in `@ComponentScan` and it does this with `basePackageClasses` too (not just `basePackages`).  
To fix that, we add this inside `@ComponentScan`:  
```
useDefaultFilters = false,
includeFilters = {
@ComponentScan.Filter(
        type = FilterType.ASSIGNABLE_TYPE,
        classes = {
            <relevant-class>.class
        }
    )
}

```
`useDefaultFilters` is Spring's default way to scan entire packages.  
`includeFilter` will add the exact classes to be scanned under `classes = {}`.  
So, for app1's config file, we have `PaymentsController.class` and app2's config, `PaymentsController2.class` and `PaymentsProxy.class` (include full path).

To make sure app1 uses it's properties file, these lines are added in main() method:
```
SpringApplication app = new SpringApplication(MainWeb.class);
app.setAdditionalProfiles("PaymentService");
app.run(args);
```
This line makes sure we use the right properties file, however Spring uses the default properties file first so it's overwritten by this:  
 ```app.setAdditionalProfiles("PaymentService");```  
This instructs spring to use the file `application-PaymentService.properties` instead.

App2's main class doesn't assign a variable to `SpringApplication` since it doesn't use a different properties file. Although you can define a properties file like `application-app2.properties` then 
have the same sturcture as App1's main class except you use `("app2")` instead of `("PaymentService")`.   

> Either way, you run both projects first and open a terminal and run:  
```
curl -X POST localhost:8081/payment -H "Content-type: application/json" -d "{\"amount\":1000}"
```
> This is a call to app2, which consumes the endpoint `makePayment()` in app1's [PaymentsController](src/main/java/com/example/bsx/controller/PaymentsController.java).

> In the terminal corresponding to `MainWeb` (app1 or `PaymentService`) You should see a console output like:
```
Received request with id: 5fc19a51-94bb-49c4-832c-8fedfa8e1a5f amount: 1000.0
```
> you can also consume the endpoint directly:    
```
curl -X POST localhost:8080/payment -H "Content-type: application/json" -H "requestId: 123" -d "{\"amount\":100}"
```

