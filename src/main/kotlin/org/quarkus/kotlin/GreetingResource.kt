package org.quarkus.kotlin // Package declaration: places this class in the 'org.quarkus.kotlin' namespace to organize code and match the directory structure

import jakarta.inject.Inject // Import for the @Inject annotation used to request dependency injection for fields
import jakarta.ws.rs.GET // Import for the @GET JAX-RS annotation that marks HTTP GET methods
import jakarta.ws.rs.Path // Import for the @Path JAX-RS annotation used to define resource paths
import jakarta.ws.rs.PathParam // Import for the @PathParam annotation used to inject path variables into method parameters
import jakarta.ws.rs.Produces // Import for the @Produces annotation to indicate response media types
import jakarta.ws.rs.core.MediaType // Import for MediaType constants (e.g. TEXT_PLAIN) used in @Produces

@Path("/hello") // Class-level JAX-RS path: all methods in this resource are rooted under '/hello'
class GreetingResource { // Declares the REST resource class that contains endpoints

    @Inject // Tells the container to inject an instance of the following field (dependency injection)
    lateinit var service: GreatingResourceService // Field for a service dependency; 'lateinit' lets DI initialize it after object creation

    @GET // Marks this method as handling HTTP GET requests
    @Path("/{name}") // Appends '/{name}' to the class-level path so this method responds to '/hello/{name}'
    @Produces(MediaType.TEXT_PLAIN) // Specifies the method produces plain text responses
    fun greeting(@PathParam("name") name: String) = service.getGreating(name) // Handler method: extracts the 'name' path param, delegates to the service and returns the result

    @GET // Marks this method as handling HTTP GET requests (another endpoint on the same resource)
    @Produces(MediaType.TEXT_PLAIN) // Specifies the method produces plain text responses
    suspend fun hello() = "Hello RESTEasy" // A simple suspend function that returns a greeting; 'suspend' allows coroutine-based implementations or frameworks to call it asynchronously
}