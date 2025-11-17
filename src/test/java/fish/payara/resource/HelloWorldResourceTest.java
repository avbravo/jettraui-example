package fish.payara.resource;

import org.jboss.arquillian.container.test.api.RunAsClient;
import org.jboss.arquillian.junit.Arquillian;
import org.junit.runner.RunWith;

//@RunWith(Arquillian.class)
//@RunAsClient
public class HelloWorldResourceTest {


//    @Deployment(testable = false)
//    public static WebArchive createDeployment() {
//        return ShrinkWrap.create(WebArchive.class)
//                .addClass(HelloWorldResource.class)
//                .addClass(JettraRestConfiguration.class)
//                .addAsResource(new File("src/main/resources/META-INF/microprofile-config.properties"))
//                .addAsWebInfResource(new File("src/main/webapp/WEB-INF/beans.xml"));
//    }
//    
//    @ArquillianResource
//    private URL deploymentUrl;
//    
//    @Test
//    public void testHelloEndpoint() {
//        String baseUrl = deploymentUrl.toString();
//        
//        Client client = ClientBuilder.newClient();
//        Response response = client.target(baseUrl + "resources/hello")
//                .queryParam("name", "John")
//                .request(MediaType.TEXT_PLAIN)
//                .get();
//
//
//        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
//        String responseBody = response.readEntity(String.class);
//        assertEquals("John", responseBody);
//
//        client.close();
//    }
}
