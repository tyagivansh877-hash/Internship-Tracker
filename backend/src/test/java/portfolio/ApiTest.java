package portfolio;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
@SpringBootTest @AutoConfigureMockMvc class ApiTest {
 @Autowired MockMvc mvc;
 @Test void isolationAndCrud()throws Exception{
  String a="alice"+System.nanoTime(),b="bob"+System.nanoTime(),p="demo-password-123";
  for(String u:new String[]{a,b})mvc.perform(post("/api/register").with(csrf()).contentType("application/json").content("{\"username\":\""+u+"\",\"password\":\""+p+"\"}")).andExpect(status().isCreated());
  String body="{\"company\":\"Example\",\"role\":\"Intern\",\"status\":\"SAVED\",\"skills\":\"Java\",\"resume\":\"v1\",\"source\":\"\",\"fee\":false}";
  String response=mvc.perform(post("/api/applications").with(httpBasic(a,p)).with(csrf()).contentType("application/json").content(body)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
  long id=new com.fasterxml.jackson.databind.ObjectMapper().readTree(response).get("id").asLong();
  mvc.perform(get("/api/applications").with(httpBasic(b,p))).andExpect(content().json("[]"));
  mvc.perform(put("/api/applications/"+id).with(httpBasic(b,p)).with(csrf()).contentType("application/json").content(body)).andExpect(status().isNotFound());
  mvc.perform(delete("/api/applications/"+id).with(httpBasic(b,p)).with(csrf())).andExpect(status().isNotFound());
  mvc.perform(put("/api/applications/"+id).with(httpBasic(a,p)).with(csrf()).contentType("application/json").content(body.replace("SAVED","APPLIED"))).andExpect(jsonPath("$.status").value("APPLIED"));
  mvc.perform(delete("/api/applications/"+id).with(httpBasic(a,p)).with(csrf())).andExpect(status().isNoContent());
 }
 @Test void profilePersistence()throws Exception{
 String u="profile"+System.nanoTime(),p="demo-password-123";
 mvc.perform(post("/api/register").with(csrf()).contentType("application/json").content("{\"username\":\""+u+"\",\"password\":\""+p+"\"}")).andExpect(status().isCreated());
 mvc.perform(put("/api/profile").with(httpBasic(u,p)).with(csrf()).contentType("application/json").content("{\"skills\":\"Java, SQL\"}")).andExpect(status().isOk());
 mvc.perform(get("/api/profile").with(httpBasic(u,p))).andExpect(jsonPath("$.skills").value("Java, SQL"));
 }
 @Test void anonymousDenied()throws Exception{mvc.perform(get("/api/applications")).andExpect(status().isUnauthorized());}
 @Test void csrfRequired()throws Exception{mvc.perform(post("/api/register").contentType("application/json").content("{}")).andExpect(status().isForbidden());}
}
