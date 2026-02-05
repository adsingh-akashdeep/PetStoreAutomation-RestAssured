package api.tests;

import api.endpoints.UserEndpoint;
import api.payloads.UserPOJO;
import api.utilities.XLUtility;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class UserTests {

    Faker faker;
    UserPOJO userPayloads;

    public Logger logger;

    @BeforeClass
    public void setupMethod(){
        logger = LogManager.getLogger(this.getClass());
        logger.debug("debugging....");
        logger.info("Setting up test data using Faker...");

        faker = new Faker();
        userPayloads = new UserPOJO();

        userPayloads.setId(faker.idNumber().hashCode());
        userPayloads.setUsername(faker.name().username());
        userPayloads.setFirstName(faker.name().firstName());
        userPayloads.setLastName(faker.name().lastName());
        userPayloads.setEmail(faker.internet().safeEmailAddress());
        userPayloads.setPassword(faker.internet().password(5,10));
        userPayloads.setPhone(faker.phoneNumber().cellPhone());

        logger.info("Test user payload created successfully.");
    }

    @Test(priority = 1)
    public void testPostUser(){
        logger.info("******** Creating New User ********");

        Response response = UserEndpoint.createUsers(userPayloads);
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        logger.info("******** User is created ********");
    }
    @Test(priority = 2)
    public void testGetUserByName(){
        logger.info("******** Reading User info ********");

        Response response = UserEndpoint.readUser(this.userPayloads.getUsername());
        response.then().log().all();

        Assert.assertEquals(response.statusCode(),200);

        logger.info("******** User info is displayed ********");
    }
    @Test(priority = 3)
    public void testUpdateUserByName(){
        logger.info("******** Updating user ********");

        userPayloads.setFirstName(faker.name().firstName());
        userPayloads.setLastName(faker.name().lastName());
        userPayloads.setEmail(faker.internet().safeEmailAddress());

        Response response = UserEndpoint.updateUser(this.userPayloads.getUsername(), userPayloads);
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);

        //Checking data after update
        Response responseAfterUpdate = UserEndpoint.readUser(this.userPayloads.getUsername());
        Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);

        logger.info("******** User is updated ********");
    }
    @Test(priority = 4)
    public void testDeleteUserByName(){
        logger.info("******** Deleting User ********");
        Response response = UserEndpoint.deleteUser(this.userPayloads.getUsername());

        Assert.assertEquals(response.statusCode(), 200);

        logger.info("******** User deleted ********");
    }
}
