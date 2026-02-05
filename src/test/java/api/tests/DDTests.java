package api.tests;

import api.endpoints.UserEndpoint;
import api.payloads.UserPOJO;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DDTests {
    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testPostUser(String userId, String userName, String fName, String lName, String userEmail, String pwd, String ph){
        UserPOJO userPayload = new UserPOJO();
        userPayload.setId(Integer.parseInt(userId));
        userPayload.setUsername(userName);
        userPayload.setFirstName(fName);
        userPayload.setLastName(lName);
        userPayload.setEmail(userEmail);
        userPayload.setPassword(pwd);
        userPayload.setPhone(ph);

        Response response = UserEndpoint.createUsers(userPayload);
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test (priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
    public void testDeleteUserByName(String userName){
        Response response = UserEndpoint.deleteUser(userName);
        Assert.assertEquals(response.statusCode(), 200);
    }
}
